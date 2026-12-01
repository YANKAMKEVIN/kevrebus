package dev.kevin.kevrebus.ui.game

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import dev.kevin.kevrebus.art.Cmd
import dev.kevin.kevrebus.art.Ink
import dev.kevin.kevrebus.art.Paint
import dev.kevin.kevrebus.art.Shape
import dev.kevin.kevrebus.art.Sketch
import dev.kevin.kevrebus.ui.theme.color

/**
 * Peint un dessin décrit en données (core/art) : chaque forme dans son repère de 100 x 100, mis à
 * l'échelle du carré [side] posé en [topLeft]. Les tracés sont construits une fois puis gardés.
 */
fun DrawScope.drawSketch(
    sketch: Sketch,
    topLeft: Offset,
    side: Float,
) {
    val k = side / Sketch.SIZE
    translate(topLeft.x, topLeft.y) {
        scale(k, k, pivot = Offset.Zero) {
            sketch.shapes.forEach { drawShape(it) }
        }
    }
}

private val OUTLINE = Stroke(Sketch.OUTLINE_WIDTH, cap = StrokeCap.Round, join = StrokeJoin.Round)

private fun DrawScope.drawShape(shape: Shape) {
    val ink = shape.ink.color
    val styles: List<Pair<Color, DrawStyle>> =
        when (val p = shape.paint) {
            Paint.Filled -> listOf(ink to Fill, Ink.OUTLINE.color to OUTLINE)
            Paint.Flat -> listOf(ink to Fill)
            is Paint.Line -> listOf(ink to Stroke(p.width, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
    styles.forEach { (color, style) ->
        when (shape) {
            is Shape.Circle -> drawCircle(color, shape.r, Offset(shape.x, shape.y), style = style)
            is Shape.Oval -> drawOval(color, Offset(shape.x, shape.y), Size(shape.w, shape.h), style = style)
            is Shape.Box ->
                drawRoundRect(color, Offset(shape.x, shape.y), Size(shape.w, shape.h), CornerRadius(shape.r), style = style)
            is Shape.Trace -> drawPath(PathCache.of(shape), color, style = style)
        }
    }
}

/** Les tracés des pictogrammes, construits une seule fois (les dessins ne changent jamais). */
private object PathCache {
    private val paths = HashMap<Shape.Trace, Path>()

    fun of(trace: Shape.Trace): Path =
        paths.getOrPut(trace) {
            Path().apply {
                trace.cmds.forEach { c ->
                    when (c) {
                        is Cmd.Move -> moveTo(c.x, c.y)
                        is Cmd.To -> lineTo(c.x, c.y)
                        is Cmd.Quad -> quadraticTo(c.cx, c.cy, c.x, c.y)
                        is Cmd.Cubic -> cubicTo(c.c1x, c.c1y, c.c2x, c.c2y, c.x, c.y)
                        Cmd.Close -> close()
                    }
                }
            }
        }
}
