package dev.kevin.kevrebus.domain.rules

import dev.kevin.kevrebus.domain.model.Glyph

/**
 * Notation phonétique simplifiée, un caractère par son :
 * voyelles `a e E i o O u y @ 2 9`, nasales `A` (an) `I` (in, un) `N` (on),
 * consonnes `p b t d k g f v s z S` (ch) `Z` (j) `m n J` (gn) `l R`, semi-voyelles `j w H`.
 *
 * Un rébus se lit avec l'oreille indulgente du jeu : é et è, o ouvert et fermé, eu et e muet se
 * confondent, et deux sons identiques qui se suivent n'en font qu'un (« ours » + « son » = « ourson »).
 */
object Phonetics {
    private val LETTERS =
        mapOf(
            'A' to "a",
            'B' to "be",
            'C' to "se",
            'D' to "de",
            'E' to "@",
            'F' to "Ef",
            'G' to "Ze",
            'H' to "aS",
            'I' to "i",
            'J' to "Zi",
            'K' to "ka",
            'L' to "El",
            'M' to "Em",
            'N' to "En",
            'O' to "o",
            'P' to "pe",
            'Q' to "ky",
            'R' to "ER",
            'S' to "Es",
            'T' to "te",
            'U' to "y",
            'V' to "ve",
            'X' to "iks",
            'Z' to "zEd",
        )

    private val NUMBERS =
        mapOf(
            1 to listOf("I"),
            2 to listOf("d2"),
            3 to listOf("tRwa"),
            5 to listOf("sIk", "sI"),
            6 to listOf("sis", "si"),
            7 to listOf("sEt"),
            8 to listOf("Hit", "Hi"),
            9 to listOf("n9f"),
            10 to listOf("dis", "di"),
            20 to listOf("vI"),
            100 to listOf("sA"),
        )

    /** Les lettres qu'on sait dire. */
    val letters: Set<Char> get() = LETTERS.keys

    /** Les nombres qu'on sait dire. */
    val numbers: Set<Int> get() = NUMBERS.keys

    /** Ce qu'on peut entendre en lisant [glyph] (plusieurs lectures pour certains nombres). */
    fun readings(glyph: Glyph): List<String> =
        when (glyph) {
            is Glyph.Drawing -> listOf(glyph.picto.sound)
            is Glyph.Letter -> listOfNotNull(LETTERS[glyph.char])
            is Glyph.Numeral -> NUMBERS[glyph.value].orEmpty()
        }

    /** Forme indulgente d'une suite de sons. */
    fun lax(sound: String): String {
        val mapped =
            sound.map {
                when (it) {
                    'E' -> 'e'
                    'O' -> 'o'
                    '9', '@' -> '2'
                    'j' -> 'i'
                    else -> it
                }
            }
        val sb = StringBuilder()
        mapped.forEach { if (sb.isEmpty() || sb.last() != it) sb.append(it) }
        return sb.toString()
    }

    /** Les [glyphs] lus à la suite font-ils entendre [sound] ? */
    fun matches(
        glyphs: List<Glyph>,
        sound: String,
    ): Boolean {
        var heard = listOf("")
        for (g in glyphs) {
            val r = readings(g)
            if (r.isEmpty()) return false
            heard = heard.flatMap { h -> r.map { h + it } }
        }
        val target = lax(sound)
        return heard.any { lax(it) == target }
    }

    /** Comment se dit une lettre ou un nombre, en toutes lettres (pour l'indice). */
    fun spoken(glyph: Glyph): String? =
        when (glyph) {
            is Glyph.Drawing -> null
            is Glyph.Letter -> SPOKEN_LETTERS[glyph.char]
            is Glyph.Numeral -> SPOKEN_NUMBERS[glyph.value]
        }

    private val SPOKEN_LETTERS =
        mapOf(
            'A' to "a",
            'B' to "bé",
            'C' to "cé",
            'D' to "dé",
            'E' to "e",
            'F' to "effe",
            'G' to "gé",
            'H' to "ache",
            'I' to "i",
            'J' to "ji",
            'K' to "ka",
            'L' to "elle",
            'M' to "emme",
            'N' to "enne",
            'O' to "o",
            'P' to "pé",
            'Q' to "cu",
            'R' to "erre",
            'S' to "esse",
            'T' to "té",
            'U' to "u",
            'V' to "vé",
            'X' to "ixe",
            'Z' to "zède",
        )

    private val SPOKEN_NUMBERS =
        mapOf(
            1 to "un",
            2 to "deux",
            3 to "trois",
            5 to "cinq",
            6 to "six",
            7 to "sept",
            8 to "huit",
            9 to "neuf",
            10 to "dix",
            20 to "vingt",
            100 to "cent",
        )
}
