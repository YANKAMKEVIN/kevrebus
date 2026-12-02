package dev.kevin.kevrebus.domain.session

import dev.kevin.kevrebus.domain.model.Glyph
import dev.kevin.kevrebus.domain.model.Rebus
import dev.kevin.kevrebus.domain.model.RebusKind

/** Comment se lit un morceau caché : c'est ce que l'indice explique. */
enum class Reading {
    /** Un mot-rébus : on lit les dessins à voix haute et on garde le son, pas l'orthographe. */
    SOUNDS,

    /** Une devinette : dite vite, elle fait entendre le mot caché, écrit autrement. */
    SAY_FAST,

    /** Le mot caché est ce que montre le dessin. */
    PICTURE,
}

/** Un indice : d'abord une explication des dessins d'un morceau, puis, si on redemande, sa réponse. */
sealed interface Hint {
    val part: Int

    /** Ce que montrent les dessins du morceau ([glyphs]) et comment les lire ([reading]) ; l'écran le rédige. */
    data class Explain(
        override val part: Int,
        val glyphs: List<Glyph>,
        val reading: Reading,
    ) : Hint

    data class Reveal(
        override val part: Int,
    ) : Hint
}

/** L'explication d'un morceau : ses dessins et leur lecture, sans donner la réponse. */
object HintText {
    fun reading(
        rebus: Rebus,
        part: Int,
    ): Reading =
        when {
            rebus.kind == RebusKind.WORD -> Reading.SOUNDS
            rebus.parts[part].sound.isNotEmpty() -> Reading.SAY_FAST
            else -> Reading.PICTURE
        }

    fun explain(
        rebus: Rebus,
        part: Int,
    ): Hint.Explain = Hint.Explain(part, rebus.parts[part].glyphs, reading(rebus, part))
}
