package dev.kevin.kevrebus.art

/**
 * Encres des dessins : une palette chaude et propre au jeu (terre, ocre, indigo, feuillage).
 * Les couleurs sont en ARGB, l'écran les lit telles quelles.
 */
enum class Ink(
    val argb: Long,
) {
    OUTLINE(0xFF3B2416),
    WHITE(0xFFFFFFFF),
    CREAM(0xFFFFF4DC),
    SAND(0xFFEBCB91),
    OCHRE(0xFFDC9A2E),
    YELLOW(0xFFFFCE3A),
    ORANGE(0xFFF08A24),
    RED(0xFFD8432F),
    PINK(0xFFF4A3B4),
    GREEN(0xFF3E9B4F),
    LEAF(0xFF8BC85E),
    BLUE(0xFF3C8DD6),
    SKY(0xFFA6D8F2),
    NAVY(0xFF2D4C7C),
    PURPLE(0xFF7B4DA8),
    BROWN(0xFF95592C),
    WOOD(0xFFCC8E4E),
    GREY(0xFF9C9BA3),
    STONE(0xFFCFC8BC),
    CHARCOAL(0xFF4B4A52),
    SKIN(0xFFB5703F),
    SKIN_DARK(0xFF7B4526),
    GOLD(0xFFF2B42A),
    SHADOW(0x33301808),
}

/** Manière de peindre une forme : pleine avec contour brun, pleine sans contour, ou en trait. */
sealed interface Paint {
    data object Filled : Paint

    data object Flat : Paint

    data class Line(
        val width: Float,
    ) : Paint
}

/** Une commande de tracé, en coordonnées absolues dans la boîte 100 x 100. */
sealed interface Cmd {
    data class Move(
        val x: Float,
        val y: Float,
    ) : Cmd

    data class To(
        val x: Float,
        val y: Float,
    ) : Cmd

    data class Quad(
        val cx: Float,
        val cy: Float,
        val x: Float,
        val y: Float,
    ) : Cmd

    data class Cubic(
        val c1x: Float,
        val c1y: Float,
        val c2x: Float,
        val c2y: Float,
        val x: Float,
        val y: Float,
    ) : Cmd

    data object Close : Cmd
}

/** Une forme élémentaire d'un dessin. */
sealed interface Shape {
    val ink: Ink
    val paint: Paint

    data class Circle(
        val x: Float,
        val y: Float,
        val r: Float,
        override val ink: Ink,
        override val paint: Paint,
    ) : Shape

    data class Oval(
        val x: Float,
        val y: Float,
        val w: Float,
        val h: Float,
        override val ink: Ink,
        override val paint: Paint,
    ) : Shape

    data class Box(
        val x: Float,
        val y: Float,
        val w: Float,
        val h: Float,
        val r: Float,
        override val ink: Ink,
        override val paint: Paint,
    ) : Shape

    data class Trace(
        val cmds: List<Cmd>,
        override val ink: Ink,
        override val paint: Paint,
    ) : Shape
}

/** Un dessin : des formes peintes dans l'ordre, dans une boîte de 100 x 100. */
data class Sketch(
    val shapes: List<Shape>,
) {
    /** Le même dessin, décalé de ([dx], [dy]) et agrandi de [k] (autour de l'origine). */
    fun moved(
        dx: Float,
        dy: Float,
        k: Float = 1f,
    ): Sketch = Sketch(shapes.map { it.moved(dx, dy, k) })

    /** Le même dessin vu dans un miroir vertical (gauche et droite échangées). */
    fun mirrored(): Sketch = Sketch(shapes.map { it.mirrored() })

    companion object {
        const val SIZE = 100f
        const val OUTLINE_WIDTH = 2.6f
    }
}

private fun Paint.scaled(k: Float): Paint = if (this is Paint.Line) Paint.Line(width * k) else this

private fun Cmd.map(f: (Float, Float) -> Pair<Float, Float>): Cmd =
    when (this) {
        is Cmd.Move -> f(x, y).let { Cmd.Move(it.first, it.second) }
        is Cmd.To -> f(x, y).let { Cmd.To(it.first, it.second) }
        is Cmd.Quad -> {
            val c = f(cx, cy)
            val p = f(x, y)
            Cmd.Quad(c.first, c.second, p.first, p.second)
        }
        is Cmd.Cubic -> {
            val a = f(c1x, c1y)
            val b = f(c2x, c2y)
            val p = f(x, y)
            Cmd.Cubic(a.first, a.second, b.first, b.second, p.first, p.second)
        }
        Cmd.Close -> Cmd.Close
    }

fun Shape.moved(
    dx: Float,
    dy: Float,
    k: Float,
): Shape =
    when (this) {
        is Shape.Circle -> copy(x = x * k + dx, y = y * k + dy, r = r * k, paint = paint.scaled(k))
        is Shape.Oval -> copy(x = x * k + dx, y = y * k + dy, w = w * k, h = h * k, paint = paint.scaled(k))
        is Shape.Box -> copy(x = x * k + dx, y = y * k + dy, w = w * k, h = h * k, r = r * k, paint = paint.scaled(k))
        is Shape.Trace -> copy(cmds = cmds.map { c -> c.map { x, y -> (x * k + dx) to (y * k + dy) } }, paint = paint.scaled(k))
    }

fun Shape.mirrored(): Shape {
    val s = Sketch.SIZE
    return when (this) {
        is Shape.Circle -> copy(x = s - x)
        is Shape.Oval -> copy(x = s - x - w)
        is Shape.Box -> copy(x = s - x - w)
        is Shape.Trace -> copy(cmds = cmds.map { c -> c.map { x, y -> (s - x) to y } })
    }
}

/** Points extrêmes d'une forme (les poignées des courbes comptent : c'est une borne large). */
fun Shape.bounds(): FloatArray =
    when (this) {
        is Shape.Circle -> floatArrayOf(x - r, y - r, x + r, y + r)
        is Shape.Oval -> floatArrayOf(x, y, x + w, y + h)
        is Shape.Box -> floatArrayOf(x, y, x + w, y + h)
        is Shape.Trace -> {
            val xs = ArrayList<Float>()
            val ys = ArrayList<Float>()
            cmds.forEach { c ->
                c.map { x, y ->
                    xs += x
                    ys += y
                    x to y
                }
            }
            floatArrayOf(xs.min(), ys.min(), xs.max(), ys.max())
        }
    }
