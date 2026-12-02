package dev.kevin.kevrebus.domain.text

import dev.kevin.kevrebus.domain.model.Glyph
import dev.kevin.kevrebus.domain.rules.Phonetics
import dev.kevin.kevrebus.domain.session.Hint
import dev.kevin.kevrebus.domain.session.Reading

/**
 * L'indice dans une langue. Les rébus se lisent en français : ce qu'on voit (le nom du dessin, le son
 * d'une lettre ou d'un nombre) reste en français, cité ; seule l'explication est traduite.
 */
class HintVoice(
    private val drawing: (label: String) -> String,
    private val letter: (char: Char, spoken: String) -> String,
    private val number: (value: Int, spoken: String) -> String,
    /** Ce qui relie deux dessins : « puis ». */
    private val then: String,
    /** Ce qui sépare les dessins de la façon de les lire : « : ». */
    private val colon: String,
    private val readings: Map<Reading, String>,
) {
    fun describe(glyph: Glyph): String =
        when (glyph) {
            is Glyph.Drawing -> drawing(glyph.picto.label)
            is Glyph.Letter -> letter(glyph.char, Phonetics.spoken(glyph).orEmpty())
            is Glyph.Numeral -> number(glyph.value, Phonetics.spoken(glyph).orEmpty())
        }

    fun reading(reading: Reading): String = checkNotNull(readings[reading])

    fun explain(hint: Hint.Explain): String {
        val seen = hint.glyphs.joinToString(then) { describe(it) }.replaceFirstChar { it.uppercase() }
        return seen + colon + reading(hint.reading)
    }
}
