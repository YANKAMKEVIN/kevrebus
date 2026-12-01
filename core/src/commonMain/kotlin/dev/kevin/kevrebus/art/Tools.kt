package dev.kevin.kevrebus.art

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/** Outils, véhicules, bâtiments et trésors. */
object Tools {
    private fun ray(
        cx: Float,
        cy: Float,
        r: Float,
        turn: Float,
    ): String {
        val a = turn * 2 * PI - PI / 2
        return "${cx + r * cos(a).toFloat()} ${cy + r * sin(a).toFloat()}"
    }

    val ROUE =
        picto("roue", "une roue", "Ru", listOf("roue")) {
            circle(50, 50, 38, Ink.BROWN)
            circle(50, 50, 29, Ink.SAND)
            for (i in 0 until 8) tube("M50 50 L${ray(50f, 50f, 29f, i / 8f)}", Ink.WOOD, 4)
            circle(50, 50, 8, Ink.WOOD)
            circle(50, 50, 3, Ink.BROWN, flat = true)
        }

    val LUTH =
        picto("luth", "un luth", "lyt", listOf("luth")) {
            shape("M44 4 L56 4 L54 16 L46 16 Z", Ink.BROWN)
            listOf(7, 12).forEach { y ->
                circle(41, y, 2.4, Ink.OCHRE)
                circle(59, y, 2.4, Ink.OCHRE)
            }
            box(45, 14, 10, 40, Ink.BROWN, 2)
            oval(22, 42, 56, 52, Ink.WOOD)
            circle(50, 62, 7, Ink.BROWN)
            circle(50, 62, 4, Ink.OUTLINE, flat = true)
            box(41, 80, 18, 4, Ink.BROWN, 1)
            line("M48 10 L48 82", Ink.CREAM, 1)
            line("M52 10 L52 82", Ink.CREAM, 1)
        }

    val BUT =
        picto("but", "un but", "by", listOf("but")) {
            listOf(26, 38, 50, 62, 74).forEach { x -> line("M$x 24 L$x 82", Ink.GREY, 1.2) }
            listOf(36, 50, 64).forEach { y -> line("M16 $y L84 $y", Ink.GREY, 1.2) }
            line("M4 84 L96 84", Ink.GREEN, 3)
            tube("M14 84 L14 22 L86 22 L86 84", Ink.WHITE, 5)
            circle(66, 74, 9, Ink.WHITE)
            star(66, 74, 4.5, 2.2, 5, Ink.CHARCOAL, flat = true)
        }

    val CAR =
        picto("car", "un car", "kaR", listOf("car")) {
            ground(8, 84, 82)
            line("M20 24 L74 24", Ink.CHARCOAL, 2)
            box(22, 14, 16, 11, Ink.BLUE, 3)
            box(40, 12, 18, 13, Ink.GREEN, 3)
            box(60, 16, 12, 9, Ink.ORANGE, 3)
            box(6, 26, 88, 48, Ink.RED, 10)
            listOf(12, 29, 46, 63).forEach { x -> box(x, 32, 14, 16, Ink.SKY, 3) }
            box(80, 32, 10, 22, Ink.SKY, 3)
            box(6, 56, 88, 5, Ink.YELLOW, flat = true)
            circle(24, 75, 9, Ink.CHARCOAL)
            circle(76, 75, 9, Ink.CHARCOAL)
            circle(24, 75, 3.5, Ink.GREY, flat = true)
            circle(76, 75, 3.5, Ink.GREY, flat = true)
        }

    val VAN =
        picto("van", "un van", "vA", listOf("van")) {
            ground(10, 82, 82)
            shape("M66 44 L86 50 Q93 53 93 62 L93 74 L66 74 Z", Ink.BLUE)
            box(8, 30, 64, 44, Ink.BLUE, 8)
            box(14, 37, 20, 15, Ink.SKY, 3)
            box(38, 37, 20, 15, Ink.SKY, 3)
            shape("M62 37 L70 37 L80 52 L62 52 Z", Ink.SKY)
            line("M60 56 L60 72", width = 1.6)
            circle(24, 76, 9, Ink.CHARCOAL)
            circle(76, 76, 9, Ink.CHARCOAL)
            circle(24, 76, 3.5, Ink.GREY, flat = true)
            circle(76, 76, 3.5, Ink.GREY, flat = true)
        }

    val CORDE =
        picto("corde", "une corde", "kORd", listOf("corde")) {
            ground(14, 72)
            tube("M78 62 Q93 44 80 26 Q72 14 84 6", Ink.SAND, 6)
            oval(12, 44, 76, 42, Ink.SAND)
            oval(21, 51, 58, 28, Ink.SAND)
            oval(30, 57, 40, 16, Ink.SAND)
            oval(39, 62, 22, 6, Ink.WOOD, flat = true)
        }

    val FIL =
        picto("fil", "du fil", "fil", listOf("fil")) {
            box(36, 24, 28, 52, Ink.RED, 2)
            listOf(32, 40, 48, 56, 64).forEach { y -> line("M37 $y L63 $y", Ink.OUTLINE, 1) }
            box(28, 14, 44, 11, Ink.WOOD, 3)
            box(28, 75, 44, 11, Ink.WOOD, 3)
            line("M63 42 Q88 46 84 66 Q81 80 94 88", Ink.RED, 2.2)
            line("M80 10 L92 46", Ink.GREY, 2.6)
            oval(77, 6, 5, 9, Ink.GREY, line = 1.6)
        }

    val SCIE =
        picto("scie", "une scie", "si", listOf("scie")) {
            shape("M10 44 L80 32 L80 54 L10 64 Z", Ink.GREY)
            val teeth = (0..10).joinToString(" ") { i -> "L${10 + i * 7} ${64 - i * 1.0f + if (i % 2 == 0) 0f else 4f}" }
            line("M10 64 $teeth", width = 1.6)
            line("M18 50 L70 41", Ink.WHITE, 2)
            shape("M76 28 L96 24 L96 60 L76 56 Z", Ink.RED)
            oval(82, 33, 9, 14, Ink.CREAM)
        }

    val HORLOGE =
        picto("horloge", "une horloge à midi", "ORlOZ", listOf("temps", "midi")) {
            line("M30 82 L24 92", width = 4)
            line("M70 82 L76 92", width = 4)
            circle(27, 16, 9, Ink.GOLD)
            circle(73, 16, 9, Ink.GOLD)
            circle(50, 52, 38, Ink.RED)
            circle(50, 52, 30, Ink.CREAM)
            for (i in 0 until 12) {
                val w = if (i % 3 == 0) 3.2f else 1.6f
                line("M${ray(50f, 52f, 23f, i / 12f)} L${ray(50f, 52f, 28f, i / 12f)}", width = w)
            }
            line("M50 52 L50 26", width = 3)
            line("M50 52 L50 34", width = 5)
            circle(50, 52, 3.4, Ink.RED)
        }

    val ARGENT =
        picto("argent", "de l'argent", "aRZA", listOf("argent")) {
            box(8, 26, 56, 32, Ink.LEAF, 4)
            circle(36, 42, 8, Ink.GREEN, line = 2)
            line("M14 32 L22 32", Ink.GREEN, 2)
            line("M50 52 L58 52", Ink.GREEN, 2)
            for (i in 0..2) oval(14, 80 - i * 7, 32, 11, Ink.STONE)
            for (i in 0..4) oval(52, 80 - i * 7, 36, 12, Ink.STONE)
            line("M62 54 L78 54", Ink.WHITE, 2)
        }

    val OR =
        picto("or", "de l'or", "OR", listOf("or")) {
            fun bar(
                x: Int,
                y: Int,
            ) {
                shape("M$x $y L${x + 4} ${y - 7} L${x + 28} ${y - 7} L${x + 32} $y Z", Ink.YELLOW)
                shape("M$x $y L${x + 32} $y L${x + 36} ${y + 15} L${x - 4} ${y + 15} Z", Ink.GOLD)
            }
            ground(10, 80, 84)
            bar(14, 70)
            bar(54, 70)
            bar(34, 48)
            star(80, 22, 9, 3, 4, Ink.YELLOW)
            star(20, 32, 6, 2, 4, Ink.YELLOW)
        }

    val FER =
        picto("fer", "un fer à cheval", "fER", listOf("fer")) {
            tube("M28 88 L26 50 Q26 14 50 14 Q74 14 74 50 L72 88", Ink.GREY, 14)
            listOf(26 to 72, 27 to 56, 33 to 32, 67 to 32, 73 to 56, 74 to 72).forEach { (x, y) ->
                circle(x, y, 1.9, Ink.OUTLINE, flat = true)
            }
            line("M36 24 Q42 20 48 19", Ink.WHITE, 2)
        }

    val CHARRUE =
        picto("charrue", "une charrue", "SaRy", listOf("charrue")) {
            shape("M0 82 Q50 72 100 84 L100 96 L0 96 Z", Ink.BROWN, flat = true)
            tube("M60 42 L86 12", Ink.WOOD, 4)
            tube("M66 46 L94 20", Ink.WOOD, 4)
            tube("M10 54 L70 46", Ink.WOOD, 5)
            shape("M40 49 L56 47 L60 74 L30 80 Z", Ink.GREY)
            circle(12, 64, 10, Ink.WOOD)
            circle(12, 64, 3, Ink.BROWN, flat = true)
        }

    val CORDONNIER =
        picto("cordonnier", "un cordonnier (la chaussure et son marteau)", "kORdOnje", listOf("cordonniers", "cordonnier")) {
            shape("M10 70 Q12 48 30 46 L44 46 Q52 58 72 62 Q88 66 88 76 L88 82 L10 82 Z", Ink.BROWN)
            box(8, 80, 82, 7, Ink.CHARCOAL, 3)
            line("M34 52 L46 50", Ink.CREAM, 2)
            line("M36 58 L50 56", Ink.CREAM, 2)
            tube("M62 30 L88 4", Ink.WOOD, 5)
            shape("M46 22 L60 10 L74 26 L60 38 Z", Ink.GREY)
        }

    val FORGERON =
        picto("forgeron", "un forgeron (l'enclume et le marteau)", "fORZ@RN", listOf("forgeron")) {
            box(22, 74, 60, 14, Ink.BROWN, 2)
            shape("M12 38 L76 38 Q88 38 94 32 L94 46 L70 50 L64 64 L76 64 L76 74 L26 74 L26 64 L38 64 L32 50 L12 48 Z", Ink.CHARCOAL)
            box(34, 31, 28, 8, Ink.ORANGE, 3)
            tube("M72 26 L90 6", Ink.WOOD, 5)
            shape("M56 18 L68 6 L80 18 L68 30 Z", Ink.GREY)
            star(26, 22, 6, 2, 4, Ink.YELLOW)
            star(40, 16, 4, 1.5, 4, Ink.YELLOW)
            star(20, 34, 3.5, 1.4, 4, Ink.YELLOW)
        }

    val ECRIT =
        picto("ecrit", "un écrit", "ekRi", listOf("écrits", "écrit")) {
            shape("M18 10 L68 10 L78 20 L78 92 L18 92 Z", Ink.CREAM)
            shape("M68 10 L68 20 L78 20 Z", Ink.SAND)
            listOf(28 to 60, 38 to 66, 48 to 54, 58 to 66, 68 to 48).forEach { (y, end) -> line("M26 $y L$end $y", Ink.GREY, 2) }
            circle(30, 82, 6, Ink.RED)
            shape("M92 4 Q98 30 74 64 L70 68 L72 61 Q80 32 92 4 Z", Ink.WHITE)
            line("M90 10 Q86 40 72 64", Ink.GREY, 1.2)
        }

    val BIBLIOTHEQUE =
        picto("bibliotheque", "une bibliothèque", "biblijotEk", listOf("bibliothèque")) {
            box(8, 6, 84, 88, Ink.WOOD, 3)
            box(15, 12, 70, 76, Ink.BROWN, flat = true)
            val inks = listOf(Ink.RED, Ink.BLUE, Ink.GREEN, Ink.YELLOW, Ink.PURPLE, Ink.ORANGE, Ink.NAVY)
            listOf(36, 62, 88).forEachIndexed { row, base ->
                var x = 17
                var k = row * 2
                while (x < 78) {
                    val w = 6 + (k * 5) % 5
                    val h = 18 - (k * 3) % 6
                    box(x, base - h, w, h, inks[k % inks.size], 1)
                    x += w + 1
                    k++
                }
                box(12, base, 76, 5, Ink.WOOD)
            }
        }

    val FORT =
        picto("fort", "un fort (un château fort)", "fOR", listOf("fort")) {
            ground(6, 88)
            line("M20 30 L20 8", Ink.CHARCOAL, 2)
            shape("M20 8 L36 13 L20 18 Z", Ink.RED)
            box(14, 46, 72, 42, Ink.STONE)
            listOf(22, 34, 46, 58, 70).forEach { x -> box(x, 40, 7, 7, Ink.STONE) }
            box(6, 30, 24, 58, Ink.STONE)
            box(70, 30, 24, 58, Ink.STONE)
            listOf(6, 14, 22, 70, 78, 86).forEach { x -> box(x, 24, 7, 7, Ink.STONE) }
            shape("M40 88 L40 66 Q50 54 60 66 L60 88 Z", Ink.BROWN)
            box(15, 44, 6, 10, Ink.OUTLINE, 2, flat = true)
            box(79, 44, 6, 10, Ink.OUTLINE, 2, flat = true)
        }

    val ALL =
        listOf(
            ROUE,
            LUTH,
            BUT,
            CAR,
            VAN,
            CORDE,
            FIL,
            SCIE,
            HORLOGE,
            ARGENT,
            OR,
            FER,
            CHARRUE,
            CORDONNIER,
            FORGERON,
            ECRIT,
            BIBLIOTHEQUE,
            FORT,
        )
}
