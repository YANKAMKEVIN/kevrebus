package dev.kevin.kevrebus.domain.campaign

import dev.kevin.kevrebus.domain.content.Content
import dev.kevin.kevrebus.domain.model.Puzzle
import dev.kevin.kevrebus.domain.model.Rebus
import dev.kevin.kevrebus.domain.model.TileMode
import dev.kevin.kevrebus.domain.model.slots
import dev.kevin.kevrebus.domain.rules.Dealer

/** Une nouveauté du chemin, annoncée à l'avance puis débloquée à son niveau. */
enum class Feature(
    val level: Int,
) {
    LETTERS(21),
    PROVERBS(41),
    RIDDLES(81),
}

/** Ce que le premier passage d'un niveau apprend au joueur (une règle à la fois, par l'action). */
enum class Lesson { TAP, SOUNDS, FIX, HINT }

/**
 * Le chemin : 120 rébus en 6 mondes de 20, un coffre tous les 10 niveaux. Les rébus sont écrits à la
 * main et vérifiés par les tests ; seules les tuiles leurres sont tirées au hasard (graine fixe par
 * niveau). Après le niveau 120, le chemin continue sans fin : les rébus reviennent avec une autre
 * donne et davantage de leurres.
 */
object Campaign {
    const val LEVELS = 120
    const val WORLD = 20
    const val WORLDS = LEVELS / WORLD
    const val CHEST = 10

    fun rebus(number: Int): Rebus {
        require(number >= 1) { "Les niveaux commencent à 1" }
        return Content.ALL[(number - 1) % LEVELS]
    }

    fun puzzle(number: Int): Puzzle {
        val rebus = rebus(number)
        val total = rebus.slots().size + rebus.traps.size + decoys(number)
        return Puzzle(rebus, Dealer.deal(rebus, seed(number), total, pool(number)))
    }

    fun lesson(number: Int): Lesson? = Lesson.entries.getOrNull(number - 1)

    /** Monde (0..5) du niveau ; au-delà du chemin, le dernier. */
    fun world(number: Int): Int = ((number - 1) / WORLD).coerceIn(0, WORLDS - 1)

    /** Nouveauté qui apparaît exactement à ce niveau. */
    fun unlockedAt(number: Int): Feature? = Feature.entries.firstOrNull { it.level == number }

    /** Prochaine nouveauté après le niveau [number]. */
    fun upcoming(number: Int): Feature? = Feature.entries.firstOrNull { it.level > number }

    /** Niveaux qu'il reste à gagner avant le prochain coffre, une fois [won] niveaux gagnés (1..10). */
    fun toNextChest(won: Int): Int = CHEST - won % CHEST

    /** Coffres ouverts après [won] niveaux gagnés. */
    fun chests(won: Int): Int = (won / CHEST).coerceAtMost(LEVELS / CHEST)

    fun seed(number: Int): Long = number * SEED_STEP + if (number > LEVELS) ENDLESS_SEED else 0L

    /** Tuiles leurres en plus de la réponse et des pièges : peu au début, davantage ensuite. */
    fun decoys(number: Int): Int =
        when {
            number == 1 -> 0
            number <= Lesson.entries.size -> 1
            number > LEVELS -> DECOYS.last() + 1
            else -> DECOYS[world(number)]
        }

    /** Textes où piocher les leurres : les morceaux cachés des autres rébus du même monde. */
    fun pool(number: Int): List<String> {
        val rebus = rebus(number)
        if (rebus.mode == TileMode.LETTER) return emptyList()
        val world = world(((number - 1) % LEVELS) + 1)
        return Content.ALL
            .subList(world * WORLD, (world + 1) * WORLD)
            .filter { it !== rebus }
            .flatMap { r -> r.hiddenParts.map { r.parts[it].text } }
    }

    private val DECOYS = intArrayOf(1, 2, 2, 3, 3, 4)
    private const val SEED_STEP = 7_919L
    private const val ENDLESS_SEED = 1_000_003L
}
