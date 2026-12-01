package dev.kevin.kevrebus.domain.content

import dev.kevin.kevrebus.domain.model.Rebus

/** Tous les rébus du jeu, dans l'ordre des niveaux. */
object Content {
    val ALL: List<Rebus> by lazy {
        Words.DRAWINGS + Words.LETTERS + ProverbsFirst.ALL + ProverbsSecond.ALL + ProverbsRiddles.ALL + ProverbsMasters.ALL
    }
}
