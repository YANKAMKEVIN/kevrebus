package dev.kevin.kevrebus.art

/**
 * Un pictogramme de la bibliothèque : son dessin, ce qu'on y voit ([label], avec l'article, pour
 * l'indice), les mots qu'il peut écrire tel quel ([words]) et ce qu'on entend en le nommant
 * ([sound], en notation phonétique simplifiée, voir `Phonetics`).
 */
class Picto(
    val id: String,
    val label: String,
    val sound: String,
    val words: List<String>,
    val art: Sketch,
) {
    override fun toString(): String = id
}

/** Déclare un pictogramme. */
fun picto(
    id: String,
    label: String,
    sound: String,
    words: List<String>,
    block: SketchBuilder.() -> Unit,
): Picto = Picto(id, label, sound, words, sketch(block))
