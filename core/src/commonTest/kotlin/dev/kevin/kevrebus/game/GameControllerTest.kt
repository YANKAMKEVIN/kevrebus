package dev.kevin.kevrebus.game

import dev.kevin.kevrebus.FakeProgressRepository
import dev.kevin.kevrebus.domain.campaign.Campaign
import dev.kevin.kevrebus.domain.campaign.Daily
import dev.kevin.kevrebus.domain.campaign.Feature
import dev.kevin.kevrebus.domain.campaign.Lesson
import dev.kevin.kevrebus.domain.model.DailyProgress
import dev.kevin.kevrebus.domain.model.GameState
import dev.kevin.kevrebus.domain.model.Progress
import dev.kevin.kevrebus.domain.model.Status
import dev.kevin.kevrebus.domain.session.Hint
import dev.kevin.kevrebus.domain.session.Move
import dev.kevin.kevrebus.domain.session.SavedRun
import dev.kevin.kevrebus.domain.usecase.ObserveProgressUseCase
import dev.kevin.kevrebus.domain.usecase.RecordDailyWinUseCase
import dev.kevin.kevrebus.domain.usecase.RecordWinUseCase
import dev.kevin.kevrebus.domain.usecase.SaveDailyRunUseCase
import dev.kevin.kevrebus.domain.usecase.SaveRunUseCase
import dev.kevin.kevrebus.scene.Timing
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertTrue

/** Enregistre les sons demandés, dans l'ordre. */
private class RecordingFeedback : BoardFeedback {
    val log = ArrayList<String>()

    override fun place(step: Int) = log.add("pose$step").let { }

    override fun remove() = log.add("retire").let { }

    override fun wrong() = log.add("faux").let { }

    override fun undo() = log.add("annule").let { }

    override fun hint() = log.add("indice").let { }

    override fun win() = log.add("gagne").let { }
}

@OptIn(ExperimentalCoroutinesApi::class)
class GameControllerTest {
    private val feedback = RecordingFeedback()

    private fun TestScope.controller(
        mode: GameMode,
        repo: FakeProgressRepository = FakeProgressRepository(),
        timing: Timing = Timing.INSTANT,
    ): GameController {
        val deps =
            GameDeps(
                ObserveProgressUseCase(repo),
                SaveRunUseCase(repo),
                SaveDailyRunUseCase(repo),
                RecordWinUseCase(repo),
                RecordDailyWinUseCase(repo),
                feedback,
                timing,
                clock = { currentTime },
            )
        return GameController(mode, deps, backgroundScope).also { settle() }
    }

    private fun TestScope.settle() {
        advanceTimeBy(60_000)
        runCurrent()
    }

    private fun TestScope.send(
        c: GameController,
        vararg events: GameEvent,
    ) {
        events.forEach { c.onEvent(it) }
        settle()
    }

    private fun GameState.id(text: String): Int = tiles.first { it.text == text && isFree(it.id) }.id

    private fun TestScope.write(
        c: GameController,
        vararg texts: String,
    ) = texts.forEach {
        send(
            c,
            GameEvent.TileTapped(
                c.state.value.game
                    .id(it),
            ),
        )
    }

    @Test
    fun `le premier niveau montre la tuile a toucher et se gagne en un geste`() =
        runTest {
            val repo = FakeProgressRepository()
            val c = controller(GameMode.Route(1), repo)
            val ui = c.state.value
            assertEquals(Lesson.TAP, ui.lesson)
            assertEquals(ui.game.id("CHAT"), ui.pointAt)
            assertEquals(Feature.LETTERS, ui.upcoming)
            send(c, GameEvent.TileTapped(ui.pointAt!!))
            val won = assertIs<Overlay.Won>(c.state.value.overlay)
            assertEquals(3, won.stars)
            assertEquals(9, won.toChest)
            assertEquals(-1, won.chest)
            assertEquals(2, repo.progress.value.level)
            assertNull(repo.progress.value.run)
            assertEquals(listOf("pose0", "gagne"), feedback.log)
        }

    @Test
    fun `une reponse fausse ouvre l'echec puis reessayer vide les morceaux faux`() =
        runTest {
            val repo = FakeProgressRepository(Progress(level = 2, stars = listOf(3)))
            val c = controller(GameMode.Route(2), repo)
            write(c, "CHA", "POT")
            val lost = assertIs<Overlay.Lost>(c.state.value.overlay)
            assertEquals(listOf(1), lost.parts)
            assertTrue("faux" in feedback.log)
            // Pendant l'échec, le plateau ne répond plus.
            send(c, GameEvent.SlotTapped(0))
            assertEquals(Status.PLAYING, c.state.value.game.status)
            send(c, GameEvent.RetryClicked)
            assertEquals(Overlay.None, c.state.value.overlay)
            assertEquals(null, c.state.value.game.placed[1])
            write(c, "PEAU")
            assertEquals(2, assertIs<Overlay.Won>(c.state.value.overlay).stars)
        }

    @Test
    fun `annuler depuis l'echec retire la derniere tuile`() =
        runTest {
            val c = controller(GameMode.Route(2), FakeProgressRepository(Progress(level = 2, stars = listOf(3))))
            write(c, "CHA", "POT")
            send(c, GameEvent.UndoClicked)
            assertEquals(Overlay.None, c.state.value.overlay)
            assertEquals(listOf(c.state.value.game.placed[0], null), c.state.value.game.placed)
            assertTrue("annule" in feedback.log)
            send(c, GameEvent.SlotTapped(0))
            assertEquals(listOf(null, null), c.state.value.game.placed)
            send(c, GameEvent.RestartClicked)
            assertEquals(false, c.state.value.canUndo)
        }

    @Test
    fun `l'indice explique puis revele et chaque geste est sauvegarde`() =
        runTest {
            val repo = FakeProgressRepository(Progress(level = 4, stars = listOf(3, 3, 3)))
            val c = controller(GameMode.Route(4), repo)
            assertEquals(Lesson.HINT, c.state.value.lesson)
            assertNull(c.state.value.pointAt)
            send(c, GameEvent.HintClicked)
            assertIs<Hint.Explain>(c.state.value.hint)
            assertEquals(SavedRun(hints = 1, explained = listOf(0)), repo.progress.value.run)
            send(c, GameEvent.HintDismissed)
            assertNull(c.state.value.hint)
            send(c, GameEvent.HintClicked)
            assertEquals(Hint.Reveal(0), c.state.value.hint)
            assertEquals(setOf(0), c.state.value.game.locked)
            assertEquals(listOf("indice", "pose0", "indice").filter { it == "indice" }.size, feedback.log.count { it == "indice" })
            // La partie reprend telle quelle.
            val again = controller(GameMode.Route(4), repo)
            assertEquals(c.state.value.game, again.state.value.game)
            assertEquals(
                listOf(Move.reveal(0)),
                repo.progress.value.run!!
                    .moves,
            )
        }

    @Test
    fun `la pause arrete le plateau`() =
        runTest {
            val c = controller(GameMode.Route(1))
            send(c, GameEvent.PauseClicked)
            assertEquals(Overlay.Pause, c.state.value.overlay)
            send(c, GameEvent.TileTapped(0), GameEvent.TileTapped(1), GameEvent.UndoClicked, GameEvent.HintClicked)
            assertEquals(listOf(null), c.state.value.game.placed)
            send(c, GameEvent.ResumeClicked, GameEvent.NextClicked, GameEvent.HomeClicked)
            assertEquals(Overlay.None, c.state.value.overlay)
        }

    @Test
    fun `le dixieme niveau ouvre un coffre et annonce les lettres`() =
        runTest {
            val repo = FakeProgressRepository(Progress(level = 20, stars = List(19) { 3 }))
            val c = controller(GameMode.Route(20), repo)
            val answer = Campaign.rebus(20).let { r -> r.hiddenParts.map { r.parts[it].text } }
            write(c, *answer.toTypedArray())
            val won = assertIs<Overlay.Won>(c.state.value.overlay)
            assertEquals(1, won.chest)
            assertEquals(Feature.LETTERS, won.unlocks)
        }

    @Test
    fun `le proverbe du jour fait avancer la serie`() =
        runTest {
            val day = 20_400L
            val repo = FakeProgressRepository(Progress(daily = DailyProgress(lastWin = day - 1, streak = 2)))
            val c = controller(GameMode.Daily(day), repo)
            assertNull(c.state.value.lesson)
            assertNull(c.state.value.upcoming)
            val rebus = Daily.puzzle(day).rebus
            write(c, rebus.parts[rebus.hiddenParts.first()].text)
            assertEquals(day, repo.progress.value.daily.runDay)
            rebus.hiddenParts.drop(1).forEach { write(c, rebus.parts[it].text) }
            val won = assertIs<Overlay.Won>(c.state.value.overlay)
            assertEquals(3, won.streak)
            assertNull(repo.progress.value.daily.run)
        }

    @Test
    fun `une partie reprise en erreur rouvre la fenetre d'echec`() =
        runTest {
            val first = controller(GameMode.Route(2), FakeProgressRepository(Progress(level = 2, stars = listOf(3))))
            val game = first.state.value.game
            val saved = SavedRun(listOf(game.id("CHA"), game.id("POT")), errors = 1)
            val repo = FakeProgressRepository(Progress(level = 2, stars = listOf(3), run = saved))
            val c = controller(GameMode.Route(2), repo, Timing())
            assertIs<Overlay.Lost>(c.state.value.overlay)
        }

    @Test
    fun `la grille resolue reste a l'ecran un instant avant la fenetre de victoire`() =
        runTest {
            val c = controller(GameMode.Route(1), timing = Timing())
            c.onEvent(GameEvent.TileTapped(c.state.value.pointAt!!))
            runCurrent()
            advanceTimeBy(c.scene.settleAt - currentTime + 1)
            runCurrent()
            // Animations finies : la grille résolue reste seule à l'écran un moment.
            assertEquals(Overlay.None, c.state.value.overlay)
            advanceTimeBy(Timing().solvedHoldMs)
            runCurrent()
            assertIs<Overlay.Won>(c.state.value.overlay)
        }
}
