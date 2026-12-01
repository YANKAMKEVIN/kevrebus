package dev.kevin.kevrebus.art

/** Objets de la maison et de la cuisine. */
object Home {
    val POT =
        picto("pot", "un pot", "po", listOf("pot")) {
            ground(24, 52)
            shape("M30 40 Q22 62 32 82 Q50 92 68 82 Q78 62 70 40 Z", Ink.ORANGE)
            line("M28 58 Q50 66 72 58", Ink.CREAM, 3)
            line("M30 67 Q50 75 70 67", Ink.CREAM, 2)
            box(25, 31, 50, 11, Ink.ORANGE, 5)
            oval(42, 22, 16, 10, Ink.BROWN)
        }

    val SEAU =
        picto("seau", "un seau", "so", listOf("seau")) {
            ground(26, 48, 84)
            line("M24 36 Q50 2 76 36", Ink.CHARCOAL, 3)
            shape("M26 38 L74 38 L66 86 L34 86 Z", Ink.BLUE)
            line("M30 54 L70 54", Ink.SKY, 3)
            box(22, 32, 56, 9, Ink.BLUE, 4)
        }

    val VERRE =
        picto("verre", "un verre", "vER", listOf("verre")) {
            ground(32, 36, 84)
            shape("M30 16 L70 16 L64 88 L36 88 Z", Ink.SKY)
            shape("M33 46 L67 46 L64 85 L36 85 Z", Ink.BLUE, flat = true)
            line("M38 22 L42 80", Ink.WHITE, 3)
            line("M30 16 L36 88 L64 88 L70 16", width = Sketch.OUTLINE_WIDTH)
        }

    val SOU =
        picto("sou", "un sou (une pièce)", "su", listOf("sou")) {
            circle(50, 52, 34, Ink.GOLD)
            circle(50, 52, 26, Ink.YELLOW, flat = true)
            circle(50, 52, 26, Ink.OCHRE, line = 2)
            circle(50, 52, 9, Ink.CREAM)
            line("M28 36 Q32 27 42 24", Ink.WHITE, 3)
        }

    val RIZ =
        picto("riz", "du riz", "Ri", listOf("riz")) {
            shape("M24 54 Q50 18 76 54 Z", Ink.WHITE)
            listOf(40 to 40, 50 to 32, 60 to 42, 46 to 46, 56 to 49, 33 to 49, 66 to 49, 44 to 36).forEach { (x, y) ->
                line("M$x $y L${x + 3} ${y - 1}", Ink.SAND, 2)
            }
            shape("M16 52 L84 52 Q82 84 50 86 Q18 84 16 52 Z", Ink.RED)
            line("M22 64 Q50 72 78 64", Ink.YELLOW, 3)
        }

    val THE =
        picto("the", "du thé", "te", listOf("thé")) {
            ground(10, 82)
            line("M24 56 Q6 66 24 78", Ink.CHARCOAL, 4)
            shape("M60 60 Q74 56 80 38 L85 40 Q81 64 62 74 Z", Ink.GREY)
            shape("M22 50 Q18 84 42 86 Q66 84 62 50 Z", Ink.GREY)
            shape("M28 50 Q42 36 56 50 Z", Ink.GREY)
            circle(42, 38, 4, Ink.GREY)
            line("M85 41 Q88 52 83 64", Ink.OCHRE, 2)
            shape("M74 62 L91 62 L89 87 L76 87 Z", Ink.SKY)
            shape("M75 70 L90 70 L89 86 L76 86 Z", Ink.ORANGE, flat = true)
            line("M76 70 L89 70", Ink.CREAM, 2.4)
        }

    val LIT =
        picto("lit", "un lit", "li", listOf("lit")) {
            ground(10, 82)
            box(16, 82, 6, 8, Ink.BROWN)
            box(80, 82, 6, 8, Ink.BROWN)
            box(10, 28, 12, 58, Ink.WOOD, 3)
            box(80, 50, 9, 36, Ink.WOOD, 3)
            box(20, 58, 64, 20, Ink.WHITE, 4)
            box(40, 50, 46, 28, Ink.BLUE, 6)
            line("M46 60 L80 60", Ink.SKY, 2.2)
            line("M46 68 L80 68", Ink.SKY, 2.2)
            oval(20, 44, 24, 15, Ink.WHITE)
        }

    val BAS =
        picto("bas", "un bas (une longue chaussette)", "ba", listOf("bas")) {
            shape("M38 10 L62 10 L62 60 Q62 70 72 72 L84 74 Q95 78 90 88 L48 88 Q38 88 38 76 Z", Ink.PINK)
            shape("M80 74 Q95 78 90 88 L80 88 Z", Ink.RED, flat = true)
            line("M39 30 L61 30", Ink.RED, 3)
            line("M39 44 L61 44", Ink.RED, 3)
            box(35, 6, 30, 10, Ink.RED, 3)
        }

    val LAINE =
        picto("laine", "de la laine", "lEn", listOf("laine")) {
            circle(50, 54, 28, Ink.PINK)
            line("M27 46 Q50 30 73 46", Ink.RED, 2.2)
            line("M24 58 Q50 42 77 58", Ink.RED, 2.2)
            line("M30 72 Q50 58 72 72", Ink.RED, 2.2)
            line("M40 28 Q30 54 44 81", Ink.RED, 2.2)
            line("M72 74 Q84 88 95 80", Ink.RED, 2.6)
            tube("M18 18 L74 84", Ink.WOOD, 3)
            tube("M82 16 L28 84", Ink.WOOD, 3)
            circle(18, 18, 4, Ink.YELLOW)
            circle(82, 16, 4, Ink.YELLOW)
        }

    val PANIER =
        picto("panier", "un panier", "panje", listOf("panier")) {
            ground(20, 60)
            tube("M26 46 Q50 4 74 46", Ink.WOOD, 5)
            shape("M18 44 L82 44 L74 86 L26 86 Z", Ink.OCHRE)
            line("M21 58 L79 58", Ink.BROWN, 2)
            line("M23 72 L77 72", Ink.BROWN, 2)
            listOf(32, 42, 52, 62, 72).forEach { x -> line("M$x 46 L${x - 2} 85", Ink.BROWN, 1.6) }
            box(14, 40, 72, 8, Ink.WOOD, 4)
        }

    val CRUCHE =
        picto("cruche", "une cruche", "kRyS", listOf("cruche")) {
            ground(24, 52)
            tube("M64 34 Q88 36 76 64", Ink.ORANGE, 6)
            shape("M36 18 L22 10 L36 28 Z", Ink.ORANGE)
            shape("M34 30 Q20 50 26 74 Q34 90 50 90 Q66 90 74 74 Q80 50 66 30 Z", Ink.ORANGE)
            box(38, 16, 24, 16, Ink.ORANGE, 4)
            box(34, 11, 32, 8, Ink.ORANGE, 4)
            line("M27 60 Q50 68 73 60", Ink.CREAM, 2.4)
            line("M30 50 L36 46 L42 50 L48 46 L54 50 L60 46 L66 50 L70 47", Ink.BROWN, 2)
        }

    val MIROIR =
        picto("miroir", "un miroir", "miRwaR", listOf("miroir")) {
            box(45, 66, 10, 28, Ink.WOOD, 4)
            oval(22, 6, 56, 66, Ink.WOOD)
            oval(28, 12, 44, 54, Ink.SKY)
            line("M40 22 L33 40", Ink.WHITE, 4)
            line("M47 20 L43 28", Ink.WHITE, 3)
        }

    val COUPE =
        picto("coupe", "une coupe", "kup", listOf("coupe")) {
            ground(26, 48)
            tube("M26 20 Q8 20 14 34 Q18 42 30 40", Ink.GOLD, 4)
            tube("M74 20 Q92 20 86 34 Q82 42 70 40", Ink.GOLD, 4)
            box(45, 50, 10, 24, Ink.GOLD)
            box(30, 72, 40, 11, Ink.GOLD, 4)
            shape("M24 12 L76 12 Q76 48 50 55 Q24 48 24 12 Z", Ink.GOLD)
            line("M33 18 Q33 34 41 42", Ink.WHITE, 3)
        }

    val PORTE =
        picto("porte", "une porte", "pORt", listOf("porte")) {
            box(18, 6, 64, 84, Ink.BROWN, 4)
            box(25, 13, 50, 77, Ink.WOOD, 2)
            line("M42 15 L42 88", Ink.BROWN, 2)
            line("M58 15 L58 88", Ink.BROWN, 2)
            shape("M50 24 L58 34 L50 44 L42 34 Z", Ink.BROWN, flat = true)
            shape("M50 52 L56 59 L50 66 L44 59 Z", Ink.OCHRE, flat = true)
            circle(67, 58, 3.5, Ink.GOLD)
            box(12, 88, 76, 7, Ink.STONE, 2)
        }

    val ASSIETTE =
        picto("assiette", "un repas", "manZe", listOf("manger", "dîne")) {
            line("M42 34 Q37 27 42 20", Ink.GREY, 2)
            line("M54 34 Q49 27 54 20", Ink.GREY, 2)
            line("M14 28 L18 80", Ink.GREY, 3)
            line("M10 28 L12 44 Q14 48 18 48", Ink.GREY, 2)
            line("M18 28 L18 44", Ink.GREY, 2)
            oval(80, 20, 10, 15, Ink.GREY)
            line("M85 35 L82 80", Ink.GREY, 3)
            oval(22, 40, 56, 42, Ink.WHITE)
            oval(30, 46, 40, 30, Ink.CREAM, flat = true)
            shape("M32 66 Q42 48 56 56 Q64 50 68 66 Z", Ink.ORANGE)
            circle(44, 60, 4, Ink.RED)
            shape("M56 58 Q62 54 64 60 Q60 62 56 58 Z", Ink.LEAF)
        }

    val OMELETTE =
        picto("omelette", "une omelette", "omlEt", listOf("omelette")) {
            box(68, 47, 30, 8, Ink.CHARCOAL, 4)
            circle(42, 52, 33, Ink.CHARCOAL)
            circle(42, 52, 27, Ink.GREY, flat = true)
            shape("M20 50 Q22 30 42 28 Q63 29 65 48 Q65 72 44 74 Q20 74 20 50 Z", Ink.YELLOW)
            circle(34, 44, 3, Ink.OCHRE, flat = true)
            circle(52, 60, 3.5, Ink.OCHRE, flat = true)
            circle(48, 40, 2, Ink.GREEN, flat = true)
            circle(36, 60, 2, Ink.GREEN, flat = true)
            circle(56, 46, 2, Ink.GREEN, flat = true)
        }

    val REMEDE =
        picto("remede", "un remède", "R@mEd", listOf("remède")) {
            ground(22, 70)
            box(28, 38, 44, 50, Ink.BROWN, 8)
            box(42, 24, 16, 16, Ink.BROWN, 3)
            box(40, 14, 20, 12, Ink.WOOD, 3)
            box(34, 52, 32, 24, Ink.CREAM, 3)
            box(46, 56, 8, 16, Ink.RED, flat = true)
            box(42, 60, 16, 8, Ink.RED, flat = true)
            shape("M76 88 Q94 70 88 50 Q70 62 76 88 Z", Ink.LEAF)
            line("M77 86 Q82 70 87 54", Ink.GREEN, 1.8)
        }

    val MANCHE =
        picto("manche", "une manche", "mAS", listOf("manche")) {
            shape("M34 22 L16 42 L24 50 L34 40 Z", Ink.STONE)
            shape("M34 20 L66 20 L66 88 L34 88 Z", Ink.STONE)
            shape("M66 20 L92 62 L80 69 L66 42 Z", Ink.BLUE)
            shape("M80 69 L92 62 L96 69 L84 76 Z", Ink.NAVY)
            shape("M42 20 L50 31 L58 20 Z", Ink.WHITE)
            circle(50, 44, 2.2, Ink.CREAM)
            circle(50, 58, 2.2, Ink.CREAM)
            circle(50, 72, 2.2, Ink.CREAM)
        }

    val ALL =
        listOf(POT, SEAU, VERRE, SOU, RIZ, THE, LIT, BAS, LAINE, PANIER, CRUCHE, MIROIR, COUPE, PORTE, ASSIETTE, OMELETTE, REMEDE, MANCHE)
}
