package dev.kevin.kevrebus.domain.model

import dev.kevin.kevrebus.art.Picto

/** Ce qu'on voit dans un rébus : un dessin, une lettre ou un nombre, qu'on lit à voix haute. */
sealed interface Glyph {
    data class Drawing(
        val picto: Picto,
    ) : Glyph

    data class Letter(
        val char: Char,
    ) : Glyph

    data class Numeral(
        val value: Int,
    ) : Glyph
}

/**
 * Un morceau de la réponse. S'il porte des [glyphs], il est caché : le joueur le compose avec ses
 * tuiles en lisant les dessins. Sinon il est donné en clair (les petits mots d'un proverbe).
 * [glue] : collé au morceau précédent, sans espace (« l' » + « oiseau », ou les syllabes d'un mot).
 * [sound] : ce qu'on entend, quand les dessins ne disent pas le mot tel quel (« pie » + R = « Pierre »).
 */
data class Part(
    val text: String,
    val glyphs: List<Glyph> = emptyList(),
    val glue: Boolean = false,
    val sound: String = "",
) {
    val hidden: Boolean get() = glyphs.isNotEmpty()
}

/** Un mot caché par ses sons, ou un proverbe en images. */
enum class RebusKind { WORD, PROVERB }

/** Les tuiles : des morceaux entiers (syllabes, mots) ou des lettres une à une. */
enum class TileMode { CHUNK, LETTER }

/**
 * Un rébus : sa réponse découpée en morceaux, ce qu'on entend ([sound], pour les mots), les tuiles
 * pièges qu'il propose, et pour un proverbe son sens et son origine.
 */
data class Rebus(
    val kind: RebusKind,
    val mode: TileMode,
    val parts: List<Part>,
    val sound: String = "",
    val traps: List<String> = emptyList(),
    val meaning: String = "",
    val origin: String = "",
) {
    /** La réponse entière, telle qu'on l'écrit. */
    val answer: String =
        buildString {
            parts.forEachIndexed { i, p ->
                if (i > 0 && !p.glue) append(' ')
                append(p.text)
            }
        }

    val hiddenParts: List<Int> get() = parts.indices.filter { parts[it].hidden }
}

/** Une case de la réponse, à remplir par une tuile : elle appartient au morceau [part]. */
data class Slot(
    val part: Int,
    val text: String,
)

/** Une tuile du plateau. */
data class Tile(
    val id: Int,
    val text: String,
)

/** Les cases d'un rébus : une par morceau caché, ou une par lettre. */
fun Rebus.slots(): List<Slot> =
    hiddenParts.flatMap { i ->
        val text = parts[i].text
        when (mode) {
            TileMode.CHUNK -> listOf(Slot(i, text))
            TileMode.LETTER -> text.map { Slot(i, it.toString()) }
        }
    }
