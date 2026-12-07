package dev.kevin.kevrebus.style

/**
 * La palette de l'habillage « Cahier d'écolier », en ARGB : le papier réglé Seyès, l'encre violette du
 * stylo-plume, le rouge de la correction et le bleu des lignes. L'interface en fait ses couleurs Compose ;
 * les contrastes des textes sont vérifiés par les tests du moteur ([ColorScience]).
 */
object CahierPalette {
    /** Le papier du cahier, et le papier plus blanc des fiches et des étiquettes collées dessus. */
    const val PAPER = 0xFFF8F6EEL
    const val SHEET = 0xFFFFFDF7L

    /** L'encre violette, sa nuance appuyée (relief des étiquettes) et sa nuance claire (textes secondaires). */
    const val INK = 0xFF5B3FA0L
    const val INK_DEEP = 0xFF3F2A75L
    const val INK_SOFT = 0xFF6A5590L

    /** Le rouge de la correction : marge, soulignés à la règle, tampons, appréciations du maître. */
    const val RED = 0xFFC7372FL

    /** Le bleu des lignes Seyès (décor seulement, jamais un texte). */
    const val SEYES = 0xFF8DB7E0L

    /** L'encre verte : ce que l'indice a révélé. */
    const val GREEN = 0xFF0F7B6CL

    /** Le surligneur jaune : ce dont parle l'indice. */
    const val HIGHLIGHTER = 0xFFFFE45CL

    /** Le buvard rose (réponse fausse). */
    const val BLOTTER = 0xFFF3D3D6L

    /** La trousse : crayon à papier jaune et son bois, gomme bicolore, éponge du tableau. */
    const val PENCIL = 0xFFF2C230L
    const val PENCIL_WOOD = 0xFFE8C08AL
    const val GRAPHITE = 0xFF3C3A40L
    const val ERASER_PINK = 0xFFE98FA0L
    const val ERASER_BLUE = 0xFF6C9BD2L
    const val SPONGE = 0xFFE9C94AL
    const val SPONGE_HOLE = 0xFFB8962AL

    const val WHITE = 0xFFFFFFFFL

    /** Voile violet nuit sous les fenêtres, et sa teinte pleine (pour les contrastes). */
    const val SCRIM = 0xD92A1F45L
    const val SCRIM_SOLID = 0xFF2A1F45L
}
