package dev.kevin.kevrebus.game

import dev.kevin.kevrebus.domain.campaign.Campaign
import dev.kevin.kevrebus.domain.campaign.Daily
import dev.kevin.kevrebus.domain.campaign.Lesson
import dev.kevin.kevrebus.domain.model.MoveResult
import dev.kevin.kevrebus.domain.model.Puzzle
import dev.kevin.kevrebus.domain.model.Status
import dev.kevin.kevrebus.domain.rules.Rules
import dev.kevin.kevrebus.domain.session.GameSession
import dev.kevin.kevrebus.domain.session.Hint
import dev.kevin.kevrebus.domain.session.SavedRun
import dev.kevin.kevrebus.domain.usecase.ObserveProgressUseCase
import dev.kevin.kevrebus.domain.usecase.RecordDailyWinUseCase
import dev.kevin.kevrebus.domain.usecase.RecordWinUseCase
import dev.kevin.kevrebus.domain.usecase.SaveDailyRunUseCase
import dev.kevin.kevrebus.domain.usecase.SaveRunUseCase
import dev.kevin.kevrebus.scene.BoardScene
import dev.kevin.kevrebus.scene.Cue
import dev.kevin.kevrebus.scene.CueKind
import dev.kevin.kevrebus.scene.Timing
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Ce dont une partie a besoin, fourni par l'appli. */
class GameDeps(
    val observeProgress: ObserveProgressUseCase,
    val saveRun: SaveRunUseCase,
    val saveDailyRun: SaveDailyRunUseCase,
    val recordWin: RecordWinUseCase,
    val recordDailyWin: RecordDailyWinUseCase,
    val feedback: BoardFeedback,
    val timing: Timing,
    /** Horloge monotone en millisecondes, partagée avec l'écran qui dessine la scène. */
    val clock: () -> Long,
)

/**
 * Le déroulé d'une partie, en Kotlin pur : il applique les touchers aux règles, programme la scène
 * animée et les sons, sauvegarde à chaque geste et présente victoire ou erreur une fois les
 * animations finies.
 */
class GameController(
    val mode: GameMode,
    private val deps: GameDeps,
    private val scope: CoroutineScope,
) {
    val puzzle: Puzzle
    private val session: GameSession
    val scene: BoardScene
    private val mutable: MutableStateFlow<GameUiState>
    private var outcome: Job? = null

    val state: StateFlow<GameUiState>

    init {
        val progress = deps.observeProgress().value
        val saved: SavedRun?
        when (mode) {
            is GameMode.Route -> {
                puzzle = Campaign.puzzle(mode.number)
                saved = progress.run.takeIf { mode.number == progress.level }
            }
            is GameMode.Daily -> {
                puzzle = Daily.puzzle(mode.day)
                saved = progress.daily.run.takeIf { progress.daily.runDay == mode.day }
            }
        }
        session = GameSession(puzzle, saved ?: SavedRun())
        scene = BoardScene(puzzle, deps.timing).also { it.reset(session.state) }
        mutable = MutableStateFlow(snapshot(GameUiState(mode, session.state)))
        state = mutable.asStateFlow()
        if (session.state.wrong.isNotEmpty()) mutable.update { it.copy(overlay = Overlay.Lost(session.state.wrong)) }
    }

    fun onEvent(event: GameEvent) {
        when (event) {
            is GameEvent.TileTapped -> if (idle()) apply(session.tapTile(event.tileId))
            is GameEvent.SlotTapped -> if (idle()) apply(session.tapSlot(event.slot))
            GameEvent.RetryClicked -> retry()
            GameEvent.UndoClicked -> undo()
            GameEvent.HintClicked -> hint()
            GameEvent.RestartClicked -> restart()
            GameEvent.PauseClicked -> if (idle()) mutable.update { it.copy(overlay = Overlay.Pause) }
            GameEvent.ResumeClicked -> if (state.value.overlay == Overlay.Pause) mutable.update { it.copy(overlay = Overlay.None) }
            GameEvent.HintDismissed -> mutable.update { it.copy(hint = null) }
            GameEvent.NextClicked, GameEvent.HomeClicked -> Unit
        }
    }

    private fun idle(): Boolean = state.value.overlay == Overlay.None && session.state.status == Status.PLAYING

    private fun apply(result: MoveResult) {
        if (result !is MoveResult.Moved) return
        play(scene.apply(result.events, deps.clock()))
        save()
        mutable.update { snapshot(it).copy(hint = it.hint.takeIf { h -> h is Hint.Explain && result.state.wrong.isEmpty() }) }
        when {
            result.state.status == Status.WON -> won()
            result.state.wrong.isNotEmpty() -> conclude(Overlay.Lost(result.state.wrong)) { deps.feedback.wrong() }
        }
    }

    private fun retry() {
        if (state.value.overlay !is Overlay.Lost) return
        outcome?.cancel()
        mutable.update { it.copy(overlay = Overlay.None) }
        apply(session.retry())
    }

    private fun undo() {
        val overlay = state.value.overlay
        if ((overlay != Overlay.None && overlay !is Overlay.Lost) || !session.undo()) return
        outcome?.cancel()
        scene.reset(session.state)
        deps.feedback.undo()
        save()
        mutable.update { snapshot(it).copy(overlay = Overlay.None, hint = null) }
    }

    private fun restart() {
        outcome?.cancel()
        session.restart()
        scene.reset(session.state)
        save()
        mutable.update { snapshot(it).copy(overlay = Overlay.None, hint = null) }
    }

    private fun hint() {
        val overlay = state.value.overlay
        if (overlay != Overlay.None && overlay !is Overlay.Lost) return
        val (hint, result) = session.hint() ?: return
        outcome?.cancel()
        deps.feedback.hint()
        mutable.update { it.copy(overlay = Overlay.None, hint = hint) }
        if (result is MoveResult.Moved) {
            scene.reveal(hint.part, deps.clock())
            apply(result)
            mutable.update { it.copy(hint = hint) }
        } else {
            save()
        }
    }

    private fun won() {
        val stars = session.stars()
        val overlay =
            when (mode) {
                is GameMode.Route -> {
                    deps.recordWin(mode.number, stars)
                    val onRoute = mode.number <= Campaign.LEVELS
                    Overlay.Won(
                        stars = stars,
                        title = (mode.number * TITLE_STEP + stars) % VICTORY_TITLES,
                        toChest = if (onRoute) Campaign.toNextChest(mode.number) % Campaign.CHEST else 0,
                        chest = if (onRoute && mode.number % Campaign.CHEST == 0) mode.number / Campaign.CHEST - 1 else -1,
                        unlocks = Campaign.unlockedAt(mode.number + 1),
                        streak = 0,
                    )
                }
                is GameMode.Daily -> {
                    deps.recordDailyWin(mode.day)
                    val streak =
                        deps
                            .observeProgress()
                            .value.daily.streak
                    Overlay.Won(stars, ((mode.day % VICTORY_TITLES).toInt() + stars) % VICTORY_TITLES, 0, -1, null, streak)
                }
            }
        conclude(overlay) { deps.feedback.win() }
    }

    /** Présente l'issue une fois les animations du dernier geste terminées. */
    private fun conclude(
        overlay: Overlay,
        cue: () -> Unit,
    ) {
        outcome?.cancel()
        outcome =
            scope.launch {
                // Victoire : on savoure la grille résolue un instant avant que la fenêtre ne la recouvre.
                val hold = if (overlay is Overlay.Won) deps.timing.solvedHoldMs else 0L
                delay((scene.settleAt - deps.clock()).coerceIn(0, MAX_CUE_DELAY) + hold)
                cue()
                mutable.update { it.copy(overlay = overlay) }
            }
    }

    private fun play(cues: List<Cue>) {
        if (cues.isEmpty()) return
        scope.launch {
            for (cue in cues) {
                delay((cue.at - deps.clock()).coerceIn(0, MAX_CUE_DELAY))
                when (cue.kind) {
                    CueKind.PLACE -> deps.feedback.place(cue.step)
                    CueKind.REMOVE -> deps.feedback.remove()
                    CueKind.WRONG, CueKind.SOLVED -> Unit
                }
            }
        }
    }

    private fun save() {
        val run = session.snapshot().takeIf { session.state.status != Status.WON }
        when (mode) {
            is GameMode.Route -> deps.saveRun(run)
            is GameMode.Daily -> deps.saveDailyRun(mode.day, run)
        }
    }

    private fun lesson(): Lesson? = (mode as? GameMode.Route)?.let { Campaign.lesson(it.number) }

    private fun snapshot(previous: GameUiState): GameUiState {
        val lesson = lesson()
        val teaching = lesson == Lesson.TAP || lesson == Lesson.SOUNDS
        return previous.copy(
            game = session.state,
            canUndo = session.canUndo,
            lesson = lesson,
            upcoming = (mode as? GameMode.Route)?.let { Campaign.upcoming(it.number) },
            pointAt = if (teaching) Rules.nextRight(session.state) else null,
        )
    }

    companion object {
        /** Nombre de titres de victoire différents. */
        const val VICTORY_TITLES = 8
        private const val TITLE_STEP = 3
        private const val MAX_CUE_DELAY = 5_000L
    }
}
