package dev.kevin.kevrebus.art

/** Animaux de la cour et du village. */
object Farm {
    val CHAT =
        picto("chat", "un chat", "Sa", listOf("chat", "chats", "Chat")) {
            ground(22, 56)
            tube("M66 82 Q90 80 86 56", Ink.OCHRE, 7)
            oval(28, 50, 44, 38, Ink.OCHRE)
            oval(40, 60, 20, 24, Ink.CREAM, flat = true)
            shape("M33 30 L35 9 L49 22 Z", Ink.OCHRE)
            shape("M67 30 L65 9 L51 22 Z", Ink.OCHRE)
            circle(50, 38, 20, Ink.OCHRE)
            shape("M38 25 L38 16 L44 21 Z", Ink.PINK, flat = true)
            shape("M62 25 L62 16 L56 21 Z", Ink.PINK, flat = true)
            line("M46 19 L46 25", Ink.BROWN, 2.2)
            line("M50 18 L50 24", Ink.BROWN, 2.2)
            line("M54 19 L54 25", Ink.BROWN, 2.2)
            eye(43, 36)
            eye(57, 36)
            shape("M47 43 L53 43 L50 46.5 Z", Ink.PINK)
            line("M50 46.5 Q47 50 44 48", width = 2)
            line("M50 46.5 Q53 50 56 48", width = 2)
            line("M40 44 L27 41", width = 1.6)
            line("M40 47 L27 49", width = 1.6)
            line("M60 44 L73 41", width = 1.6)
            line("M60 47 L73 49", width = 1.6)
            oval(36, 81, 12, 7, Ink.OCHRE)
            oval(52, 81, 12, 7, Ink.OCHRE)
        }

    val RAT =
        picto("rat", "un rat", "Ra", listOf("rat")) {
            ground(14, 72)
            tube("M76 72 Q96 70 92 52 Q90 40 80 44", Ink.PINK, 3.5)
            oval(28, 48, 52, 32, Ink.GREY)
            shape("M36 52 Q20 52 8 66 Q20 74 40 72 Z", Ink.GREY)
            circle(34, 50, 8, Ink.GREY)
            circle(34, 50, 4.5, Ink.PINK, flat = true)
            eye(23, 60, 2.6)
            circle(8.5, 66, 2.6, Ink.PINK)
            line("M12 66 L2 62", width = 1.2)
            line("M12 68 L2 71", width = 1.2)
            oval(38, 76, 10, 6, Ink.PINK)
            oval(62, 76, 10, 6, Ink.PINK)
        }

    val SOURIS =
        picto("souris", "une souris", "suRi", listOf("souris")) {
            ground(24, 52)
            tube("M34 76 Q10 80 14 58", Ink.PINK, 3)
            oval(30, 52, 40, 32, Ink.STONE)
            circle(54, 30, 11, Ink.STONE)
            circle(54, 30, 6.5, Ink.PINK, flat = true)
            circle(76, 32, 10, Ink.STONE)
            circle(76, 32, 6, Ink.PINK, flat = true)
            circle(64, 48, 16, Ink.STONE)
            eye(68, 47, 2.8)
            circle(80, 54, 3, Ink.PINK)
            line("M78 57 L92 54", width = 1.2)
            line("M78 59 L92 62", width = 1.2)
            oval(38, 80, 10, 6, Ink.PINK)
            oval(54, 80, 10, 6, Ink.PINK)
        }

    val VEAU =
        picto("veau", "un veau", "vo", listOf("veau")) {
            shape("M30 36 Q10 30 8 40 Q18 48 32 44 Z", Ink.CREAM)
            shape("M70 36 Q90 30 92 40 Q82 48 68 44 Z", Ink.CREAM)
            shape("M30 22 Q50 12 70 22 Q74 50 66 64 L34 64 Q26 50 30 22 Z", Ink.CREAM)
            shape("M53 17 Q66 16 69 26 Q62 35 54 29 Z", Ink.BROWN, flat = true)
            shape("M31 40 Q38 44 36 54 Q30 52 30 44 Z", Ink.BROWN, flat = true)
            circle(37, 20, 3, Ink.SAND)
            circle(63, 20, 3, Ink.SAND)
            eye(41, 38)
            eye(59, 38)
            oval(32, 56, 36, 26, Ink.PINK)
            oval(40, 64, 6, 8, Ink.OUTLINE, flat = true)
            oval(54, 64, 6, 8, Ink.OUTLINE, flat = true)
            line("M46 16 Q50 8 54 16", Ink.BROWN, 3)
        }

    val BOUC =
        picto("bouc", "un bouc", "buk", listOf("bouc")) {
            tube("M40 26 Q30 4 12 14 Q6 24 14 30", Ink.SAND, 7)
            tube("M60 26 Q70 4 88 14 Q94 24 86 30", Ink.SAND, 7)
            shape("M33 36 L10 42 L31 47 Z", Ink.GREY)
            shape("M67 36 L90 42 L69 47 Z", Ink.GREY)
            shape("M34 24 Q50 18 66 24 L62 66 Q50 76 38 66 Z", Ink.GREY)
            shape("M42 70 Q50 99 58 70 Z", Ink.CHARCOAL)
            eye(42, 40)
            eye(58, 40)
            oval(43, 56, 14, 9, Ink.PINK)
        }

    val CHEVRE =
        picto("chevre", "une chèvre", "SEvR", listOf("chèvre")) {
            ground(10, 80)
            box(85, 46, 5, 42, Ink.WOOD, 2)
            box(26, 64, 6, 22, Ink.CREAM, 2)
            box(36, 64, 6, 22, Ink.CREAM, 2)
            box(54, 64, 6, 22, Ink.CREAM, 2)
            box(64, 64, 6, 22, Ink.CREAM, 2)
            shape("M24 50 L12 42 L22 58 Z", Ink.CREAM)
            oval(20, 42, 54, 30, Ink.CREAM)
            line("M70 58 Q64 48 58 50", Ink.SAND, 3.5)
            shape("M58 46 Q72 46 80 60 L72 66 Q66 58 58 58 Z", Ink.CREAM)
            shape("M68 58 L60 58 L66 66 Z", Ink.CREAM)
            oval(68, 58, 16, 26, Ink.CREAM)
            eye(77, 67, 2.2)
            oval(72, 78, 8, 5, Ink.PINK, flat = true)
            line("M87 50 Q76 52 66 50", Ink.WOOD, 2.2)
            line("M72 88 L70 78", Ink.GREEN, 2.4)
            line("M76 88 L78 76", Ink.GREEN, 2.4)
            line("M80 88 L84 80", Ink.GREEN, 2.4)
        }

    val BOEUF =
        picto("boeuf", "un bœuf", "b9f", listOf("bœuf", "bœufs")) {
            tube("M36 26 Q18 22 16 6", Ink.CREAM, 7)
            tube("M64 26 Q82 22 84 6", Ink.CREAM, 7)
            shape("M31 34 L8 40 L31 45 Z", Ink.STONE)
            shape("M69 34 L92 40 L69 45 Z", Ink.STONE)
            shape("M32 22 Q50 14 68 22 L64 70 Q50 80 36 70 Z", Ink.STONE)
            shape("M44 20 Q50 30 56 20 Z", Ink.GREY, flat = true)
            eye(41, 40)
            eye(59, 40)
            oval(34, 60, 32, 22, Ink.PINK)
            oval(41, 67, 6, 8, Ink.OUTLINE, flat = true)
            oval(53, 67, 6, 8, Ink.OUTLINE, flat = true)
        }

    val CHEVAL =
        picto("cheval", "un cheval", "S@val", listOf("cheval", "monture")) {
            shape("M52 28 L60 8 L66 30 Z", Ink.BROWN)
            shape("M72 92 L64 52 Q58 28 40 22 Q22 22 14 40 Q10 50 18 56 Q30 60 42 54 L48 92 Z", Ink.BROWN)
            shape("M58 24 Q76 30 76 52 Q82 72 78 92 L71 92 Q70 72 65 52 Q61 36 54 28 Z", Ink.CHARCOAL)
            shape("M30 24 Q22 34 19 45 L24 46 Q28 34 35 26 Z", Ink.WHITE, flat = true)
            eye(38, 34)
            circle(18, 48, 2, Ink.OUTLINE, flat = true)
            line("M14 54 Q20 56 26 54", width = 2)
        }

    val CHIEN =
        picto("chien", "un chien", "SjI", listOf("chien", "chiens", "Chien")) {
            ground(22, 56)
            tube("M68 80 Q86 76 82 62", Ink.WOOD, 6)
            oval(30, 52, 40, 36, Ink.WOOD)
            oval(42, 60, 16, 22, Ink.CREAM, flat = true)
            circle(50, 38, 20, Ink.WOOD)
            shape("M33 25 Q20 30 24 55 Q33 53 37 36 Z", Ink.BROWN)
            shape("M67 25 Q80 30 76 55 Q67 53 63 36 Z", Ink.BROWN)
            oval(39, 40, 22, 16, Ink.CREAM)
            shape("M47 52 L53 52 Q55 61 50 61 Q45 61 47 52 Z", Ink.PINK)
            oval(45, 39, 10, 7, Ink.OUTLINE, flat = true)
            line("M50 46 L50 52", width = 2)
            eye(42, 31)
            eye(58, 31)
            oval(36, 81, 12, 7, Ink.WOOD)
            oval(52, 81, 12, 7, Ink.WOOD)
        }

    val OISEAU =
        picto("oiseau", "un oiseau", "wazo", listOf("oiseau")) {
            ground(30, 40)
            line("M44 74 L42 87", Ink.ORANGE, 2.6)
            line("M54 74 L56 87", Ink.ORANGE, 2.6)
            shape("M28 56 L8 46 L12 64 Z", Ink.ORANGE)
            circle(48, 56, 22, Ink.YELLOW)
            oval(40, 60, 26, 16, Ink.CREAM, flat = true)
            shape("M30 54 Q44 42 58 56 Q46 68 30 54 Z", Ink.ORANGE)
            circle(64, 37, 13, Ink.YELLOW)
            shape("M75 34 L89 38 L75 43 Z", Ink.ORANGE)
            eye(67, 34, 2.8)
        }

    val PIE =
        picto("pie", "une pie", "pi", listOf("pie")) {
            ground(30, 44)
            shape("M38 60 L4 74 L8 82 L42 68 Z", Ink.NAVY)
            line("M50 74 L48 87", Ink.CHARCOAL, 2.4)
            line("M58 74 L60 87", Ink.CHARCOAL, 2.4)
            oval(30, 46, 42, 30, Ink.CHARCOAL)
            shape("M40 64 Q56 78 70 62 Q62 56 50 58 Z", Ink.WHITE, flat = true)
            shape("M36 52 Q52 46 62 57 Q48 64 36 52 Z", Ink.WHITE)
            circle(68, 40, 12, Ink.CHARCOAL)
            shape("M79 38 L91 41 L79 45 Z", Ink.CHARCOAL)
            circle(71, 38, 4, Ink.WHITE, flat = true)
            eye(71, 38, 2.4)
        }

    val HIRONDELLE =
        picto("hirondelle", "une hirondelle", "iROndEl", listOf("hirondelle")) {
            shape("M50 46 Q30 24 4 28 Q26 40 44 58 Z", Ink.NAVY)
            shape("M50 46 Q70 24 96 28 Q74 40 56 58 Z", Ink.NAVY)
            shape("M44 62 L34 94 L50 74 L66 94 L56 62 Z", Ink.NAVY)
            oval(39, 36, 22, 34, Ink.NAVY)
            oval(44, 46, 12, 20, Ink.CREAM, flat = true)
            circle(50, 43, 4, Ink.RED, flat = true)
            circle(50, 31, 9, Ink.NAVY)
            shape("M47 23 L50 16 L53 23 Z", Ink.CHARCOAL)
            circle(46, 29, 2.6, Ink.WHITE, flat = true)
            circle(54, 29, 2.6, Ink.WHITE, flat = true)
            eye(46, 29, 1.8)
            eye(54, 29, 1.8)
        }

    val PAON =
        picto("paon", "un paon", "pA", listOf("paon")) {
            circle(50, 46, 42, Ink.GREEN)
            listOf(50 to 11, 27 to 18, 73 to 18, 14 to 37, 86 to 37, 16 to 60, 84 to 60, 32 to 34, 68 to 34).forEach { (x, y) ->
                circle(x, y, 6, Ink.BLUE)
                circle(x, y, 3, Ink.NAVY, flat = true)
            }
            line("M46 88 L44 96", Ink.OCHRE, 2.4)
            line("M54 88 L56 96", Ink.OCHRE, 2.4)
            shape("M42 90 Q36 62 46 44 Q50 38 54 44 Q64 62 58 90 Z", Ink.BLUE)
            line("M47 28 L44 18", width = 1.6)
            line("M50 27 L50 16", width = 1.6)
            line("M53 28 L56 18", width = 1.6)
            circle(44, 18, 2.2, Ink.BLUE)
            circle(50, 16, 2.2, Ink.BLUE)
            circle(56, 18, 2.2, Ink.BLUE)
            circle(50, 35, 8, Ink.BLUE)
            shape("M48 39 L50 45 L52 39 Z", Ink.OCHRE)
            eye(47, 33, 1.8)
            eye(53, 33, 1.8)
        }

    val ALL = listOf(CHAT, RAT, SOURIS, VEAU, BOUC, CHEVRE, BOEUF, CHEVAL, CHIEN, OISEAU, PIE, HIRONDELLE, PAON)
}
