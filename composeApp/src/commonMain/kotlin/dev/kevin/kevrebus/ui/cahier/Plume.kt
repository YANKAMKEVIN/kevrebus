package dev.kevin.kevrebus.ui.cahier

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.kevin.kevrebus.ui.theme.CahierColors
import dev.kevin.kit.ui.skin.idlePhase
import kotlin.math.PI
import kotlin.math.sin

/**
 * Le mouvement signature : le stylo-plume qui écrit. Au repos, sa pointe trace de petites boucles,
 * comme une main qui finit un mot ; le mouvement se lit dans le bloc `graphicsLayer` (aucune
 * recomposition) et s'arrête quand le système demande moins d'animations.
 */
@Composable
fun Plume(
    modifier: Modifier = Modifier,
    size: Dp = PEN_SIZE,
) {
    val phase = idlePhase(PERIOD_MS)
    Box(
        modifier
            .size(size)
            .clearAndSetSemantics {}
            .graphicsLayer {
                val a = phase.value * TURN
                translationX = sin(a) * SCRIBBLE_X.toPx()
                translationY = sin(a * 2) * SCRIBBLE_Y.toPx()
                rotationZ = sin(a) * ROCK
                transformOrigin = TransformOrigin(0f, 1f)
            }.drawWithCache {
                val w = size.toPx()
                val pen = plumePaths(w)
                val ink = w * OUTLINE
                onDrawBehind {
                    rotate(TILT, Offset(0f, w)) {
                        drawPath(pen.barrel, CahierColors.Encre)
                        drawPath(pen.cap, CahierColors.EncreAppuyee)
                        drawPath(pen.nib, CahierColors.Crayon)
                        drawPath(pen.nib, CahierColors.Mine, style = Stroke(ink))
                        drawLine(CahierColors.Mine, pen.slitFrom, pen.slitTo, ink)
                    }
                }
            },
    )
}

private class PlumePaths(
    val barrel: Path,
    val cap: Path,
    val nib: Path,
    val slitFrom: Offset,
    val slitTo: Offset,
)

/** Le stylo couché à l'horizontale, pointe en bas à gauche de la case ([w] de côté). */
private fun plumePaths(w: Float): PlumePaths {
    val y = w
    val t = w * THICK
    val nibEnd = w * NIB
    val capFrom = w * CAP_FROM
    return PlumePaths(
        barrel =
            Path().apply {
                moveTo(nibEnd, y - t / 2)
                lineTo(w * 1.4f, y - t / 2)
                quadraticTo(w * 1.48f, y, w * 1.4f, y + t / 2)
                lineTo(nibEnd, y + t / 2)
                close()
            },
        cap =
            Path().apply {
                moveTo(capFrom, y - t / 2 - 1f)
                lineTo(w * 1.4f, y - t / 2 - 1f)
                quadraticTo(w * 1.48f, y, w * 1.4f, y + t / 2 + 1f)
                lineTo(capFrom, y + t / 2 + 1f)
                close()
            },
        nib =
            Path().apply {
                moveTo(0f, y)
                quadraticTo(nibEnd * 0.5f, y - t * 0.7f, nibEnd, y - t * 0.42f)
                lineTo(nibEnd, y + t * 0.42f)
                quadraticTo(nibEnd * 0.5f, y + t * 0.7f, 0f, y)
                close()
            },
        slitFrom = Offset(w * 0.04f, y),
        slitTo = Offset(nibEnd * 0.7f, y),
    )
}

private val PEN_SIZE = 40.dp
private val SCRIBBLE_X = 5.dp
private val SCRIBBLE_Y = 2.dp
private const val ROCK = 4f
private const val TILT = -38f
private const val PERIOD_MS = 1800
private const val TURN = 2f * PI.toFloat()
private const val THICK = 0.26f
private const val NIB = 0.36f
private const val CAP_FROM = 0.95f
private const val OUTLINE = 0.03f
