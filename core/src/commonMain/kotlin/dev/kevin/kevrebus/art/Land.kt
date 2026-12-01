package dev.kevin.kevrebus.art

/** Plantes, fruits et paysages. */
object Land {
    private fun SketchBuilder.hut(
        x: Float,
        y: Float,
        k: Float,
    ) {
        box(x - 16 * k, y - 22 * k, 32 * k, 22 * k, Ink.SAND, 2 * k)
        box(x - 5 * k, y - 15 * k, 10 * k, 15 * k, Ink.BROWN, 4 * k)
        shape("M${x - 24 * k} ${y - 18 * k} L$x ${y - 46 * k} L${x + 24 * k} ${y - 18 * k} Z", Ink.OCHRE)
        line("M${x - 8 * k} ${y - 36 * k} L${x - 12 * k} ${y - 20 * k}", Ink.BROWN, 1.4f * k)
        line("M${x + 8 * k} ${y - 36 * k} L${x + 12 * k} ${y - 20 * k}", Ink.BROWN, 1.4f * k)
    }

    val ROSE =
        picto("rose", "une rose", "Roz", listOf("rose")) {
            tube("M50 50 Q46 70 50 92", Ink.GREEN, 4)
            shape("M49 72 Q32 60 24 70 Q36 80 49 74 Z", Ink.LEAF)
            shape("M51 64 Q66 52 76 62 Q64 72 51 66 Z", Ink.LEAF)
            shape("M36 46 L50 58 L64 46 Z", Ink.GREEN)
            circle(50, 34, 20, Ink.RED)
            line("M50 24 Q63 26 58 38 Q50 46 42 38 Q40 30 48 30 Q54 32 52 36", width = 2)
            line("M33 30 Q36 20 46 16", width = 2)
        }

    val PIN =
        picto("pin", "un pin", "pI", listOf("pin")) {
            ground(24, 52)
            box(45, 72, 10, 18, Ink.BROWN, 2)
            shape("M50 40 L84 76 L16 76 Z", Ink.GREEN)
            shape("M50 24 L76 56 L24 56 Z", Ink.GREEN)
            shape("M50 6 L70 36 L30 36 Z", Ink.GREEN)
        }

    val HERBE =
        picto("herbe", "de l'herbe", "ERb", listOf("herbe")) {
            ground(6, 88)
            listOf(Triple(14, 30, Ink.GREEN), Triple(30, 12, Ink.LEAF), Triple(46, 24, Ink.GREEN), Triple(60, 8, Ink.LEAF))
                .plus(listOf(Triple(76, 22, Ink.GREEN), Triple(88, 36, Ink.LEAF), Triple(38, 40, Ink.LEAF), Triple(68, 44, Ink.GREEN)))
                .forEach { (x, top, ink) -> shape("M${x - 6} 90 Q${x - 4} 60 ${x + 2} $top Q${x + 4} 60 ${x + 6} 90 Z", ink) }
        }

    val EPINES =
        picto("epines", "des épines", "epin", listOf("épines")) {
            tube("M50 96 Q42 50 56 6", Ink.GREEN, 8)
            listOf(80 to -1, 66 to 1, 52 to -1, 38 to 1, 24 to -1).forEach { (y, side) ->
                val x = if (side < 0) 46 else 52
                shape("M$x $y L${x + side * 16} ${y - 6} L$x ${y - 8} Z", Ink.BROWN)
            }
        }

    private fun SketchBuilder.flower(
        cx: Float,
        cy: Float,
        r: Float,
        ink: Ink,
    ) {
        star(cx, cy, r, r * 0.55f, 5, ink)
        circle(cx, cy, r * 0.28f, Ink.YELLOW)
    }

    val FLEUR =
        picto("fleur", "des fleurs", "flER", listOf("fleurs", "fleur")) {
            tube("M40 52 Q38 74 46 92", Ink.GREEN, 4)
            tube("M72 72 Q72 84 66 92", Ink.GREEN, 4)
            shape("M44 80 Q28 70 22 80 Q32 90 44 84 Z", Ink.LEAF)
            flower(40f, 36f, 26f, Ink.RED)
            flower(74f, 62f, 16f, Ink.PINK)
        }

    val FRUIT =
        picto("fruit", "un fruit (une mangue)", "fRHi", listOf("fruits", "fruit")) {
            tube("M40 26 Q38 16 44 8", Ink.BROWN, 3)
            shape("M44 14 Q60 2 76 12 Q62 22 44 14 Z", Ink.GREEN)
            shape("M30 30 Q60 16 76 40 Q90 70 62 84 Q34 92 24 66 Q16 44 30 30 Z", Ink.ORANGE)
            shape("M30 32 Q44 26 52 32 Q40 40 26 50 Q24 38 30 32 Z", Ink.LEAF, flat = true)
            shape("M62 50 Q76 56 72 72 Q66 62 62 50 Z", Ink.RED, flat = true)
            line("M66 44 Q74 50 74 58", Ink.WHITE, 3)
        }

    val ARBRE =
        picto("arbre", "un arbre (un baobab)", "aRbR", listOf("arbre")) {
            ground(14, 72)
            tube("M44 44 Q34 32 24 28", Ink.BROWN, 5)
            tube("M56 44 Q66 32 76 28", Ink.BROWN, 5)
            tube("M50 42 L50 22", Ink.BROWN, 5)
            blob(Ink.GREEN, Triple(22, 26, 13), Triple(38, 16, 14), Triple(50, 12, 13), Triple(63, 16, 14), Triple(78, 26, 13))
            shape("M34 92 Q40 70 38 52 Q36 44 40 40 L60 40 Q64 44 62 52 Q60 70 66 92 Z", Ink.WOOD)
            line("M46 52 Q44 70 46 88", Ink.BROWN, 2)
            line("M56 56 Q58 72 56 86", Ink.BROWN, 2)
        }

    val MOUSSE =
        picto("mousse", "de la mousse", "mus", listOf("mousse")) {
            ground(12, 78)
            oval(14, 48, 72, 40, Ink.STONE)
            blob(Ink.GREEN, Triple(26, 54, 9), Triple(38, 48, 11), Triple(52, 46, 12), Triple(66, 50, 10), Triple(76, 56, 7))
            listOf(30 to 50, 44 to 42, 58 to 44, 70 to 50, 36 to 56, 52 to 54).forEach { (x, y) ->
                circle(x, y, 1.8, Ink.LEAF, flat = true)
            }
        }

    val MURE =
        picto("mure", "une mûre", "myR", listOf("mûres", "mûre")) {
            shape("M50 26 Q34 6 20 14 Q30 28 50 30 Z", Ink.GREEN)
            shape("M50 26 Q66 6 80 14 Q70 28 50 30 Z", Ink.GREEN)
            listOf(40 to 40, 52 to 38, 63 to 42, 34 to 52, 46 to 50, 58 to 51, 68 to 54, 40 to 62, 52 to 62, 63 to 64, 46 to 74, 57 to 74)
                .forEach { (x, y) -> circle(x, y, 7.5, Ink.PURPLE) }
            circle(42, 46, 2, Ink.WHITE, flat = true)
        }

    val CHEMIN =
        picto("chemin", "un chemin", "S@mI", listOf("chemins", "chemin")) {
            box(4, 4, 92, 92, Ink.LEAF, 14, flat = true)
            shape("M24 96 Q34 70 52 56 Q70 42 50 26 Q44 18 48 6 L56 6 Q56 18 62 26 Q84 44 68 60 Q54 74 76 96 Z", Ink.SAND)
            box(16, 30, 4, 12, Ink.BROWN, flat = true)
            circle(18, 26, 9, Ink.GREEN)
            box(80, 56, 4, 12, Ink.BROWN, flat = true)
            circle(82, 52, 9, Ink.GREEN)
        }

    val BOIS =
        picto("bois", "du bois", "bwa", listOf("bois")) {
            ground(12, 76)
            listOf(30 to 74, 50 to 74, 70 to 74, 40 to 55, 60 to 55, 50 to 36).forEach { (x, y) ->
                circle(x, y, 11, Ink.WOOD)
                circle(x, y, 6.5, Ink.SAND, flat = true)
                circle(x, y, 3, Ink.WOOD, line = 1.4)
            }
        }

    val VILLAGE =
        picto("village", "un village", "vilaZ", listOf("village")) {
            box(4, 74, 92, 16, Ink.SAND, 8, flat = true)
            hut(50f, 66f, 0.8f)
            hut(24f, 86f, 0.85f)
            hut(76f, 86f, 0.85f)
        }

    val TOIT =
        picto("toit", "un toit", "twa", listOf("toit")) {
            ground(12, 76)
            box(24, 56, 52, 32, Ink.SAND, 3)
            box(43, 66, 14, 22, Ink.BROWN, 5)
            shape("M6 62 L50 8 L94 62 Q50 70 6 62 Z", Ink.OCHRE)
            listOf(-2, -1, 0, 1, 2).forEach { i -> line("M${50 + i * 3} 16 L${50 + i * 17} 62", Ink.BROWN, 1.6) }
        }

    val ALL = listOf(ROSE, PIN, HERBE, EPINES, FLEUR, FRUIT, ARBRE, MOUSSE, MURE, CHEMIN, BOIS, VILLAGE, TOIT)
}
