package dev.kevin.kevrebus.domain.rules

import dev.kevin.kevrebus.domain.model.Rebus
import dev.kevin.kevrebus.domain.model.Tile
import dev.kevin.kevrebus.domain.model.TileMode
import dev.kevin.kevrebus.domain.model.slots
import dev.kevin.kit.random.Mulberry32

/**
 * Distribue les tuiles d'un rébus : celles de la réponse, les pièges du rébus, puis des leurres tirés
 * au hasard reproductible (même graine, mêmes tuiles, dans le même ordre) jusqu'à [total] tuiles.
 */
object Dealer {
    /** Lettres des leurres, les plus fréquentes du français. */
    const val FILLER_LETTERS = "AEIOUSTRNLCMPDBÉ"

    fun deal(
        rebus: Rebus,
        seed: Long,
        total: Int,
        pool: List<String> = emptyList(),
    ): List<Tile> {
        val random = Mulberry32(seed)
        val texts = rebus.slots().map { it.text }.toMutableList()
        texts += rebus.traps
        val candidates =
            when (rebus.mode) {
                TileMode.LETTER -> FILLER_LETTERS.map { it.toString() }
                TileMode.CHUNK -> pool.filter { it !in texts }.distinct()
            }
        var guard = 0
        while (texts.size < total && candidates.isNotEmpty() && guard++ < MAX_DRAWS) {
            val pick = candidates[random.nextInt(candidates.size)]
            if (rebus.mode == TileMode.LETTER || pick !in texts) texts += pick
        }
        // Mélange de Fisher-Yates, reproductible.
        for (i in texts.indices.reversed()) {
            val j = random.nextInt(i + 1)
            val t = texts[i]
            texts[i] = texts[j]
            texts[j] = t
        }
        return texts.mapIndexed { i, text -> Tile(i, text) }
    }

    private const val MAX_DRAWS = 500
}
