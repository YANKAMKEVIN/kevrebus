package dev.kevin.kevrebus.domain

import dev.kevin.kevrebus.domain.campaign.Campaign
import dev.kevin.kevrebus.domain.campaign.Daily
import dev.kevin.kevrebus.domain.campaign.Feature
import dev.kevin.kevrebus.domain.campaign.Lesson
import dev.kevin.kevrebus.domain.content.Content
import dev.kevin.kevrebus.domain.model.RebusKind
import dev.kevin.kevrebus.domain.model.slots
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class CampaignTest {
    @Test
    fun `six mondes de vingt niveaux et un coffre tous les dix`() {
        assertEquals(6, Campaign.WORLDS)
        assertEquals(0, Campaign.world(1))
        assertEquals(5, Campaign.world(120))
        assertEquals(5, Campaign.world(500))
        assertEquals(10, Campaign.toNextChest(0))
        assertEquals(1, Campaign.toNextChest(9))
        assertEquals(2, Campaign.chests(25))
        assertEquals(12, Campaign.chests(999))
        assertFailsWith<IllegalArgumentException> { Campaign.rebus(0) }
    }

    @Test
    fun `le premier niveau n'a que deux tuiles`() {
        val p = Campaign.puzzle(1)
        assertEquals(2, p.tiles.size)
        assertEquals(Lesson.TAP, Campaign.lesson(1))
        assertEquals(Lesson.HINT, Campaign.lesson(4))
        assertNull(Campaign.lesson(5))
    }

    @Test
    fun `les leurres augmentent de monde en monde`() {
        val extra = (1..Campaign.LEVELS).map { Campaign.puzzle(it).let { p -> p.tiles.size - p.rebus.slots().size } }
        assertTrue(extra.take(20).average() < extra.drop(100).average())
        assertTrue(Campaign.puzzle(1).tiles.size <= Campaign.puzzle(5).tiles.size)
        assertTrue((1..Campaign.LEVELS).all { Campaign.puzzle(it).tiles.size <= 14 })
    }

    @Test
    fun `apres le chemin les rebus reviennent avec une autre donne`() {
        val again = Campaign.puzzle(Campaign.LEVELS + 41)
        assertEquals(Campaign.rebus(41), again.rebus)
        assertNotEquals(Campaign.puzzle(41).tiles, again.tiles)
        assertEquals(emptyList(), Campaign.pool(21))
    }

    @Test
    fun `les nouveautes sont annoncees puis debloquees`() {
        assertEquals(Feature.LETTERS, Campaign.upcoming(1))
        assertEquals(Feature.PROVERBS, Campaign.unlockedAt(41))
        assertNull(Campaign.unlockedAt(42))
        assertNull(Campaign.upcoming(81))
    }

    @Test
    fun `le proverbe du jour est le meme pour tous et change chaque jour`() {
        assertEquals(Daily.puzzle(20_100), Daily.puzzle(20_100))
        val picks = (20_000L until 20_030L).map { Daily.index(it) }
        assertTrue(picks.toSet().size > 15)
        assertTrue(picks.all { Content.ALL[it].kind == RebusKind.PROVERB })
    }

    @Test
    fun `la serie avance d'un jour a l'autre et tombe apres un trou`() {
        assertEquals(1, Daily.nextStreak(10, -1, 0))
        assertEquals(4, Daily.nextStreak(10, 9, 3))
        assertEquals(3, Daily.nextStreak(10, 10, 3))
        assertEquals(1, Daily.nextStreak(10, 7, 3))
        assertEquals(3, Daily.liveStreak(10, 9, 3))
        assertEquals(0, Daily.liveStreak(10, 8, 3))
    }
}
