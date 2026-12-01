package dev.kevin.kevrebus.domain.model

enum class Status { PLAYING, WON }

/**
 * État d'une partie : les cases ([slots]) et ce qu'on y a posé ([placed], l'identifiant d'une tuile
 * ou `null`), les tuiles du plateau, les morceaux révélés par l'indice ([locked], on n'y touche plus)
 * et les morceaux faux après une réponse complète ([wrong], vide tant qu'on n'a pas tout rempli).
 */
data class GameState(
    val rebus: Rebus,
    val slots: List<Slot>,
    val tiles: List<Tile>,
    val placed: List<Int?>,
    val locked: Set<Int> = emptySet(),
    val wrong: List<Int> = emptyList(),
    val status: Status = Status.PLAYING,
) {
    /** Où est posée la tuile [tileId] (indice de case), ou -1 si elle est dans le plateau. */
    fun slotOf(tileId: Int): Int = placed.indexOf(tileId)

    fun isFree(tileId: Int): Boolean = tileId !in placed

    val full: Boolean get() = placed.all { it != null }

    val firstEmpty: Int get() = placed.indexOfFirst { it == null }

    fun text(tileId: Int): String = tiles.first { it.id == tileId }.text

    /** Le morceau [part] est-il juste (toutes ses cases portent le bon texte) ? */
    fun partRight(part: Int): Boolean =
        slots.indices.filter { slots[it].part == part }.all { s -> placed[s]?.let { text(it) } == slots[s].text }
}

/** Ce qu'un geste a changé, pour l'animation et les sons. */
sealed interface MoveEvent {
    data class Placed(
        val tileId: Int,
        val slot: Int,
    ) : MoveEvent

    data class Removed(
        val tileId: Int,
        val slot: Int,
    ) : MoveEvent

    /** Toutes les cases sont pleines mais des morceaux sont faux. */
    data class Wrong(
        val parts: List<Int>,
    ) : MoveEvent

    data object Solved : MoveEvent
}

sealed interface MoveResult {
    data class Moved(
        val state: GameState,
        val events: List<MoveEvent>,
    ) : MoveResult

    /** Geste sans effet (case révélée, tuile déjà posée, partie finie). */
    data object Ignored : MoveResult
}
