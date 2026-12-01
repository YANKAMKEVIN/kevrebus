package dev.kevin.kevrebus.presentation.feedback

import dev.kevin.kevrebus.domain.model.GameSettings
import dev.kevin.kevrebus.game.BoardFeedback
import dev.kevin.kit.ui.Haptics
import dev.kevin.kit.ui.SoundPlayer

/** Noms des sons de la banque (synthétisés par `outils/sons.py`). */
object Sounds {
    const val PLACE_STEPS = 6
    const val MUSIC = "musique"
    const val REMOVE = "retire"
    const val UNDO = "annuler"
    const val HINT = "indice"
    const val UI = "interface"
    const val VICTORY = "victoire"
    const val WRONG = "echec"
    const val CHEST = "coffre"

    fun place(step: Int) = "pose_$step"

    fun star(i: Int) = "etoile_$i"

    val ALL: List<String> =
        (0 until PLACE_STEPS).map(::place) +
            listOf(MUSIC, REMOVE, UNDO, HINT, UI, VICTORY, WRONG, CHEST) +
            (0..2).map(::star)
}

/** Sons et vibrations du jeu, selon les réglages du joueur. */
class GameFeedback(
    private val sounds: SoundPlayer,
    private val haptics: Haptics,
    private val settings: () -> GameSettings,
) : BoardFeedback {
    private val sfx: Float get() = settings().sfx.toFloat()
    private val hapticsOn: Boolean get() = settings().haptics

    /** Chaque tuile posée joue une note plus haute que la précédente. */
    override fun place(step: Int) {
        sounds.play(Sounds.place(step.coerceIn(0, Sounds.PLACE_STEPS - 1)), sfx)
        if (hapticsOn) haptics.tick()
    }

    override fun remove() {
        sounds.play(Sounds.REMOVE, sfx)
        if (hapticsOn) haptics.click()
    }

    override fun wrong() {
        sounds.play(Sounds.WRONG, sfx)
        if (hapticsOn) haptics.failure()
    }

    override fun undo() {
        sounds.play(Sounds.UNDO, sfx)
        if (hapticsOn) haptics.tick()
    }

    override fun hint() {
        sounds.play(Sounds.HINT, sfx)
        if (hapticsOn) haptics.tick()
    }

    override fun win() {
        sounds.play(Sounds.VICTORY, sfx)
        if (hapticsOn) haptics.success()
    }

    fun ui() {
        sounds.play(Sounds.UI, sfx)
        if (hapticsOn) haptics.tick()
    }

    fun star(i: Int) {
        sounds.play(Sounds.star(i.coerceIn(0, 2)), sfx)
        if (hapticsOn) haptics.click()
    }

    fun chest() {
        sounds.play(Sounds.CHEST, sfx)
        if (hapticsOn) haptics.success()
    }

    /** Musique d'ambiance (coupée si le volume est nul). */
    fun music() {
        val v = settings().music.toFloat()
        if (v <= 0f) sounds.stopLoop() else sounds.loop(Sounds.MUSIC, v)
    }

    fun suspend(background: Boolean) = sounds.suspendAll(background)
}
