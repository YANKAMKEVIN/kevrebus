package dev.kevin.kevrebus.art

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

/**
 * Lit un tracé écrit comme en SVG, en coordonnées absolues : `M x y`, `L x y`, `Q cx cy x y`,
 * `C c1x c1y c2x c2y x y` et `Z`. Une commande peut se répéter sans repréciser sa lettre.
 */
object PathParser {
    fun parse(d: String): List<Cmd> {
        val tokens = TOKEN.findAll(d).map { it.value }.toList()
        val cmds = ArrayList<Cmd>()
        var i = 0
        var op = ' '

        fun num(): Float = tokens.getOrNull(i++)?.toFloatOrNull() ?: throw IllegalArgumentException("Tracé incomplet : $d")
        while (i < tokens.size) {
            val t = tokens[i]
            if (t[0].isLetter()) {
                op = t[0]
                i++
                if (op == 'Z') {
                    cmds += Cmd.Close
                    continue
                }
            }
            cmds +=
                when (op) {
                    'M' -> Cmd.Move(num(), num()).also { op = 'L' }
                    'L' -> Cmd.To(num(), num())
                    'Q' -> Cmd.Quad(num(), num(), num(), num())
                    'C' -> Cmd.Cubic(num(), num(), num(), num(), num(), num())
                    else -> throw IllegalArgumentException("Commande inconnue « $op » : $d")
                }
        }
        require(cmds.firstOrNull() is Cmd.Move) { "Un tracé commence par M : $d" }
        return cmds
    }

    private val TOKEN = Regex("[MLQCZ]|-?\\d*\\.?\\d+")
}

/** Petit langage pour écrire un dessin : chaque appel ajoute une forme, dans l'ordre de peinture. */
class SketchBuilder {
    private val shapes = ArrayList<Shape>()

    private fun paint(
        flat: Boolean,
        line: Number?,
    ): Paint =
        when {
            line != null -> Paint.Line(line.toFloat())
            flat -> Paint.Flat
            else -> Paint.Filled
        }

    fun circle(
        x: Number,
        y: Number,
        r: Number,
        ink: Ink,
        flat: Boolean = false,
        line: Number? = null,
    ) {
        shapes += Shape.Circle(x.toFloat(), y.toFloat(), r.toFloat(), ink, paint(flat, line))
    }

    fun oval(
        x: Number,
        y: Number,
        w: Number,
        h: Number,
        ink: Ink,
        flat: Boolean = false,
        line: Number? = null,
    ) {
        shapes += Shape.Oval(x.toFloat(), y.toFloat(), w.toFloat(), h.toFloat(), ink, paint(flat, line))
    }

    fun box(
        x: Number,
        y: Number,
        w: Number,
        h: Number,
        ink: Ink,
        r: Number = 0,
        flat: Boolean = false,
        line: Number? = null,
    ) {
        shapes += Shape.Box(x.toFloat(), y.toFloat(), w.toFloat(), h.toFloat(), r.toFloat(), ink, paint(flat, line))
    }

    /** Forme pleine (le tracé est refermé). */
    fun shape(
        d: String,
        ink: Ink,
        flat: Boolean = false,
    ) {
        shapes += Shape.Trace(PathParser.parse(d), ink, paint(flat, null))
    }

    /** Trait (tracé ouvert), brun par défaut. */
    fun line(
        d: String,
        ink: Ink = Ink.OUTLINE,
        width: Number = LINE,
    ) {
        shapes += Shape.Trace(PathParser.parse(d), ink, Paint.Line(width.toFloat()))
    }

    /** Trait épais cerné de brun (queue, tige, bras). */
    fun tube(
        d: String,
        ink: Ink,
        width: Number = TUBE,
    ) {
        line(d, Ink.OUTLINE, width.toFloat() + 2 * Sketch.OUTLINE_WIDTH)
        line(d, ink, width)
    }

    /** Étoile ou couronne : [points] pointes entre les rayons [outer] et [inner] (soleil, crinière). */
    fun star(
        cx: Number,
        cy: Number,
        outer: Number,
        inner: Number,
        points: Int,
        ink: Ink,
        flat: Boolean = false,
    ) {
        val d = StringBuilder()
        for (i in 0 until points * 2) {
            val r = if (i % 2 == 0) outer.toFloat() else inner.toFloat()
            val a = i * PI / points - PI / 2
            d.append(if (i == 0) "M" else "L").append(' ')
            d
                .append(
                    round2(cx.toFloat() + r * cos(a).toFloat()),
                ).append(' ')
                .append(round2(cy.toFloat() + r * sin(a).toFloat()))
                .append(' ')
        }
        shape(d.append('Z').toString(), ink, flat)
    }

    /** Ombre portée au sol, sous le dessin. */
    fun ground(
        x: Number = 18,
        w: Number = 64,
        y: Number = 88,
    ) = oval(x, y, w, 8, Ink.SHADOW, flat = true)

    /** Deux yeux ronds et brillants (le regard rend les dessins vivants). */
    fun eye(
        x: Number,
        y: Number,
        r: Number = 3.2,
    ) {
        circle(x, y, r, Ink.OUTLINE, flat = true)
        circle(x.toFloat() - r.toFloat() * GLINT, y.toFloat() - r.toFloat() * GLINT, r.toFloat() * GLINT, Ink.WHITE, flat = true)
    }

    /** Réutilise un autre dessin, décalé et agrandi. */
    fun use(
        other: Sketch,
        dx: Number = 0,
        dy: Number = 0,
        k: Number = 1,
    ) {
        shapes += other.moved(dx.toFloat(), dy.toFloat(), k.toFloat()).shapes
    }

    fun build(): Sketch = Sketch(shapes.toList())

    private companion object {
        const val LINE = 3
        const val TUBE = 6
        const val GLINT = 0.35f
    }
}

fun sketch(block: SketchBuilder.() -> Unit): Sketch = SketchBuilder().apply(block).build()

/** Arrondi au centième, écrit sans notation scientifique. */
private fun round2(v: Float): String {
    val c = (v * 100).roundToInt()
    val sign = if (c < 0) "-" else ""
    val a = kotlin.math.abs(c)
    return "$sign${a / 100}.${(a % 100).toString().padStart(2, '0')}"
}
