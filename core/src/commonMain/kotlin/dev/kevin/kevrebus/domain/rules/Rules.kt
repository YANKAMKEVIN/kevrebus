package dev.kevin.kevrebus.domain.rules

import dev.kevin.kevrebus.domain.model.GameState
import dev.kevin.kevrebus.domain.model.MoveEvent
import dev.kevin.kevrebus.domain.model.MoveResult
import dev.kevin.kevrebus.domain.model.Rebus
import dev.kevin.kevrebus.domain.model.Status
import dev.kevin.kevrebus.domain.model.Tile
import dev.kevin.kevrebus.domain.model.slots

/**
 * Règles du rébus.
 *  - Toucher une tuile la pose dans la première case vide ; toucher une case pleine reprend sa tuile.
 *  - Quand toutes les cases sont pleines, la réponse est jugée : juste, c'est gagné ; sinon les
 *    morceaux faux sont signalés et « Réessayer » les vide.
 *  - L'indice peut révéler un morceau : ses cases se remplissent et ne bougent plus.
 */
object Rules {
    fun initial(
        rebus: Rebus,
        tiles: List<Tile>,
    ): GameState {
        val slots = rebus.slots()
        return GameState(rebus, slots, tiles, List(slots.size) { null })
    }

    fun place(
        state: GameState,
        tileId: Int,
    ): MoveResult {
        if (state.status != Status.PLAYING || state.tiles.none { it.id == tileId } || !state.isFree(tileId)) return MoveResult.Ignored
        val slot = state.firstEmpty
        if (slot < 0) return MoveResult.Ignored
        val placed = state.placed.toMutableList().also { it[slot] = tileId }
        return judge(state.copy(placed = placed, wrong = emptyList()), listOf(MoveEvent.Placed(tileId, slot)))
    }

    fun remove(
        state: GameState,
        slot: Int,
    ): MoveResult {
        if (state.status != Status.PLAYING || slot !in state.slots.indices ||
            state.slots[slot].part in state.locked
        ) {
            return MoveResult.Ignored
        }
        val tile = state.placed[slot] ?: return MoveResult.Ignored
        val placed = state.placed.toMutableList().also { it[slot] = null }
        return MoveResult.Moved(state.copy(placed = placed, wrong = emptyList()), listOf(MoveEvent.Removed(tile, slot)))
    }

    /** Vide les cases des morceaux faux (après une réponse refusée). */
    fun retry(state: GameState): MoveResult {
        if (state.status != Status.PLAYING || state.wrong.isEmpty()) return MoveResult.Ignored
        val events = ArrayList<MoveEvent>()
        val placed = state.placed.toMutableList()
        state.slots.forEachIndexed { s, slot ->
            val tile = placed[s]
            if (slot.part in state.wrong && slot.part !in state.locked && tile != null) {
                placed[s] = null
                events += MoveEvent.Removed(tile, s)
            }
        }
        return MoveResult.Moved(state.copy(placed = placed, wrong = emptyList()), events)
    }

    /** Révèle le morceau [part] : ses cases reçoivent les bonnes tuiles et se verrouillent. */
    fun reveal(
        state: GameState,
        part: Int,
    ): MoveResult {
        if (state.status != Status.PLAYING || part in state.locked || state.slots.none { it.part == part }) return MoveResult.Ignored
        val events = ArrayList<MoveEvent>()
        val placed = state.placed.toMutableList()
        val mine = state.slots.indices.filter { state.slots[it].part == part }
        for (s in mine) {
            val tile = placed[s]
            if (tile != null && state.text(tile) != state.slots[s].text) {
                placed[s] = null
                events += MoveEvent.Removed(tile, s)
            }
        }
        for (s in mine) {
            if (placed[s] != null) continue
            val want = state.slots[s].text
            val free = state.tiles.firstOrNull { it.text == want && it.id !in placed }
            val tile =
                free ?: state.tiles.first { t ->
                    val at = placed.indexOf(t.id)
                    t.text == want && at >= 0 && at !in mine && state.slots[at].part !in state.locked
                }
            val from = placed.indexOf(tile.id)
            if (from >= 0) {
                placed[from] = null
                events += MoveEvent.Removed(tile.id, from)
            }
            placed[s] = tile.id
            events += MoveEvent.Placed(tile.id, s)
        }
        return judge(state.copy(placed = placed, locked = state.locked + part, wrong = emptyList()), events)
    }

    private fun judge(
        state: GameState,
        events: List<MoveEvent>,
    ): MoveResult {
        if (!state.full) return MoveResult.Moved(state, events)
        val wrong = state.rebus.hiddenParts.filter { !state.partRight(it) }
        return if (wrong.isEmpty()) {
            MoveResult.Moved(state.copy(status = Status.WON), events + MoveEvent.Solved)
        } else {
            MoveResult.Moved(state.copy(wrong = wrong), events + MoveEvent.Wrong(wrong))
        }
    }

    /** La tuile qu'il faut poser maintenant dans la première case vide (pour la main du tutoriel). */
    fun nextRight(state: GameState): Int? {
        val slot = state.firstEmpty
        if (slot < 0 || state.status != Status.PLAYING) return null
        val want = state.slots[slot].text
        return state.tiles.firstOrNull { it.text == want && state.isFree(it.id) }?.id
    }
}
