package dev.kevin.kevrebus.style

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** L'habillage « Cahier d'écolier » est vérifié, pas supposé : chaque texte se lit sur le papier qui le porte. */
class CahierPaletteTest {
    private fun assertContrast(
        name: String,
        fg: Long,
        bg: Long,
        min: Double = TEXT,
    ) {
        val c = ColorScience.contrast(fg, bg)
        assertTrue(c >= min, "$name : $c")
    }

    @Test
    fun `l'encre violette et le rouge de la correction se lisent sur le papier et les fiches`() {
        for (bg in listOf(CahierPalette.PAPER, CahierPalette.SHEET)) {
            assertContrast("encre sur ${bg.toString(16)}", CahierPalette.INK, bg)
            assertContrast("encre claire sur ${bg.toString(16)}", CahierPalette.INK_SOFT, bg)
            assertContrast("rouge sur ${bg.toString(16)}", CahierPalette.RED, bg)
            assertContrast("vert sur ${bg.toString(16)}", CahierPalette.GREEN, bg)
        }
    }

    @Test
    fun `l'encre se lit sur le buvard et sur le surligneur`() {
        assertContrast("encre sur buvard", CahierPalette.INK, CahierPalette.BLOTTER)
        assertContrast("encre sur surligneur", CahierPalette.INK, CahierPalette.HIGHLIGHTER)
    }

    @Test
    fun `le papier se lit sur l'etiquette violette et le blanc sur le rouge et le vert`() {
        assertContrast("papier sur encre", CahierPalette.SHEET, CahierPalette.INK)
        assertContrast("papier sur encre appuyée", CahierPalette.SHEET, CahierPalette.INK_DEEP)
        assertContrast("blanc sur rouge", CahierPalette.WHITE, CahierPalette.RED)
        assertContrast("blanc sur vert", CahierPalette.WHITE, CahierPalette.GREEN)
        assertContrast("papier sur le voile", CahierPalette.PAPER, CahierPalette.SCRIM_SOLID)
    }

    @Test
    fun `les etats d'une case restent distincts pour les trois daltonismes`() {
        val states =
            mapOf(
                "attente" to CahierPalette.SEYES,
                "faux" to CahierPalette.RED,
                "revele" to CahierPalette.GREEN,
                "action" to CahierPalette.INK,
            )
        val names = states.keys.toList()
        ColorScience.Vision.entries.forEach { vision ->
            for (i in names.indices) {
                for (j in i + 1 until names.size) {
                    val d = ColorScience.distance(states.getValue(names[i]), states.getValue(names[j]), vision)
                    assertTrue(d >= MIN_DISTANCE, "$vision : ${names[i]} et ${names[j]} trop proches ($d)")
                }
            }
        }
    }

    @Test
    fun `les quatre couleurs de la planche sont celles de la direction artistique`() {
        assertEquals(0xFFF8F6EEL, CahierPalette.PAPER)
        assertEquals(0xFF5B3FA0L, CahierPalette.INK)
        assertEquals(0xFFC7372FL, CahierPalette.RED)
        assertEquals(0xFF8DB7E0L, CahierPalette.SEYES)
    }

    private companion object {
        const val TEXT = 4.5
        const val MIN_DISTANCE = 12.0
    }
}
