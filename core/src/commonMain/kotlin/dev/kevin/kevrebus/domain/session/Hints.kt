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
            is Glyph.Letter -> "la lettre ${glyph.char}, qui se dit « ${Phonetics.spoken(glyph)} »"
            is Glyph.Numeral -> "le nombre ${glyph.value}, qui se dit « ${Phonetics.spoken(glyph)} »"
        }

    fun explain(
        rebus: Rebus,
        part: Int,
    ): String {
        val p = rebus.parts[part]
        val seen = p.glyphs.joinToString(", puis ") { describe(it) }
        val how =
            when {
                rebus.kind == RebusKind.WORD ->
                    "Dis-le à voix haute et garde seulement le son : le mot caché ne s'écrit pas pareil."
                p.sound.isNotEmpty() ->
                    "Dis-le vite à voix haute : tu entends le mot caché, mais il s'écrit autrement."
                else -> "Le mot caché, c'est son nom, tel qu'il s'écrit dans la phrase (peut-être au pluriel)."
            }
        return "Ici, on voit $seen. $how"
    }
}
