package dev.kevin.kevrebus.art

/**
 * Formes faites de plusieurs ronds (nuage, fumée, feuillage) : contour d'abord, puis le remplissage
 * par-dessus, pour qu'il ne reste que le contour extérieur.
 */
fun SketchBuilder.blob(
    ink: Ink,
    vararg circles: Triple<Number, Number, Number>,
) {
    circles.forEach { (x, y, r) -> circle(x, y, r, ink) }
    circles.forEach { (x, y, r) -> circle(x, y, r, ink, flat = true) }
}

/** Le ciel, l'eau et le feu. */
object Sky {
    private fun SketchBuilder.drop(
        x: Int,
        y: Int,
    ) = shape("M$x ${y - 7} Q${x + 5} $y $x ${y + 4} Q${x - 5} $y $x ${y - 7} Z", Ink.BLUE)

    val PLUIE =
        picto("pluie", "la pluie", "plHi", listOf("pluie")) {
            listOf(28 to 64, 46 to 72, 64 to 62, 36 to 86, 56 to 88, 74 to 80).forEach { (x, y) -> drop(x, y) }
            blob(Ink.GREY, Triple(32, 40, 16), Triple(52, 30, 20), Triple(71, 40, 15), Triple(50, 44, 16))
        }

    val SOLEIL =
        picto("soleil", "le soleil", "sOlEj", listOf("soleil", "jour")) {
            star(50, 50, 45, 31, 12, Ink.ORANGE)
            circle(50, 50, 27, Ink.YELLOW)
            line("M34 40 Q38 30 48 28", Ink.WHITE, 3)
        }

    val TEMPETE =
        picto("tempete", "la tempête", "tApEt", listOf("tempête")) {
            listOf(24, 40, 56, 72).forEach { x -> line("M$x 62 L${x - 8} 82", Ink.BLUE, 2.6) }
            shape("M54 50 L40 72 L52 72 L44 94 L68 64 L56 64 L64 50 Z", Ink.YELLOW)
            blob(Ink.CHARCOAL, Triple(30, 36, 16), Triple(52, 26, 20), Triple(72, 36, 16), Triple(50, 44, 14))
            line("M6 20 Q14 14 20 20", Ink.GREY, 2)
            line("M82 58 Q90 52 96 58", Ink.GREY, 2)
        }

    val FUMEE =
        picto("fumee", "de la fumée", "fyme", listOf("fumée")) {
            blob(Ink.GREY, Triple(50, 62, 9), Triple(43, 46, 12), Triple(55, 28, 15), Triple(40, 14, 9))
            box(38, 68, 24, 24, Ink.RED, 2)
            line("M38 76 L62 76", Ink.BROWN, 1.6)
            line("M38 84 L62 84", Ink.BROWN, 1.6)
            line("M50 68 L50 76", Ink.BROWN, 1.6)
            line("M44 76 L44 84", Ink.BROWN, 1.6)
            line("M56 76 L56 84", Ink.BROWN, 1.6)
        }

    val FEU =
        picto("feu", "du feu", "f2", listOf("feu")) {
            shape("M50 6 Q66 30 72 46 Q78 66 62 78 L38 78 Q22 66 28 46 Q34 30 50 6 Z", Ink.RED)
            shape("M50 26 Q62 44 64 56 Q66 72 50 78 Q34 72 36 56 Q38 44 50 26 Z", Ink.ORANGE, flat = true)
            shape("M50 46 Q58 56 58 65 Q58 77 50 77 Q42 77 42 65 Q42 56 50 46 Z", Ink.YELLOW, flat = true)
            oval(4, 74, 20, 15, Ink.STONE)
            oval(76, 74, 20, 15, Ink.STONE)
            tube("M22 88 L78 72", Ink.WOOD, 7)
            tube("M22 72 L78 88", Ink.WOOD, 7)
        }

    val EAU =
        picto("eau", "de l'eau", "o", listOf("eau", "eaux")) {
            shape("M50 8 Q76 46 74 62 Q72 88 50 88 Q28 88 26 62 Q24 46 50 8 Z", Ink.BLUE)
            shape("M36 58 Q36 72 46 78 Q34 76 32 62 Z", Ink.SKY, flat = true)
            circle(40, 52, 3, Ink.WHITE, flat = true)
        }

    val MARE =
        picto("mare", "une mare", "maR", listOf("mare")) {
            oval(6, 48, 88, 38, Ink.BLUE)
            oval(18, 56, 60, 20, Ink.SKY, flat = true)
            line("M30 66 L46 66", Ink.WHITE, 2)
            line("M56 72 L68 72", Ink.WHITE, 2)
            oval(54, 58, 22, 9, Ink.LEAF)
            circle(70, 60, 3.5, Ink.PINK)
            listOf(12 to 20, 18 to 30, 84 to 26).forEach { (x, top) ->
                line("M$x 64 Q${x - 2} 44 $x $top", Ink.GREEN, 3)
                oval(x - 3, top - 2, 6, 14, Ink.BROWN)
            }
        }

    val RIVIERE =
        picto("riviere", "une rivière", "RivjER", listOf("rivière", "rivières")) {
            box(4, 4, 92, 92, Ink.LEAF, 14, flat = true)
            shape("M40 4 L60 4 Q74 30 58 50 Q40 72 78 96 L16 96 Q4 70 32 50 Q48 32 40 4 Z", Ink.BLUE)
            line("M46 20 L52 20", Ink.WHITE, 2)
            line("M38 56 L48 56", Ink.WHITE, 2)
            line("M34 80 L50 80", Ink.WHITE, 2)
            circle(82, 30, 8, Ink.GREEN)
            circle(16, 22, 6, Ink.GREEN)
        }

    val RUISSEAU =
        picto("ruisseau", "un ruisseau", "Rhiso", listOf("ruisseaux", "ruisseau")) {
            box(4, 4, 92, 92, Ink.LEAF, 14, flat = true)
            tube("M34 4 Q62 28 42 52 Q24 72 58 96", Ink.BLUE, 7)
            listOf(Triple(22, 30, 6), Triple(62, 44, 7), Triple(28, 70, 5), Triple(70, 80, 6), Triple(56, 16, 4)).forEach { (x, y, r) ->
                circle(x, y, r, Ink.STONE)
            }
        }

    val ROND =
        picto("rond", "un rond", "RN", listOf("rond")) {
            circle(50, 50, 32, Ink.OUTLINE, line = 14)
            circle(50, 50, 32, Ink.RED, line = 9)
        }

    val OEUF =
        picto("oeuf", "un œuf", "2", listOf("œuf", "œufs", "Œufs")) {
            ground(26, 48, 84)
            oval(28, 14, 44, 72, Ink.WHITE)
            shape("M62 30 Q74 52 66 76 Q58 84 48 84 Q66 70 62 30 Z", Ink.SAND, flat = true)
            line("M38 30 Q34 40 35 50", Ink.WHITE, 3)
        }

    val NID =
        picto("nid", "un nid", "ni", listOf("nid")) {
            oval(28, 30, 17, 22, Ink.CREAM)
            oval(43, 26, 17, 24, Ink.CREAM)
            oval(57, 32, 16, 20, Ink.SKY)
            shape("M8 48 Q50 42 92 48 Q88 84 50 86 Q12 84 8 48 Z", Ink.BROWN)
            listOf(56, 64, 72).forEach { y -> line("M14 $y Q50 ${y + 8} 86 $y", Ink.WOOD, 2) }
            line("M6 46 L20 52", Ink.WOOD, 2.4)
            line("M94 44 L80 52", Ink.WOOD, 2.4)
            line("M30 82 L22 92", Ink.WOOD, 2.4)
        }

    val CORNE =
        picto("corne", "une corne", "kORn", listOf("corne")) {
            shape("M26 90 Q16 46 70 12 Q78 8 78 16 Q56 34 58 56 Q56 74 54 90 Z", Ink.CREAM)
            line("M27 78 Q40 74 54 78", Ink.SAND, 3)
            line("M26 64 Q42 60 56 64", Ink.SAND, 3)
            line("M30 48 Q46 44 59 48", Ink.SAND, 3)
            line("M40 32 Q52 30 64 34", Ink.SAND, 3)
            box(22, 86, 36, 8, Ink.BROWN, 3)
        }

    val PAS =
        picto("pas", "des pas", "pa", listOf("pas")) {
            fun foot(
                x: Int,
                y: Int,
            ) {
                oval(x, y, 20, 34, Ink.BROWN)
                listOf(Triple(x + 2, y - 4, 3.6), Triple(x + 7, y - 7, 3.2), Triple(x + 12, y - 8, 3), Triple(x + 17, y - 6, 2.6))
                    .forEach { (cx, cy, r) -> circle(cx, cy, r, Ink.BROWN) }
            }
            foot(22, 58)
            foot(58, 22)
        }

    val ALL = listOf(PLUIE, SOLEIL, TEMPETE, FUMEE, FEU, EAU, MARE, RIVIERE, RUISSEAU, ROND, OEUF, NID, CORNE, PAS)
}
