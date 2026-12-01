package dev.kevin.kevrebus.domain

import dev.kevin.kevrebus.art.Farm
import dev.kevin.kevrebus.art.Wild
import dev.kevin.kevrebus.domain.content.Words
import dev.kevin.kevrebus.domain.model.Glyph
import dev.kevin.kevrebus.domain.model.Rebus
import dev.kevin.kevrebus.domain.model.RebusKind
import dev.kevin.kevrebus.domain.model.TileMode
import dev.kevin.kevrebus.domain.rules.Dealer
import dev.kevin.kevrebus.domain.rules.Phonetics
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PhoneticsTest {
    @Test
    fun `les sons proches se confondent et les doubles se fondent`() {
        assertEquals(Phonetics.lax("pjER"), Phonetics.lax("piER"))
        assertEquals("urs", Phonetics.lax("uRRs").lowercase())
        assertEquals(Phonetics.lax("b@"), Phonetics.lax("b9"))
        assertEquals(Phonetics.lax("So"), Phonetics.lax("SO"))
    }

    @Test
    fun `les dessins lettres et nombres se lisent`() {
        val chat = Glyph.Drawing(Farm.CHAT)
        val thon = Glyph.Drawing(Wild.THON)
        assertTrue(Phonetics.matches(listOf(chat, thon), "SatN"))
        assertFalse(Phonetics.matches(listOf(thon, chat), "SatN"))
        assertTrue(Phonetics.matches(listOf(Glyph.Numeral(100), Glyph.Letter('T')), "sAte"))
        assertTrue(Phonetics.matches(listOf(Glyph.Numeral(5)), "sI"))
        assertFalse(Phonetics.matches(listOf(Glyph.Numeral(4)), "katR"))
        assertFalse(Phonetics.matches(listOf(Glyph.Letter('W')), "dubl@ve"))
    }

    @Test
    fun `on sait dire chaque lettre et chaque nombre connus`() {
        Phonetics.letters.forEach { assertTrue(Phonetics.spoken(Glyph.Letter(it))!!.isNotEmpty()) }
        Phonetics.numbers.forEach { assertTrue(Phonetics.spoken(Glyph.Numeral(it))!!.isNotEmpty()) }
        assertEquals("ka", Phonetics.spoken(Glyph.Letter('K')))
        assertEquals("cent", Phonetics.spoken(Glyph.Numeral(100)))
        assertNull(Phonetics.spoken(Glyph.Drawing(Farm.CHAT)))
        assertEquals(listOf("Sa"), Phonetics.readings(Glyph.Drawing(Farm.CHAT)))
    }

    @Test
    fun `la donne est reproductible et ajoute des leurres`() {
        val chat = Words.DRAWINGS.first()
        val a = Dealer.deal(chat, 3, 5, listOf("PEAU", "TON", "CHAT", "RAT", "PEAU"))
        assertEquals(a, Dealer.deal(chat, 3, 5, listOf("PEAU", "TON", "CHAT", "RAT", "PEAU")))
        assertEquals(4, a.size)
        assertEquals(setOf("CHAT", "RAT", "PEAU", "TON"), a.map { it.text }.toSet())
        assertEquals(a.indices.toList(), a.map { it.id })
        // Sans réserve de leurres, seules la réponse et les pièges restent.
        assertEquals(2, Dealer.deal(chat, 3, 9).size)
    }

    @Test
    fun `en lettres les leurres viennent de l'alphabet`() {
        val r = Rebus(RebusKind.WORD, TileMode.LETTER, Words.LETTERS.first().parts)
        val tiles = Dealer.deal(r, 11, 10)
        assertEquals(10, tiles.size)
        assertTrue(tiles.all { it.text.length == 1 })
    }
}
