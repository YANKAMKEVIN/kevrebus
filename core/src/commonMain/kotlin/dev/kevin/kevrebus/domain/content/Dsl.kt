package dev.kevin.kevrebus.domain.content

import dev.kevin.kevrebus.art.Picto
import dev.kevin.kevrebus.domain.model.Glyph
import dev.kevin.kevrebus.domain.model.Part
import dev.kevin.kevrebus.domain.model.Rebus
import dev.kevin.kevrebus.domain.model.RebusKind
import dev.kevin.kevrebus.domain.model.TileMode

/** Un mot caché sous des dessins qui ne le disent pas tel quel : on en donne le son. */
class Riddle(
    val sound: String,
    val items: List<Any>,
)

fun riddle(
    sound: String,
    vararg items: Any,
): Riddle = Riddle(sound, items.toList())

/** Un dessin, une lettre (Char) ou un nombre (Int), ou une liste de ceux-ci. */
fun glyphs(item: Any): List<Glyph> =
    when (item) {
        is Picto -> listOf(Glyph.Drawing(item))
        is Char -> listOf(Glyph.Letter(item))
        is Int -> listOf(Glyph.Numeral(item))
        is List<*> -> item.flatMap { glyphs(requireNotNull(it)) }
        is Riddle -> glyphs(item.items)
        else -> throw IllegalArgumentException("Glyphe inconnu : $item")
    }

/**
 * Un mot-rébus : chaque morceau de l'orthographe ([pieces], dans l'ordre) est porté par ses dessins.
 * [sound] est ce qu'on entend en lisant les dessins à la suite.
 */
fun word(
    sound: String,
    vararg pieces: Pair<String, Any>,
    mode: TileMode = TileMode.CHUNK,
    traps: List<String> = emptyList(),
): Rebus =
    Rebus(
        kind = RebusKind.WORD,
        mode = mode,
        parts = pieces.mapIndexed { i, (text, item) -> Part(text, glyphs(item), glue = i > 0) },
        sound = sound,
        traps = traps,
    )

/**
 * Un proverbe en images : les mots entre crochets sont cachés, chacun sous le dessin (ou la devinette)
 * donné dans [hidden], dans l'ordre. Le reste s'affiche en clair.
 */
fun proverb(
    text: String,
    vararg hidden: Any,
    meaning: String,
    origin: String,
    traps: List<String> = emptyList(),
): Rebus {
    val parts = ArrayList<Part>()
    var k = 0
    text.split(' ').filter { it.isNotEmpty() }.forEach { token ->
        SEGMENT.findAll(token).forEachIndexed { j, m ->
            val glue = j > 0
            val inside = m.groupValues[1]
            if (inside.isNotEmpty()) {
                require(k < hidden.size) { "Il manque un dessin pour : $text" }
                val spec = hidden[k++]
                parts += Part(inside, glyphs(spec), glue, (spec as? Riddle)?.sound.orEmpty())
            } else {
                parts += Part(m.value, glue = glue)
            }
        }
    }
    require(k == hidden.size) { "Dessins en trop pour : $text" }
    return Rebus(RebusKind.PROVERB, TileMode.CHUNK, parts, traps = traps, meaning = meaning, origin = origin)
}

private val SEGMENT = Regex("\\[([^\\]]+)\\]|[^\\[]+")
