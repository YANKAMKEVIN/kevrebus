package dev.kevin.kevrebus

import dev.kevin.kevrebus.domain.model.GameState
import dev.kevin.kevrebus.domain.model.MoveResult
import dev.kevin.kevrebus.domain.model.Progress
import dev.kevin.kevrebus.domain.repository.ProgressRepository
import dev.kevin.kevrebus.domain.rules.Rules
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/** Progression en mémoire pour les tests ; [fail] simule un stockage plein. */
class FakeProgressRepository(
    start: Progress = Progress(),
    var fail: Boolean = false,
) : ProgressRepository {
    private val state = MutableStateFlow(start)
    override val progress: StateFlow<Progress> = state

    override fun update(transform: (Progress) -> Progress): Boolean {
        state.value = transform(state.value).let { it.copy(writes = it.writes + 1) }
        return !fail
    }

    override fun reset() {
        state.value = Progress()
    }
}

/** Pose les tuiles [ids] l'une après l'autre. */
fun GameState.place(vararg ids: Int): GameState = ids.fold(this) { s, id -> (Rules.place(s, id) as MoveResult.Moved).state }

/** Identifiant de la première tuile libre qui porte [text]. */
fun GameState.tile(text: String): Int = tiles.first { it.text == text && isFree(it.id) }.id

/** Pose les tuiles portant ces textes, dans l'ordre. */
fun GameState.write(vararg texts: String): GameState = texts.fold(this) { s, t -> s.place(s.tile(t)) }
