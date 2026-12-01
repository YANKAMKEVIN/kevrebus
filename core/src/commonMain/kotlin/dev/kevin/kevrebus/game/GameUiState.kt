package dev.kevin.kevrebus.game

import dev.kevin.kevrebus.domain.campaign.Feature
import dev.kevin.kevrebus.domain.campaign.Lesson
import dev.kevin.kevrebus.domain.model.GameState
import dev.kevin.kevrebus.domain.session.Hint

/** Ce qu'on joue : un niveau du chemin, ou le proverbe du jour. */
sealed interface GameMode {
    data class Route(
        val number: Int,
    ) : GameMode

    data class Daily(
        val day: Long,
    ) : GameMode
}

/** Fenêtre affichée par-dessus le plateau (le plateau ne bouge jamais). */
sealed interface Overlay {
    data object None : Overlay

    data object Pause : Overlay

    data class Won(
        val stars: Int,
        /** Numéro du titre de victoire (ils changent à chaque fois). */
        val title: Int,
        /** Niveaux restants avant le prochain coffre (chemin seulement). */
        val toChest: Int,
        /** Coffre qui vient de s'ouvrir (0..11), ou -1. */
        val chest: Int,
        /** Nouveauté qui arrive au niveau suivant. */
        val unlocks: Feature?,
        /** Série de jours après ce proverbe du jour, ou 0 sur le chemin. */
        val streak: Int,
    ) : Overlay

    /** Toutes les cases sont pleines mais la réponse n'est pas juste : [parts] sont les morceaux faux. */
    data class Lost(
        val parts: List<Int>,
    ) : Overlay
}

data class GameUiState(
    val mode: GameMode,
    val game: GameState,
    val canUndo: Boolean = false,
    val hint: Hint? = null,
    val lesson: Lesson? = null,
    /** Tuile montrée par la main du tutoriel. */
    val pointAt: Int? = null,
    val overlay: Overlay = Overlay.None,
    /** Prochaine nouveauté du chemin, annoncée sous le plateau. */
    val upcoming: Feature? = null,
)

sealed interface GameEvent {
    data class TileTapped(
        val tileId: Int,
    ) : GameEvent

    data class SlotTapped(
        val slot: Int,
    ) : GameEvent

    data object UndoClicked : GameEvent

    data object HintClicked : GameEvent

    data object RestartClicked : GameEvent

    data object RetryClicked : GameEvent

    data object PauseClicked : GameEvent

    data object ResumeClicked : GameEvent

    data object HintDismissed : GameEvent

    /** Gérés par l'écran (navigation) : niveau suivant et retour à l'accueil. */
    data object NextClicked : GameEvent

    data object HomeClicked : GameEvent
}

/** Sons et vibrations du plateau (fournis par l'appli, muets en test). */
interface BoardFeedback {
    /** Une tuile se pose ; [step] monte à chaque case. */
    fun place(step: Int)

    /** Une tuile revient au plateau. */
    fun remove()

    fun wrong()

    fun undo()

    fun hint()

    fun win()

    object Silent : BoardFeedback {
        override fun place(step: Int) = Unit

        override fun remove() = Unit

        override fun wrong() = Unit

        override fun undo() = Unit

        override fun hint() = Unit

        override fun win() = Unit
    }
}
