package dev.kevin.kevrebus.domain.campaign

import dev.kevin.kevrebus.domain.content.Content
import dev.kevin.kevrebus.domain.model.Puzzle
import dev.kevin.kevrebus.domain.model.slots
import dev.kevin.kevrebus.domain.rules.Dealer
import dev.kevin.kit.random.Mulberry32

/** Le proverbe du jour : le même pour tout le monde (la graine est le jour). */
object Daily {
    /** Les proverbes (à partir du troisième monde). */
    private const val FIRST = 2 * Campaign.WORLD

    fun index(day: Long): Int {
        val count = Content.ALL.size - FIRST
        return FIRST + Mulberry32(DAY_SEED + day).nextInt(count)
    }

    fun puzzle(day: Long): Puzzle {
        val rebus = Content.ALL[index(day)]
        val pool =
            Content.ALL.subList(FIRST, Content.ALL.size).filter { it !== rebus }.flatMap { r ->
                r.hiddenParts.map { r.parts[it].text }
            }
        val total = rebus.slots().size + rebus.traps.size + DECOYS
        return Puzzle(rebus, Dealer.deal(rebus, DAY_SEED + day, total, pool))
    }

    /** Série après une victoire le jour [day], sachant la dernière victoire [lastDay] et la série [streak]. */
    fun nextStreak(
        day: Long,
        lastDay: Long,
        streak: Int,
    ): Int =
        when (day) {
            lastDay -> streak
            lastDay + 1 -> streak + 1
            else -> 1
        }

    /** Série encore vivante le jour [day] (elle tombe si un jour entier a été sauté). */
    fun liveStreak(
        day: Long,
        lastDay: Long,
        streak: Int,
    ): Int = if (day - lastDay <= 1) streak else 0

    private const val DECOYS = 3
    private const val DAY_SEED = 500_000L
}
