package dev.kevin.kevrebus.domain.session

import dev.kevin.kevrebus.domain.model.GameState
import dev.kevin.kevrebus.domain.model.MoveEvent
import dev.kevin.kevrebus.domain.model.MoveResult
import dev.kevin.kevrebus.domain.model.Puzzle
import dev.kevin.kevrebus.domain.model.Status
import dev.kevin.kevrebus.domain.rules.Rules

/**
 * Partie en cours, telle qu'on la sauvegarde : les coups joués (voir [Move]), les erreurs (réponses
 * complètes refusées), les indices demandés et les morceaux déjà expliqués.
 */
data class SavedRun(
    val moves: List<Int> = emptyList(),
    val errors: Int = 0,
    val hints: Int = 0,
    val explained: List<Int> = emptyList(),
)

/** Codage d'un coup en un entier, pour la sauvegarde. */
object Move {
    /** Vider les morceaux faux. */
    const val RETRY = -1_000

    /** Révéler un morceau : [REVEAL] + numéro du morceau. */
    const val REVEAL = 1_000

    /** Plus grand code accepté à la relecture. */
    const val MAX = 2_000

    fun place(tileId: Int): Int = tileId

    fun remove(slot: Int): Int = -(slot + 1)

    fun reveal(part: Int): Int = REVEAL + part
}

/**
 * Une partie sur un rébus : état courant, historique pour annuler (le dernier geste, jusqu'au dernier
 * morceau révélé), indices et décompte des erreurs pour les étoiles.
 */
class GameSession(
    val puzzle: Puzzle,
    saved: SavedRun = SavedRun(),
) {
    private val history = ArrayList<GameState>()
    private val played = ArrayList<Int>()
    private val explained = LinkedHashSet<Int>()

    var state: GameState = Rules.initial(puzzle.rebus, puzzle.tiles)
        private set

    var errors: Int = 0
        private set

    var hints: Int = saved.hints
        private set

    val moves: List<Int> get() = played.toList()

    val canUndo: Boolean get() = history.isNotEmpty() && state.status == Status.PLAYING

    init {
        // Une sauvegarde abîmée s'arrête au premier coup impossible : la partie reste jouable.
        for (code in saved.moves) {
            if (play(code) !is MoveResult.Moved) break
        }
        errors = saved.errors
        explained += saved.explained.filter { it in puzzle.rebus.hiddenParts }
    }

    fun tapTile(tileId: Int): MoveResult = play(Move.place(tileId))

    fun tapSlot(slot: Int): MoveResult = play(Move.remove(slot))

    fun retry(): MoveResult = play(Move.RETRY)

    /** Joue un coup codé (voir [Move]). */
    fun play(code: Int): MoveResult {
        val result =
            when {
                code == Move.RETRY -> Rules.retry(state)
                code >= Move.REVEAL -> Rules.reveal(state, code - Move.REVEAL)
                code < 0 -> Rules.remove(state, -code - 1)
                else -> Rules.place(state, code)
            }
        if (result is MoveResult.Moved) {
            if (code >= Move.REVEAL) history.clear() else history += state
            played += code
            state = result.state
            if (result.events.any { it is MoveEvent.Wrong }) errors++
        }
        return result
    }

    fun undo(): Boolean {
        if (!canUndo) return false
        state = history.removeAt(history.lastIndex)
        played.removeAt(played.lastIndex)
        return true
    }

    fun restart() {
        history.clear()
        played.clear()
        state = Rules.initial(puzzle.rebus, puzzle.tiles)
    }

    fun snapshot(): SavedRun = SavedRun(moves, errors, hints, explained.toList())

    /** Le morceau sur lequel porte l'indice : le premier qui n'est pas encore juste. */
    fun hintPart(): Int? =
        if (state.status != Status.PLAYING) {
            null
        } else {
            puzzle.rebus.hiddenParts.firstOrNull { it !in state.locked && !state.partRight(it) }
        }

    /**
     * Demande un indice : la première fois sur un morceau, une explication ; la fois suivante, le
     * morceau est révélé. Renvoie `null` s'il n'y a rien à aider.
     */
    fun hint(): Pair<Hint, MoveResult?>? {
        val part = hintPart() ?: return null
        hints++
        if (explained.add(part)) return Hint.Explain(part, HintText.explain(puzzle.rebus, part)) to null
        return Hint.Reveal(part) to play(Move.reveal(part))
    }

    /** Étoiles d'une victoire : 3 sans erreur ni indice, 2 sans indice, 1 sinon. */
    fun stars(): Int =
        when {
            hints == 0 && errors == 0 -> 3
            hints == 0 -> 2
            else -> 1
        }
}
