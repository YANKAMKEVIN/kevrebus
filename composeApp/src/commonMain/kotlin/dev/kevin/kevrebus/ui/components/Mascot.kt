package dev.kevin.kevrebus.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.semantics.clearAndSetSemantics
import dev.kevin.kevrebus.ui.theme.OwlColors
import dev.kevin.kevrebus.ui.theme.RebusColors

/** Humeurs de Baba Hou, le hibou mascotte. */
enum class Mood { HAPPY, CHEER, SAD, THINK }

/**
 * Baba Hou, le hibou lettré : lunettes rondes, toque de savant et plastron clair. Dessiné en code
 * (mêmes cotes que `outils/icone.py`), il reste net à toutes les tailles et change de pose selon
 * l'humeur : ailes levées quand il se réjouit, regard en coin quand il réfléchit, tête basse quand
 * c'est raté.
 */
@Composable
fun Mascot(
    mood: Mood,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier.clearAndSetSemantics {}) { drawOwl(mood) }
}

private class Owl(
    val scope: DrawScope,
) {
    val u = scope.size.minDimension / UNITS
    private val left = (scope.size.width - UNITS * u) / 2
    private val top = (scope.size.height - UNITS * u) / 2

    fun at(
        x: Float,
        y: Float,
    ) = Offset(left + x * u, top + y * u)

    fun oval(
        color: Color,
        cx: Float,
        cy: Float,
        rx: Float,
        ry: Float,
    ) = scope.drawOval(color, at(cx - rx, cy - ry), Size(2 * rx * u, 2 * ry * u))

    fun path(vararg points: Pair<Float, Float>): Path =
        Path().apply {
            points.forEachIndexed { i, (x, y) ->
                val p = at(x, y)
                if (i == 0) moveTo(p.x, p.y) else lineTo(p.x, p.y)
            }
            close()
        }

    fun arc(
        x1: Float,
        y1: Float,
        cx: Float,
        cy: Float,
        x2: Float,
        y2: Float,
        color: Color = RebusColors.Ink,
        width: Float = 2.4f,
    ) {
        val p =
            Path().apply {
                moveTo(at(x1, y1).x, at(x1, y1).y)
                quadraticTo(at(cx, cy).x, at(cx, cy).y, at(x2, y2).x, at(x2, y2).y)
            }
        scope.drawPath(p, color, style = Stroke(width * u, cap = StrokeCap.Round))
    }
}

private fun DrawScope.drawOwl(mood: Mood) {
    val o = Owl(this)
    o.oval(RebusColors.Shadow, 50f, 94f, 30f, 4f)
    o.oval(RebusColors.Gold, 41f, 91f, 6f, 3.5f)
    o.oval(RebusColors.Gold, 59f, 91f, 6f, 3.5f)
    // Ailes : levées pour la joie, tombantes pour la peine.
    val wing =
        when (mood) {
            Mood.CHEER -> WING_UP
            Mood.SAD -> WING_DOWN
            Mood.HAPPY, Mood.THINK -> WING_REST
        }
    // Une aile levée pivote autour de l'épaule ; au repos, autour de son milieu.
    val shoulder = if (mood == Mood.CHEER) 50f else 64f
    rotate(wing, o.at(if (mood == Mood.CHEER) 28f else 22f, shoulder)) { o.oval(OwlColors.Dark, 22f, 64f, 9f, 20f) }
    rotate(-wing, o.at(if (mood == Mood.CHEER) 72f else 78f, shoulder)) { o.oval(OwlColors.Dark, 78f, 64f, 9f, 20f) }
    drawPath(o.path(24f to 36f, 21f to 15f, 39f to 29f), OwlColors.Dark)
    drawPath(o.path(76f to 36f, 79f to 15f, 61f to 29f), OwlColors.Dark)
    o.oval(OwlColors.Body, 50f, 60f, 30f, 32f)
    o.oval(OwlColors.Belly, 50f, 73f, 18f, 18f)
    listOf(43f to 68f, 51f to 68f, 47f to 76f).forEach { (x, y) ->
        o.arc(x, y, x + 3f, y + 4f, x + 6f, y, OwlColors.Body, 1.6f)
    }
    drawEyes(o, mood)
    // Bec : fermé, ou ouvert quand il se réjouit.
    drawPath(o.path(46f to 55f, 54f to 55f, 50f to 62f), RebusColors.Gold)
    if (mood == Mood.CHEER) drawPath(o.path(47f to 60f, 53f to 60f, 50f to 65f), RebusColors.GoldDeep)
    // Toque de savant et son pompon.
    drawRoundRect(RebusColors.Ink, o.at(38f, 20f), Size(24 * o.u, 10 * o.u), CornerRadius(2 * o.u))
    drawPath(o.path(26f to 20f, 50f to 11f, 74f to 20f, 50f to 29f), RebusColors.Ink)
    drawLine(RebusColors.Gold, o.at(50f, 20f), o.at(69f, 23f), 1.8f * o.u, StrokeCap.Round)
    drawLine(RebusColors.Gold, o.at(69f, 23f), o.at(69f, 31f), 1.8f * o.u, StrokeCap.Round)
    o.oval(RebusColors.Gold, 69f, 33f, 2.2f, 3f)
}

private fun DrawScope.drawEyes(
    o: Owl,
    mood: Mood,
) {
    val look =
        when (mood) {
            Mood.THINK -> Offset(2.2f * o.u, -2f * o.u)
            Mood.SAD -> Offset(0f, 2.5f * o.u)
            Mood.HAPPY, Mood.CHEER -> Offset.Zero
        }
    for (x in listOf(38f, 62f)) {
        drawCircle(OwlColors.Face, 13 * o.u, o.at(x, 46f))
        if (mood == Mood.CHEER) {
            // Yeux plissés de joie.
            o.arc(x - 5f, 48f, x, 41f, x + 5f, 48f, width = 2.8f)
        } else {
            drawCircle(RebusColors.Ink, 5.5f * o.u, o.at(x, 46f) + look)
            drawCircle(RebusColors.White, 1.8f * o.u, o.at(x - 2f, 44f) + look)
        }
        if (mood == Mood.SAD) o.arc(x - 8f, 38f, x, 41f, x + 8f, 38f, width = 2.4f)
        drawCircle(RebusColors.Ink, 10.5f * o.u, o.at(x, 46f), style = Stroke(2.4f * o.u))
    }
    o.arc(48.5f, 45f, 50f, 43f, 51.5f, 45f)
}

private const val UNITS = 100f
private const val WING_REST = 15f
private const val WING_UP = 120f
private const val WING_DOWN = 4f
