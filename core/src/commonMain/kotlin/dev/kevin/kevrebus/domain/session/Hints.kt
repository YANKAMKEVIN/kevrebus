package dev.kevin.kevrebus.domain.session

import dev.kevin.kevrebus.domain.model.Glyph
import dev.kevin.kevrebus.domain.model.Rebus
import dev.kevin.kevrebus.domain.model.RebusKind
import dev.kevin.kevrebus.domain.rules.Phonetics

/** Un indice : d'abord une explication des dessins d'un morceau, puis, si on redemande, sa réponse. */
sealed interface Hint {
    val part: Int

    data class Explain(
        override val part: Int,
        val text: String,
    ) : Hint

    data class Reveal(
        override val part: Int,
    ) : Hint
}

/** Les phrases des indices : elles expliquent comment lire, sans donner la réponse. */
object HintText {
    /** Ce que montre un dessin, une lettre ou un nombre. */
    fun describe(glyph: Glyph): String =
        when (glyph) {
            is Glyph.Drawing -> glyph.picto.label
            is Glyph.Letter -> "la lettre ${glyph.char} (« ${Phonetics.spoken(glyph)} »)"
            is Glyph.Numeral -> "le nombre ${glyph.value} (« ${Phonetics.spoken(glyph)} »)"
        }

    fun explain(
        rebus: Rebus,
        part: Int,
    ): String {
        val p = rebus.parts[part]
        val seen = p.glyphs.joinToString(" puis ") { describe(it) }.replaceFirstChar { it.uppercase() }
        val how =
            when {
                rebus.kind == RebusKind.WORD -> "lis à voix haute et garde le son, pas l'orthographe."
                p.sound.isNotEmpty() -> "dis-le vite, tu entends le mot caché, écrit autrement."
                else -> "le mot caché, c'est ce que montre le dessin."
            }
        return "$seen : $how"
    }
}
