package dev.kevin.kevrebus.scene

import dev.kevin.kevrebus.domain.campaign.Campaign
import dev.kevin.kevrebus.domain.model.slots
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BoardGeometryTest {
    private val density = 3f

    private fun geometry(
        level: Int,
        widthDp: Float = 360f,
        heightDp: Float = 560f,
    ) = BoardGeometry(widthDp * density, heightDp * density, density, Campaign.puzzle(level))

    private fun overlap(
        a: Rect,
        b: Rect,
    ) = a.x < b.x + b.w - 0.5f && b.x < a.x + a.w - 0.5f && a.y < b.y + b.h - 0.5f && b.y < a.y + a.h - 0.5f

    @Test
    fun `chaque niveau tient sur un petit telephone`() {
        for (level in 1..Campaign.LEVELS) {
            val g = geometry(level)
            assertTrue(g.fitted, "niveau $level")
            assertEquals(
                Campaign
                    .puzzle(level)
                    .rebus
                    .slots()
                    .size,
                g.slots.size,
            )
            val all = g.slots + g.tiles + g.glyphs.map { it.rect } + g.texts.map { it.rect }
            all.forEach { r ->
                assertTrue(r.x >= 0 && r.x + r.w <= g.width + 0.5f && r.y >= 0 && r.y + r.h <= g.height + 0.5f, "niveau $level")
            }
            for (i in all.indices) for (j in i + 1 until all.size) assertFalse(overlap(all[i], all[j]), "niveau $level : $i et $j")
            // Les tuiles restent assez grandes pour le doigt.
            assertTrue(g.tiles.all { it.h >= 44 * density - 0.5f })
        }
    }

    @Test
    fun `les dessins sont au dessus de leurs cases`() {
        val g = geometry(2)
        val chat = g.glyphs.first { it.part == 0 }.rect
        assertTrue(chat.y + chat.h <= g.slots[0].y)
        assertEquals(1, g.texts.count { it.text == "+" })
    }

    @Test
    fun `une tuile en vol passe entre le plateau et sa case`() {
        val g = geometry(2)
        val start = g.tileRect(0, TilePose(-1, 0, 0f))
        val end = g.tileRect(0, TilePose(-1, 0, 1f))
        val mid = g.tileRect(0, TilePose(-1, 0, 0.5f))
        assertEquals(g.tiles[0], start)
        assertEquals(g.slots[0], end)
        assertTrue(mid.cy < start.cy && mid.cy > end.cy)
        assertEquals(0f, BoardGeometry.ease(-1f))
        assertEquals(1f, BoardGeometry.ease(2f))
        assertTrue(Rect(0f, 0f, 10f, 10f).contains(5f, 5f))
        assertFalse(Rect(0f, 0f, 10f, 10f).contains(15f, 5f))
    }

    @Test
    fun `sur une surface minuscule on dessine quand meme`() {
        val g = geometry(120, 120f, 160f)
        assertFalse(g.fitted)
        assertEquals(Campaign.puzzle(120).tiles.size, g.tiles.size)
    }
}
