package dev.kevin.kevrebus.domain.model

/** Un niveau prêt à jouer : le rébus et les tuiles distribuées. */
data class Puzzle(
    val rebus: Rebus,
    val tiles: List<Tile>,
)
