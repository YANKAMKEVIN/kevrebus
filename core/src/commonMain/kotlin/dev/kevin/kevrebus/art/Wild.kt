package dev.kevin.kevrebus.art

/** Animaux de la brousse, du fleuve et de la mer. */
object Wild {
    val THON =
        picto("thon", "un thon", "tN", listOf("thon")) {
            shape("M76 50 L94 30 L90 50 L94 70 Z", Ink.NAVY)
            shape("M40 37 L52 22 L58 40 Z", Ink.NAVY)
            shape("M6 50 Q34 28 80 44 L82 50 L80 56 Q34 72 6 50 Z", Ink.BLUE)
            shape("M10 52 Q40 70 78 54 Q40 60 10 52 Z", Ink.SKY, flat = true)
            listOf(62, 68, 74).forEach { x -> shape("M$x 41 L${x + 3} 36 L${x + 5} 42 Z", Ink.YELLOW) }
            line("M27 40 Q31 50 27 60", Ink.NAVY, 2)
            eye(18, 47, 2.8)
            line("M6 50 L14 52", width = 1.8)
        }

    val POISSON =
        picto("poisson", "un poisson", "pwasN", listOf("poisson")) {
            shape("M70 50 L92 30 L88 50 L92 70 Z", Ink.ORANGE)
            shape("M32 32 Q46 10 60 32 Z", Ink.ORANGE)
            oval(10, 28, 66, 44, Ink.ORANGE)
            shape("M44 29 Q38 50 44 71 L52 71 Q46 50 52 29 Z", Ink.WHITE, flat = true)
            shape("M40 54 Q50 64 56 56 Z", Ink.YELLOW)
            eye(25, 45, 3.4)
            line("M11 54 Q15 56 18 53", width = 2)
            circle(8, 22, 3.2, Ink.SKY, line = 2)
            circle(14, 12, 2.2, Ink.SKY, line = 2)
        }

    val RAIE =
        picto("raie", "une raie", "RE", listOf("raie")) {
            tube("M50 70 Q54 86 66 96", Ink.CHARCOAL, 2.5)
            shape("M50 14 Q66 30 95 46 Q66 62 50 72 Q34 62 5 46 Q34 30 50 14 Z", Ink.NAVY)
            shape("M50 22 Q60 34 80 46 Q60 50 50 60 Q40 50 20 46 Q40 34 50 22 Z", Ink.BLUE, flat = true)
            listOf(30 to 46, 70 to 46, 50 to 50).forEach { (x, y) -> circle(x, y, 2.2, Ink.SKY, flat = true) }
            circle(43, 32, 4, Ink.WHITE, flat = true)
            circle(57, 32, 4, Ink.WHITE, flat = true)
            eye(43, 32, 2.4)
            eye(57, 32, 2.4)
        }

    val CERF =
        picto("cerf", "un cerf", "sER", listOf("cerf")) {
            tube("M41 26 Q28 18 22 4", Ink.WOOD, 4)
            tube("M31 17 L13 15", Ink.WOOD, 4)
            tube("M26 11 L14 4", Ink.WOOD, 4)
            tube("M59 26 Q72 18 78 4", Ink.WOOD, 4)
            tube("M69 17 L87 15", Ink.WOOD, 4)
            tube("M74 11 L86 4", Ink.WOOD, 4)
            shape("M35 36 L12 30 L31 44 Z", Ink.BROWN)
            shape("M65 36 L88 30 L69 44 Z", Ink.BROWN)
            shape("M36 26 Q50 20 64 26 L58 74 Q50 82 42 74 Z", Ink.BROWN)
            shape("M46 30 Q50 40 54 30 Z", Ink.SAND, flat = true)
            oval(41, 64, 18, 15, Ink.SAND)
            oval(45, 65, 10, 6, Ink.OUTLINE, flat = true)
            eye(43, 44)
            eye(57, 44)
        }

    val ELEPHANT =
        picto("elephant", "un éléphant", "elefA", listOf("éléphant", "éléphants")) {
            oval(4, 20, 38, 48, Ink.GREY)
            oval(58, 20, 38, 48, Ink.GREY)
            oval(11, 28, 24, 32, Ink.PINK, flat = true)
            oval(65, 28, 24, 32, Ink.PINK, flat = true)
            shape("M32 20 Q50 8 68 20 Q72 46 60 56 Q56 62 56 72 Q56 86 64 90 L56 93 Q46 90 46 72 Q44 62 40 56 Q28 46 32 20 Z", Ink.GREY)
            shape("M41 54 Q36 68 26 68 Q36 60 37 51 Z", Ink.CREAM)
            shape("M59 54 Q64 68 74 68 Q64 60 63 51 Z", Ink.CREAM)
            line("M48 78 L54 78", width = 1.6)
            line("M48 84 L54 84", width = 1.6)
            eye(40, 36)
            eye(60, 36)
        }

    val LOUP =
        picto("loup", "un loup", "lu", listOf("loup", "loups")) {
            shape("M28 32 L26 4 L47 22 Z", Ink.GREY)
            shape("M72 32 L74 4 L53 22 Z", Ink.GREY)
            shape("M31 26 L30 12 L40 22 Z", Ink.PINK, flat = true)
            shape("M69 26 L70 12 L60 22 Z", Ink.PINK, flat = true)
            shape("M24 28 Q50 14 76 28 L84 52 L64 60 L57 84 L43 84 L36 60 L16 52 Z", Ink.GREY)
            shape("M37 58 L44 84 L56 84 L63 58 Q50 66 37 58 Z", Ink.CREAM, flat = true)
            shape("M44 76 L56 76 L50 84 Z", Ink.OUTLINE)
            circle(39, 42, 5, Ink.YELLOW)
            circle(61, 42, 5, Ink.YELLOW)
            eye(39, 42, 2.4)
            eye(61, 42, 2.4)
            line("M33 35 L44 38", width = 2.2)
            line("M67 35 L56 38", width = 2.2)
        }

    val OURS =
        picto("ours", "un ours", "uRs", listOf("ours")) {
            circle(26, 26, 11, Ink.BROWN)
            circle(74, 26, 11, Ink.BROWN)
            circle(26, 26, 5, Ink.SAND, flat = true)
            circle(74, 26, 5, Ink.SAND, flat = true)
            circle(50, 52, 31, Ink.BROWN)
            oval(35, 54, 30, 24, Ink.SAND)
            oval(43, 56, 14, 9, Ink.OUTLINE, flat = true)
            line("M50 65 L50 70", width = 2)
            line("M50 70 Q44 74 42 70", width = 2)
            line("M50 70 Q56 74 58 70", width = 2)
            eye(39, 43)
            eye(61, 43)
        }

    val LION =
        picto("lion", "un lion", "ljN", listOf("lion", "lions")) {
            star(50, 50, 45, 33, 16, Ink.BROWN)
            circle(32, 31, 7, Ink.GOLD)
            circle(68, 31, 7, Ink.GOLD)
            circle(50, 52, 26, Ink.GOLD)
            oval(37, 54, 26, 20, Ink.CREAM)
            shape("M44 56 L56 56 L50 63 Z", Ink.BROWN)
            line("M50 63 Q45 69 41 66", width = 2)
            line("M50 63 Q55 69 59 66", width = 2)
            eye(41, 45)
            eye(59, 45)
        }

    val SINGE =
        picto("singe", "un singe", "sIZ", listOf("singe")) {
            circle(19, 48, 12, Ink.BROWN)
            circle(81, 48, 12, Ink.BROWN)
            circle(19, 48, 7, Ink.SAND, flat = true)
            circle(81, 48, 7, Ink.SAND, flat = true)
            circle(50, 48, 31, Ink.BROWN)
            shape("M50 30 Q62 22 69 34 Q76 48 67 63 Q58 78 50 78 Q42 78 33 63 Q24 48 31 34 Q38 22 50 30 Z", Ink.SAND)
            line("M45 17 Q50 9 55 17", Ink.BROWN, 3)
            eye(42, 45)
            eye(58, 45)
            circle(47, 57, 1.6, Ink.OUTLINE, flat = true)
            circle(53, 57, 1.6, Ink.OUTLINE, flat = true)
            line("M40 66 Q50 72 60 66", width = 2.2)
        }

    val LIEVRE =
        picto("lievre", "un lièvre", "ljEvR", listOf("lièvre", "lièvres")) {
            ground(16, 70)
            shape("M56 34 Q50 4 58 2 Q65 6 63 34 Z", Ink.WOOD)
            shape("M64 34 Q68 4 76 6 Q80 12 70 37 Z", Ink.WOOD)
            shape("M58 28 Q56 10 59 8 Q61 12 61 28 Z", Ink.PINK, flat = true)
            circle(19, 62, 7, Ink.CREAM)
            oval(18, 46, 52, 40, Ink.WOOD)
            oval(26, 80, 26, 8, Ink.WOOD)
            oval(58, 80, 12, 7, Ink.WOOD)
            oval(52, 28, 36, 28, Ink.WOOD)
            eye(74, 38, 2.8)
            circle(86, 44, 2.4, Ink.PINK)
            line("M84 47 L95 45", width = 1.2)
            line("M84 49 L95 52", width = 1.2)
        }

    val CROCODILE =
        picto("crocodile", "un crocodile", "kRokodil", listOf("crocodile")) {
            ground(4, 92, 86)
            shape("M70 54 Q90 54 99 66 Q86 68 70 72 Z", Ink.GREEN)
            box(30, 66, 9, 18, Ink.GREEN, 3)
            box(58, 66, 9, 18, Ink.GREEN, 3)
            shape("M20 54 Q40 44 72 52 L72 72 Q44 76 22 70 Z", Ink.GREEN)
            listOf(36, 46, 56, 66).forEach { x -> shape("M$x 49 L${x + 4} 43 L${x + 8} 50 Z", Ink.GREEN) }
            shape("M24 68 Q46 72 70 68 L70 71 Q46 75 24 71 Z", Ink.LEAF, flat = true)
            shape("M4 62 L30 60 L28 68 Q10 70 4 62 Z", Ink.LEAF)
            listOf(8, 14, 20).forEach { x -> shape("M$x 58 L${x + 2} 62 L${x + 4} 58 Z", Ink.WHITE, flat = true) }
            shape("M2 56 Q4 46 26 46 L30 58 L4 58 Z", Ink.GREEN)
            circle(22, 44, 5, Ink.GREEN)
            eye(22, 43, 2.2)
            circle(6, 50, 1.2, Ink.OUTLINE, flat = true)
        }

    private val CAMEL =
        sketch {
            ground(12, 72)
            box(28, 56, 6, 30, Ink.SAND, 2)
            box(37, 56, 6, 30, Ink.SAND, 2)
            box(60, 56, 6, 30, Ink.SAND, 2)
            box(69, 56, 6, 30, Ink.SAND, 2)
            line("M78 46 Q86 54 81 63", Ink.BROWN, 2)
            shape("M24 50 Q30 26 50 24 Q68 24 78 46 Q78 60 66 62 L30 62 Q22 60 24 50 Z", Ink.SAND)
            shape("M40 31 Q50 25 61 31 L59 42 L42 42 Z", Ink.RED)
            line("M42 36 L59 36", Ink.YELLOW, 1.6)
            shape("M33 50 Q20 44 16 30 L14 20 Q8 15 3 21 Q3 28 10 28 L12 34 Q16 50 28 58 Z", Ink.SAND)
            eye(11, 21, 1.8)
        }

    val CHAMEAU = picto("chameau", "un chameau", "Samo", listOf("chameau")) { use(CAMEL) }

    val CARAVANE =
        picto("caravane", "une caravane", "kaRavan", listOf("caravane")) {
            shape("M0 70 Q30 52 60 66 Q80 56 100 66 L100 92 L0 92 Z", Ink.SAND, flat = true)
            use(CAMEL, 46, 22, 0.56)
            use(CAMEL, 2, 34, 0.56)
            tube("M8 54 Q30 46 52 44", Ink.WOOD, 1.2)
        }

    val COU =
        picto("cou", "un cou (de girafe)", "ku", listOf("cou")) {
            shape("M42 94 L40 40 Q38 30 46 28 L58 30 Q62 40 60 94 Z", Ink.YELLOW)
            listOf(44 to 46, 52 to 58, 44 to 70, 53 to 80, 47 to 88).forEach { (x, y) -> oval(x, y, 8, 7, Ink.BROWN, flat = true) }
            line("M60 34 Q63 60 61 92", Ink.BROWN, 3)
            line("M45 13 L43 4", Ink.BROWN, 3)
            line("M53 13 L55 4", Ink.BROWN, 3)
            circle(43, 4, 2.6, Ink.BROWN)
            circle(55, 4, 2.6, Ink.BROWN)
            shape("M58 17 L72 12 L61 24 Z", Ink.YELLOW)
            shape("M42 34 Q28 32 24 23 Q26 12 40 12 Q55 12 61 20 Q63 30 56 34 Z", Ink.YELLOW)
            oval(23, 20, 12, 10, Ink.SAND)
            eye(46, 21, 2.4)
            circle(27, 24, 1.2, Ink.OUTLINE, flat = true)
        }

    val ALL = listOf(THON, POISSON, RAIE, CERF, ELEPHANT, LOUP, OURS, LION, SINGE, LIEVRE, CROCODILE, CHAMEAU, CARAVANE, COU)
}
