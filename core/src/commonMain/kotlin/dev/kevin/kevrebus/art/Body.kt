package dev.kevin.kevrebus.art

/** Le corps : chaque partie dessinée seule, en gros plan. */
object Body {
    val PIED =
        picto("pied", "un pied", "pje", listOf("pied")) {
            ground(18, 76)
            shape("M30 12 L48 12 L50 58 Q72 56 88 66 Q95 78 85 86 L32 86 Q24 86 26 74 Z", Ink.SKIN)
            listOf(Triple(64, 60, 4.2), Triple(72, 62, 4), Triple(79, 65, 3.8), Triple(86, 69, 3.4)).forEach { (x, y, r) ->
                circle(x, y, r, Ink.SKIN)
            }
            line("M40 62 Q44 66 42 70", Ink.SKIN_DARK, 2)
        }

    private fun SketchBuilder.almond(
        cx: Int,
        cy: Int,
        w: Int,
        iris: Float,
    ) {
        shape("M${cx - w} $cy Q$cx ${cy - w * 0.9f} ${cx + w} $cy Q$cx ${cy + w * 0.9f} ${cx - w} $cy Z", Ink.WHITE)
        circle(cx, cy, iris, Ink.BROWN)
        circle(cx, cy, iris * 0.5f, Ink.OUTLINE, flat = true)
        circle(cx - iris * 0.35f, cy - iris * 0.35f, iris * 0.25f, Ink.WHITE, flat = true)
    }

    val YEUX =
        picto("yeux", "des yeux", "j2", listOf("yeux")) {
            almond(27, 54, 20, 8.5f)
            almond(73, 54, 20, 8.5f)
            line("M10 32 Q26 22 42 30", width = 4)
            line("M58 30 Q74 22 90 32", width = 4)
        }

    val OEIL =
        picto("oeil", "un œil", "9j", listOf("œil", "Œil")) {
            almond(50, 54, 42, 17f)
            listOf(20 to 28, 34 to 20, 50 to 17, 66 to 20, 80 to 28).forEach { (x, y) ->
                line("M$x ${y + 8} L${x + (x - 50) / 6} $y", width = 3)
            }
        }

    val COEUR =
        picto("coeur", "un cœur", "k9R", listOf("cœur")) {
            shape("M50 88 Q14 62 12 38 Q12 14 32 14 Q44 14 50 28 Q56 14 68 14 Q88 14 88 38 Q86 62 50 88 Z", Ink.RED)
            line("M24 30 Q26 22 34 22", Ink.WHITE, 4)
        }

    val QUEUE =
        picto("queue", "une queue (de loup)", "k2", listOf("queue")) {
            shape("M14 92 Q28 60 56 52 Q84 44 84 14 Q98 40 90 62 Q76 88 40 92 Z", Ink.GREY)
            shape("M84 14 Q98 40 90 62 Q88 44 80 34 Z", Ink.CREAM, flat = true)
            line("M40 74 Q56 66 70 64", Ink.CHARCOAL, 2)
            line("M58 58 Q72 54 80 44", Ink.CHARCOAL, 2)
        }

    val DENT =
        picto("dent", "une dent", "dA", listOf("dent", "dents")) {
            shape("M28 18 Q50 8 72 18 Q82 40 70 56 Q66 86 58 90 Q54 70 50 66 Q46 70 42 90 Q34 86 30 56 Q18 40 28 18 Z", Ink.WHITE)
            line("M36 26 Q34 36 38 44", Ink.SKY, 3)
            star(80, 14, 9, 3, 4, Ink.YELLOW)
        }

    val BOUCHE =
        picto("bouche", "une bouche", "buS", listOf("bouche", "lèvres")) {
            shape("M8 52 Q28 28 50 40 Q72 28 92 52 Q50 56 8 52 Z", Ink.RED)
            shape("M8 52 Q50 56 92 52 Q72 80 50 80 Q28 80 8 52 Z", Ink.RED)
            line("M8 52 Q50 57 92 52", width = 2.6)
            line("M30 66 Q40 72 50 72", Ink.PINK, 3)
        }

    val LANGUE =
        picto("langue", "une langue", "lAg", listOf("langue")) {
            shape("M14 30 Q50 16 86 30 Q82 62 50 64 Q18 62 14 30 Z", Ink.SKIN_DARK)
            shape("M34 44 Q50 40 66 44 L66 78 Q66 94 50 94 Q34 94 34 78 Z", Ink.PINK)
            line("M50 50 L50 80", Ink.RED, 2)
            line("M14 30 Q50 16 86 30", Ink.RED, 6)
        }

    val OREILLE =
        picto("oreille", "une oreille", "ORej", listOf("oreilles", "oreille")) {
            shape("M40 8 Q82 4 84 40 Q86 62 64 70 Q57 74 58 84 Q56 95 44 92 Q31 88 36 74 Q40 60 33 50 Q20 28 40 8 Z", Ink.SKIN)
            line("M47 24 Q68 22 68 42 Q66 54 54 58", Ink.SKIN_DARK, 4)
            line("M52 40 Q58 44 54 50", Ink.SKIN_DARK, 3)
        }

    val MAIN =
        picto("main", "une main", "mI", listOf("main", "mains", "Mains")) {
            box(31, 16, 10, 40, Ink.SKIN, 5)
            box(42, 8, 10, 44, Ink.SKIN, 5)
            box(53, 10, 10, 42, Ink.SKIN, 5)
            box(64, 20, 9, 34, Ink.SKIN, 4.5)
            tube("M34 66 Q20 58 15 42", Ink.SKIN, 9)
            box(29, 44, 44, 46, Ink.SKIN, 15)
            line("M40 62 Q52 58 62 64", Ink.SKIN_DARK, 2)
            line("M38 72 Q50 70 58 76", Ink.SKIN_DARK, 2)
        }

    val POING =
        picto("poing", "un poing", "pwI", listOf("poing")) {
            box(34, 70, 32, 26, Ink.SKIN, 4)
            box(22, 26, 56, 48, Ink.SKIN, 15)
            listOf(36, 50, 64).forEach { x -> line("M$x 28 L$x 44", Ink.SKIN_DARK, 2) }
            shape("M20 52 Q44 44 64 54 Q62 66 40 66 Q24 64 20 52 Z", Ink.SKIN)
            line("M10 20 L18 26", width = 3)
            line("M6 36 L16 38", width = 3)
            line("M90 20 L82 26", width = 3)
        }

    val FORCE =
        picto("force", "la force (un bras musclé)", "fORs", listOf("force")) {
            tube("M62 70 L68 30", Ink.SKIN, 18)
            circle(69, 22, 13, Ink.SKIN)
            line("M62 16 L76 16", Ink.SKIN_DARK, 2)
            shape("M8 66 Q30 48 56 52 Q78 56 78 76 Q62 92 30 88 Q14 86 8 82 Z", Ink.SKIN)
            line("M30 60 Q46 54 58 62", Ink.SKIN_DARK, 2.4)
            line("M30 66 Q40 60 50 62", Ink.WHITE, 3)
            shape("M0 60 L14 58 L16 88 L0 90 Z", Ink.RED)
        }

    val ODEUR =
        picto("odeur", "une odeur (un nez qui sent)", "od9R", listOf("odeur")) {
            shape("M38 14 Q46 50 28 66 Q26 80 42 80 Q50 86 58 80 Q74 80 70 66 Q54 50 60 14 Z", Ink.SKIN)
            oval(36, 68, 9, 6, Ink.SKIN_DARK, flat = true)
            oval(55, 68, 9, 6, Ink.SKIN_DARK, flat = true)
            listOf(74, 84, 94).forEach { x -> line("M$x 56 Q${x + 6} 46 $x 38 Q${x - 6} 30 $x 20", Ink.GREEN, 2.6) }
        }

    val ALL = listOf(PIED, YEUX, OEIL, COEUR, QUEUE, DENT, BOUCHE, LANGUE, OREILLE, MAIN, POING, FORCE, ODEUR)
}
