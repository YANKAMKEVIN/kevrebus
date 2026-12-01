package dev.kevin.kevrebus.domain

import dev.kevin.kevrebus.art.Farm
import dev.kevin.kevrebus.art.Tools
import dev.kevin.kevrebus.domain.campaign.Campaign
import dev.kevin.kevrebus.domain.campaign.Daily
import dev.kevin.kevrebus.domain.content.Content
import dev.kevin.kevrebus.domain.content.ProverbsFirst
import dev.kevin.kevrebus.domain.content.Verifier
import dev.kevin.kevrebus.domain.content.Words
import dev.kevin.kevrebus.domain.content.proverb
import dev.kevin.kevrebus.domain.content.riddle
import dev.kevin.kevrebus.domain.content.word
import dev.kevin.kevrebus.domain.model.Glyph
import dev.kevin.kevrebus.domain.model.RebusKind
import dev.kevin.kevrebus.domain.model.TileMode
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class ContentTest {
    @Test
    fun `il y a 120 rebus tous verifies`() {
        assertEquals(Campaign.LEVELS, Content.ALL.size)
        val problems = Content.ALL.flatMap { Verifier.check(it) }
        assertEquals(emptyList(), problems)
    }

    @Test
    fun `chaque niveau du chemin et du jour se laisse ecrire avec ses tuiles`() {
        val levels = (1..Campaign.LEVELS + 30).map { Campaign.puzzle(it) }
        val days = (20_000L..20_060L).map { Daily.puzzle(it) }
        assertEquals(emptyList(), (levels + days).flatMap { Verifier.check(it) })
    }

    @Test
    fun `les reponses sont toutes differentes`() {
        assertEquals(
            Content.ALL.size,
            Content.ALL
                .map { it.answer }
                .toSet()
                .size,
        )
    }

    @Test
    fun `les mondes suivent l'ordre prevu`() {
        assertTrue(Content.ALL.take(20).all { it.kind == RebusKind.WORD && it.mode == TileMode.CHUNK })
        assertTrue(Content.ALL.subList(20, 40).all { it.kind == RebusKind.WORD && it.mode == TileMode.LETTER })
        assertTrue(Content.ALL.drop(40).all { it.kind == RebusKind.PROVERB })
        // Les devinettes n'arrivent qu'au cinquième monde.
        assertTrue(Content.ALL.subList(40, 80).all { r -> r.parts.all { it.sound.isEmpty() } })
        assertTrue(Content.ALL.subList(80, 100).count { r -> r.parts.any { it.sound.isNotEmpty() } } >= 10)
    }

    @Test
    fun `le premier rebus se gagne en un geste`() {
        val first = Content.ALL.first()
        assertEquals(1, first.hiddenParts.size)
        assertEquals("CHAT", first.answer)
    }

    @Test
    fun `un proverbe se decoupe en mots caches et mots donnes`() {
        val r = ProverbsFirst.ALL[2]
        assertEquals("Petit à petit, l'oiseau fait son nid.", r.answer)
        assertEquals(listOf("oiseau", "nid"), r.hiddenParts.map { r.parts[it].text })
        assertTrue(r.parts.first { it.text == "oiseau" }.glue)
    }

    @Test
    fun `la mini langue refuse les erreurs d'ecriture`() {
        assertFailsWith<IllegalArgumentException> { proverb("Un [chat].", meaning = "x.", origin = "y.") }
        assertFailsWith<IllegalArgumentException> {
            proverb("Un chat.", Farm.CHAT, meaning = "x.", origin = "y.")
        }
        assertFailsWith<IllegalArgumentException> { word("Sa", "CHAT" to "pas un dessin") }
    }

    @Test
    fun `une devinette garde son son et ses dessins`() {
        val r = proverb("Le [ciel].", riddle("sjEl", Tools.SCIE, 'L'), meaning = "x.", origin = "y.")
        val p = r.parts[1]
        assertEquals("sjEl", p.sound)
        assertEquals(Glyph.Letter('L'), p.glyphs[1])
        assertEquals(emptyList(), Verifier.check(r))
    }

    @Test
    fun `le verificateur trouve les fautes`() {
        val bad = word("Sapo", "CHA" to Farm.CHAT, "PEAU" to Farm.RAT, traps = listOf("CHA"))
        assertEquals(2, Verifier.check(bad).size)
        val lost = proverb("Le [chien].", Farm.CHAT, meaning = "", origin = "y")
        assertEquals(3, Verifier.check(lost).size)
        val letters = word("x", "X" to 4, mode = TileMode.LETTER)
        assertTrue(Verifier.check(letters).any { "lire" in it })
    }

    @Test
    fun `chaque mot du deuxieme monde a des pieges en lettres`() {
        assertTrue(Words.LETTERS.all { r -> r.traps.isNotEmpty() && r.traps.all { it.length == 1 } })
    }
}
