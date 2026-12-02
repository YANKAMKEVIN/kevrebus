package dev.kevin.kevrebus.domain.text

import dev.kevin.kevrebus.art.Farm
import dev.kevin.kevrebus.domain.content.Content
import dev.kevin.kevrebus.domain.model.Glyph
import dev.kevin.kevrebus.domain.model.RebusKind
import dev.kevin.kevrebus.domain.session.Hint
import dev.kevin.kevrebus.domain.session.HintText
import dev.kevin.kevrebus.domain.session.Reading
import dev.kevin.kevrebus.domain.text.gloss.Glosses
import dev.kevin.kit.i18n.AppLanguage
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class TranslatedTextTest {
    private val proverbs = Content.ALL.filter { it.kind == RebusKind.PROVERB }
    private val others = AppLanguage.entries.filter { it != AppLanguage.FRENCH }
    private val frenchSpacing = Regex(" [:!?;]")

    @Test
    fun `chaque langue explique le sens et l'origine de chaque proverbe`() {
        val origins = proverbs.map { it.origin }.toSet()
        assertTrue(proverbs.all { it.meaning.isNotBlank() && it.origin.isNotBlank() })
        others.forEach { language ->
            val gloss = assertNotNull(Glosses.of(language), language.name)
            assertEquals(proverbs.map { it.answer }.toSet(), gloss.meanings.keys, language.name)
            assertEquals(origins, gloss.origins.keys, language.name)
            (gloss.meanings.values + gloss.origins.values).forEach { text ->
                assertTrue(text.isNotBlank(), language.name)
                assertFalse(frenchSpacing.containsMatchIn(text), "${language.name} : $text")
            }
            proverbs.forEach { rebus ->
                assertEquals(gloss.meanings.getValue(rebus.answer), Glosses.meaning(rebus, language))
                assertEquals(gloss.origins.getValue(rebus.origin), Glosses.origin(rebus, language))
            }
        }
    }

    @Test
    fun `en francais le sens et l'origine sont ceux du rebus`() {
        assertNull(Glosses.of(AppLanguage.FRENCH))
        val rebus = proverbs.first()
        assertEquals(rebus.meaning, Glosses.meaning(rebus, AppLanguage.FRENCH))
        assertEquals(rebus.origin, Glosses.origin(rebus, AppLanguage.FRENCH))
        val word = Content.ALL.first { it.kind == RebusKind.WORD }
        assertEquals("", Glosses.meaning(word, AppLanguage.ENGLISH))
    }

    @Test
    fun `chaque langue explique chaque indice en citant les sons francais`() {
        val glyphs = listOf(Glyph.Drawing(Farm.CHAT), Glyph.Letter('L'), Glyph.Numeral(100))
        AppLanguage.entries.forEach { language ->
            val voice = HintVoices.of(language)
            Reading.entries.forEach { reading ->
                val text = voice.explain(Hint.Explain(0, glyphs, reading))
                assertTrue(voice.reading(reading).isNotBlank(), language.name)
                assertTrue(text.contains(Farm.CHAT.label, ignoreCase = true), "${language.name} : $text")
                assertTrue("elle" in text && "cent" in text && "100" in text, "${language.name} : $text")
                if (language != AppLanguage.FRENCH) {
                    assertFalse(frenchSpacing.containsMatchIn(text), "${language.name} : $text")
                }
            }
        }
        assertEquals(
            "Un chat puis la lettre L (« elle ») puis le nombre 100 (« cent ») : le mot caché, c'est ce que montre le dessin.",
            HintVoices.of(AppLanguage.FRENCH).explain(Hint.Explain(0, glyphs, Reading.PICTURE)),
        )
    }

    @Test
    fun `chaque indice de chaque rebus se dit dans chaque langue`() {
        Content.ALL.forEach { rebus ->
            rebus.hiddenParts.forEach { part ->
                val hint = HintText.explain(rebus, part)
                AppLanguage.entries.forEach { assertTrue(HintVoices.of(it).explain(hint).isNotBlank()) }
            }
        }
    }
}
