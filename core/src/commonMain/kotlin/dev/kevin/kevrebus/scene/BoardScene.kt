package dev.kevin.kevrebus.scene

import dev.kevin.kevrebus.domain.model.GameState
import dev.kevin.kevrebus.domain.model.MoveEvent
import dev.kevin.kevrebus.domain.model.Puzzle
import dev.kevin.kevrebus.domain.model.Status
import dev.kevin.kevrebus.domain.model.slots

/** Durées des animations, en millisecondes. Tout à zéro en mode rapide (parcours automatisés). */
data class Timing(
    val flyMs: Long = 200,
    val shakeMs: Long = 420,
    val revealMs: Long = 520,
    val waveMs: Long = 620,
    val waveGapMs: Long = 70,
    /** Grille résolue laissée à l'écran, animations finies, avant la fenêtre de victoire. */
    val solvedHoldMs: Long = 900,
) {
    companion object {
        val INSTANT = Timing(0, 0, 0, 0, 0, 0)
    }
}

enum class CueKind { PLACE, REMOVE, WRONG, SOLVED }

/** Un son à jouer à l'instant [at] ; [step] monte d'un cran à chaque case remplie. */
data class Cue(
    val at: Long,
    val kind: CueKind,
    val step: Int = 0,
)

/** Où est une tuile : elle va de [from] vers [to] (une case, ou -1 pour le plateau), avancée [progress]. */
data class TilePose(
    val from: Int,
    val to: Int,
    val progress: Float,
)

/**
 * La scène animée du plateau, en Kotlin pur : elle transforme les événements des règles en une
 * chronologie (vols de tuiles, secousse des morceaux faux, éclat des morceaux révélés, vague de
 * victoire) que l'écran lit à chaque image, et seulement tant que [animating] est vrai.
 */
class BoardScene(
    puzzle: Puzzle,
    private val timing: Timing = Timing(),
) {
    private val slotCount = puzzle.rebus.slots().size
    private val from = IntArray(puzzle.tiles.size) { -1 }
    private val to = IntArray(puzzle.tiles.size) { -1 }
    private val flyAt = LongArray(puzzle.tiles.size) { PAST }
    private val shakeAt = LongArray(puzzle.rebus.parts.size) { NEVER }
    private val revealAt = LongArray(puzzle.rebus.parts.size) { NEVER }
    private var solvedAt = NEVER

    /** Instant où toutes les animations lancées seront finies. */
    var settleAt: Long = PAST
        private set

    /** Remet la scène dans l'état [state], sans animation (reprise, annulation, recommencer). */
    fun reset(state: GameState) {
        from.indices.forEach { t ->
            to[t] = state.slotOf(t)
            from[t] = to[t]
            flyAt[t] = PAST
        }
        shakeAt.fill(NEVER)
        revealAt.fill(NEVER)
        state.locked.forEach { revealAt[it] = PAST }
        solvedAt = if (state.status == Status.WON) PAST else NEVER
        settleAt = PAST
    }

    /** Programme les animations d'un geste joué à l'instant [now] ; renvoie les sons à jouer, dans l'ordre. */
    fun apply(
        events: List<MoveEvent>,
        now: Long,
    ): List<Cue> {
        val cues = ArrayList<Cue>()
        val landed = now + timing.flyMs
        for (event in events) {
            when (event) {
                is MoveEvent.Placed -> {
                    // Une tuile reprise d'une autre case dans le même geste part de cette case.
                    if (!(flyAt[event.tileId] == now && to[event.tileId] == -1)) from[event.tileId] = to[event.tileId]
                    to[event.tileId] = event.slot
                    flyAt[event.tileId] = now
                    settle(landed)
                    cues += Cue(now, CueKind.PLACE, event.slot % STEPS)
                }
                is MoveEvent.Removed -> {
                    from[event.tileId] = event.slot
                    to[event.tileId] = -1
                    flyAt[event.tileId] = now
                    settle(landed)
                    cues += Cue(now, CueKind.REMOVE)
                }
                is MoveEvent.Wrong -> {
                    event.parts.forEach { shakeAt[it] = landed }
                    settle(landed + timing.shakeMs)
                    cues += Cue(landed, CueKind.WRONG)
                }
                MoveEvent.Solved -> {
                    solvedAt = landed
                    settle(landed + slotCount * timing.waveGapMs + timing.waveMs)
                    cues += Cue(landed, CueKind.SOLVED)
                }
            }
        }
        return cues
    }

    /** Le morceau [part] vient d'être révélé par l'indice. */
    fun reveal(
        part: Int,
        now: Long,
    ) {
        revealAt[part] = now
        settle(now + timing.flyMs + timing.revealMs)
    }

    fun tile(
        id: Int,
        now: Long,
    ): TilePose = TilePose(from[id], to[id], progress(flyAt[id], timing.flyMs, now).coerceAtLeast(0f))

    /** Avancée de la secousse du morceau [part] (0..1), ou -1 hors secousse. */
    fun shake(
        part: Int,
        now: Long,
    ): Float = progress(shakeAt[part], timing.shakeMs, now).let { if (it >= 1f) -1f else it }

    /** Avancée de l'éclat du morceau révélé [part] (0..1, puis 1), ou -1 s'il n'est pas révélé. */
    fun revealed(
        part: Int,
        now: Long,
    ): Float = progress(revealAt[part] + timing.flyMs, timing.revealMs, now)

    /** Avancée de la vague de victoire sur la case [slot] (0..1), ou -1 avant son passage. */
    fun wave(
        slot: Int,
        now: Long,
    ): Float = progress(solvedAt + slot * timing.waveGapMs, timing.waveMs, now)

    fun animating(now: Long): Boolean = now < settleAt

    private fun settle(at: Long) {
        settleAt = maxOf(settleAt, at)
    }

    private fun progress(
        start: Long,
        length: Long,
        now: Long,
    ): Float =
        when {
            start == NEVER || start > NEVER / 2 -> -1f
            now < start -> -1f
            length <= 0 || now >= start + length -> 1f
            else -> (now - start).toFloat() / length
        }

    private companion object {
        const val PAST = Long.MIN_VALUE / 4
        const val NEVER = Long.MAX_VALUE / 4
        const val STEPS = 6
    }
}
