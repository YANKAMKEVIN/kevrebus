package dev.kevin.kevrebus.art

/** Les gens, leurs visages et ce qu'ils font. */
object People {
    private fun SketchBuilder.face(
        cx: Int,
        cy: Int,
        r: Int,
    ) {
        circle(cx, cy, r, Ink.SKIN)
        val top = cy - r - 4
        val left = "${cx - r} ${cy - 2}"
        shape("M$left Q${cx - r} $top $cx $top Q${cx + r} $top ${cx + r} ${cy - 2} Q$cx ${cy - r + 6} $left Z", Ink.CHARCOAL)
    }

    val GRIMACE =
        picto("grimace", "une grimace", "gRimas", listOf("grimace")) {
            face(50, 52, 38)
            line("M28 40 L40 44 L28 48", width = 3.4)
            line("M72 40 L60 44 L72 48", width = 3.4)
            shape("M30 62 Q50 58 70 62 Q66 74 50 74 Q34 74 30 62 Z", Ink.SKIN_DARK)
            shape("M50 66 L64 66 Q68 86 58 88 Q50 88 50 76 Z", Ink.PINK)
        }

    val RIRE =
        picto("rire", "le rire", "RiR", listOf("rire")) {
            face(50, 52, 38)
            line("M28 44 Q35 34 42 44", width = 3.4)
            line("M58 44 Q65 34 72 44", width = 3.4)
            shape("M26 56 Q50 52 74 56 Q72 84 50 84 Q28 84 26 56 Z", Ink.SKIN_DARK)
            shape("M28 57 Q50 54 72 57 L71 63 Q50 60 29 63 Z", Ink.WHITE, flat = true)
            shape("M38 76 Q50 68 62 76 Q56 83 50 83 Q44 83 38 76 Z", Ink.PINK, flat = true)
            shape("M18 46 Q22 54 18 58 Q14 54 18 46 Z", Ink.SKY)
            shape("M82 46 Q86 54 82 58 Q78 54 82 46 Z", Ink.SKY)
        }

    val DORT =
        picto("dort", "quelqu'un qui dort", "dOR", listOf("dort")) {
            oval(6, 56, 70, 36, Ink.WHITE)
            face(42, 56, 26)
            line("M28 56 Q33 60 38 56", width = 2.6)
            line("M46 56 Q51 60 56 56", width = 2.6)
            oval(38, 66, 8, 6, Ink.SKIN_DARK, flat = true)
            line("M64 12 L78 12 L64 26 L78 26", Ink.NAVY, 3.4)
            line("M82 32 L92 32 L82 42 L92 42", Ink.NAVY, 2.6)
            line("M72 40 L78 40 L72 46 L78 46", Ink.NAVY, 2)
        }

    val SILENCE =
        picto("silence", "le silence (chut !)", "silAs", listOf("silence")) {
            face(50, 48, 36)
            eye(37, 42)
            eye(63, 42)
            line("M38 64 L62 64", width = 3)
            tube("M50 94 L50 54", Ink.SKIN, 9)
            box(36, 76, 28, 20, Ink.SKIN, 9)
            line("M80 58 Q86 64 80 70", width = 2)
            line("M86 54 Q94 64 86 74", width = 2)
        }

    val PAROLE =
        picto("parole", "la parole (une bulle)", "paROl", listOf("paroles", "parole")) {
            shape("M10 20 Q10 8 22 8 L78 8 Q90 8 90 20 L90 56 Q90 68 78 68 L42 68 L22 88 L27 68 L22 68 Q10 68 10 56 Z", Ink.WHITE)
            line("M24 26 Q34 20 44 26 Q54 32 64 26 Q70 22 76 26", Ink.BLUE, 3)
            line("M24 40 Q34 34 44 40 Q54 46 64 40", Ink.BLUE, 3)
            line("M24 54 Q30 50 36 54 Q42 58 48 54", Ink.BLUE, 3)
        }

    val MUSIQUE =
        picto("musique", "la musique", "myzik", listOf("musique")) {
            oval(14, 66, 26, 18, Ink.NAVY)
            oval(56, 58, 26, 18, Ink.NAVY)
            box(35, 20, 6, 56, Ink.NAVY)
            box(77, 12, 6, 56, Ink.NAVY)
            shape("M35 20 L83 12 L83 26 L35 34 Z", Ink.NAVY)
            oval(4, 22, 14, 10, Ink.PURPLE)
            box(15, 4, 4, 24, Ink.PURPLE)
        }

    val DANSE =
        picto("danse", "la danse", "dAs", listOf("danse")) {
            line("M14 40 Q9 50 14 60", Ink.GREY, 2.4)
            line("M86 40 Q91 50 86 60", Ink.GREY, 2.4)
            tube("M40 34 L26 10", Ink.SKIN, 6)
            tube("M60 34 L76 14", Ink.SKIN, 6)
            tube("M44 80 L38 94", Ink.SKIN, 6)
            tube("M56 80 L66 90", Ink.SKIN, 6)
            shape("M37 52 L63 52 L76 84 L24 84 Z", Ink.ORANGE)
            line("M30 72 L36 66 L42 72 L48 66 L54 72 L60 66 L66 72 L70 68", Ink.YELLOW, 2.4)
            shape("M40 30 Q50 26 60 30 L62 54 L38 54 Z", Ink.RED)
            circle(50, 19, 10, Ink.SKIN)
            shape("M39 16 Q40 2 50 2 Q61 2 61 16 Q50 11 39 16 Z", Ink.YELLOW)
        }

    val ENFANT =
        picto("enfant", "un enfant", "AfA", listOf("enfant", "enfants", "jeune")) {
            ground(30, 40)
            tube("M44 70 L42 88", Ink.SKIN, 7)
            tube("M56 70 L58 88", Ink.SKIN, 7)
            box(36, 58, 28, 16, Ink.BLUE, 4)
            tube("M38 42 L26 60", Ink.SKIN, 7)
            tube("M62 42 L74 58", Ink.SKIN, 7)
            shape("M34 38 Q50 34 66 38 L64 62 L36 62 Z", Ink.ORANGE)
            face(50, 24, 16)
            eye(44, 25, 2.2)
            eye(56, 25, 2.2)
            line("M44 31 Q50 36 56 31", width = 2)
        }

    val HOMME =
        picto("homme", "un homme", "Om", listOf("homme")) {
            ground(28, 44)
            tube("M42 66 L40 90", Ink.NAVY, 8)
            tube("M58 66 L60 90", Ink.NAVY, 8)
            tube("M34 34 L24 60", Ink.GREEN, 8)
            tube("M66 34 L76 60", Ink.GREEN, 8)
            circle(23, 63, 4.6, Ink.SKIN)
            circle(77, 63, 4.6, Ink.SKIN)
            shape("M32 30 Q50 25 68 30 L66 70 L34 70 Z", Ink.GREEN)
            face(50, 16, 13)
            eye(45, 17, 2)
            eye(55, 17, 2)
            line("M46 23 Q50 25 54 23", width = 1.8)
        }

    val VIEILLARD =
        picto("vieillard", "un vieillard", "vjEjaR", listOf("vieillard")) {
            line("M80 40 L84 92", Ink.WOOD, 3.4)
            line("M80 40 Q78 34 72 36", Ink.WOOD, 3.4)
            shape("M30 32 Q50 26 70 32 L82 92 L18 92 Z", Ink.BLUE)
            line("M42 32 Q50 42 58 32", Ink.CREAM, 2.4)
            tube("M66 42 L78 44", Ink.BLUE, 8)
            circle(80, 44, 4.4, Ink.SKIN)
            circle(50, 20, 13, Ink.SKIN)
            shape("M39 22 Q40 44 50 46 Q60 44 61 22 Q56 30 50 30 Q44 30 39 22 Z", Ink.WHITE)
            shape("M37 16 Q37 4 50 4 Q63 4 63 16 Z", Ink.WHITE)
            circle(45, 19, 3.6, Ink.OUTLINE, line = 1.4)
            circle(55, 19, 3.6, Ink.OUTLINE, line = 1.4)
            circle(45, 19, 1.2, Ink.OUTLINE, flat = true)
            circle(55, 19, 1.2, Ink.OUTLINE, flat = true)
        }

    val FEE =
        picto("fee", "une fée", "fe", listOf("fée")) {
            oval(12, 30, 32, 26, Ink.SKY)
            oval(56, 30, 32, 26, Ink.SKY)
            line("M44 86 L44 94", Ink.SKIN, 3)
            line("M56 86 L56 94", Ink.SKIN, 3)
            shape("M50 36 L72 86 L28 86 Z", Ink.PURPLE)
            tube("M56 44 L74 30", Ink.SKIN, 4)
            line("M75 29 L84 15", Ink.WOOD, 2.4)
            star(85, 12, 9, 3.6, 5, Ink.YELLOW)
            listOf(40 to 18, 50 to 13, 60 to 18).forEach { (x, y) -> circle(x, y, 6, Ink.CHARCOAL) }
            circle(50, 26, 10, Ink.SKIN)
            eye(46, 26, 1.8)
            eye(54, 26, 1.8)
        }

    val FOU =
        picto("fou", "un fou (le bouffon du roi)", "fu", listOf("fous", "fou")) {
            shape("M24 52 Q20 30 6 22 Q30 20 42 42 Z", Ink.RED)
            shape("M76 52 Q80 30 94 22 Q70 20 58 42 Z", Ink.RED)
            shape("M36 48 Q40 22 50 6 Q60 22 64 48 Z", Ink.YELLOW)
            circle(6, 22, 5, Ink.GOLD)
            circle(94, 22, 5, Ink.GOLD)
            circle(50, 6, 5, Ink.GOLD)
            circle(50, 68, 24, Ink.SKIN)
            box(24, 46, 52, 9, Ink.YELLOW, 4)
            eye(41, 64)
            eye(59, 64)
            line("M38 76 Q50 86 62 76", width = 2.6)
        }

    val CHASSEUR =
        picto("chasseur", "un chasseur", "Sas9R", listOf("chasseur")) {
            ground(18, 56)
            line("M74 10 Q96 50 74 90", Ink.WOOD, 4)
            line("M74 10 L74 90", Ink.GREY, 1.2)
            line("M34 50 L92 50", Ink.BROWN, 2)
            shape("M92 50 L84 45 L84 55 Z", Ink.GREY)
            tube("M38 66 L34 90", Ink.BROWN, 8)
            tube("M50 66 L54 90", Ink.BROWN, 8)
            tube("M48 36 L74 50", Ink.SAND, 7)
            shape("M30 32 Q44 26 56 32 L54 68 L32 68 Z", Ink.SAND)
            circle(43, 20, 12, Ink.SKIN)
            box(28, 10, 30, 5, Ink.BROWN, 2)
            box(34, 2, 18, 10, Ink.OCHRE, 3)
            eye(47, 21, 2)
        }

    val UNION =
        picto("union", "l'union (deux mains serrées)", "ynjN", listOf("union")) {
            shape("M0 46 L30 40 L34 68 L0 72 Z", Ink.BLUE)
            shape("M100 40 L70 36 L66 62 L100 68 Z", Ink.ORANGE)
            shape("M28 42 Q50 34 66 44 Q72 52 62 56 L44 58 Q36 66 28 66 Z", Ink.SKIN)
            shape("M72 38 Q52 36 40 48 Q34 56 42 60 Q54 64 70 62 Z", Ink.SKIN_DARK)
            line("M46 50 Q54 52 60 50", Ink.SKIN, 1.6)
            line("M46 56 Q54 58 62 56", Ink.SKIN, 1.6)
        }

    val ALL = listOf(GRIMACE, RIRE, DORT, SILENCE, PAROLE, MUSIQUE, DANSE, ENFANT, HOMME, VIEILLARD, FEE, FOU, CHASSEUR, UNION)
}
