package dev.kevin.kevrebus.ui.cahier

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import dev.kevin.kevrebus.ui.theme.CahierColors
import kotlin.math.PI
import kotlin.math.sin

/** Les objets de la trousse qui remplacent les ronds d'outils sous le plateau. */
enum class Outil { GOMME, CRAYON, EPONGE }

/**
 * Un outil de la trousse posé sur la page : la gomme (annuler), le crayon (l'indice), l'éponge (tout
 * effacer). Il se soulève sous le doigt ; [wiggle] (0..1, lu au dessin) le fait gigoter pour attirer
 * l'œil sans recomposer l'écran. Au clavier, un pointillé rouge l'entoure.
 */
@Composable
fun OutilTrousse(
    outil: Outil,
    label: String,
    enabled: Boolean,
    wiggle: State<Float>,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val focused by interaction.collectIsFocusedAsState()
    val lift by animateFloatAsState(if (pressed) 1f else 0f)
    Box(
        modifier
            .size(TOOL_SIZE)
            .clickable(interactionSource = interaction, indication = null, enabled = enabled, role = Role.Button, onClick = onClick)
            .semantics { contentDescription = label }
            .graphicsLayer {
                alpha = if (enabled) 1f else DISABLED_ALPHA
                rotationZ = sin(wiggle.value * TURN) * WIGGLE_DEGREES
                translationY = -lift * LIFT.toPx()
            }.drawWithCache {
                val ink = INK.toPx()
                val dashed = Stroke(ink, pathEffect = PathEffect.dashPathEffect(floatArrayOf(DASH.toPx(), DASH.toPx())))
                val pencil = pencilPath(size.width, size.height)
                onDrawBehind {
                    when (outil) {
                        Outil.GOMME -> gomme(ink)
                        Outil.CRAYON -> crayon(pencil, ink)
                        Outil.EPONGE -> eponge(ink)
                    }
                    if (focused) drawRect(CahierColors.Rouge, style = dashed)
                }
            },
    )
}

/** La gomme bicolore, penchée : rose pour le crayon, bleue pour l'encre. */
private fun DrawScope.gomme(ink: Float) {
    val w = size.width * GOMME_W
    val h = size.height * GOMME_H
    val at = Offset((size.width - w) / 2, (size.height - h) / 2)
    val r = CornerRadius(h * CORNER)
    rotate(GOMME_TILT) {
        drawRoundRect(CahierColors.Ombre, at + Offset(ink * 2, ink * 2), Size(w, h), r)
        drawRoundRect(CahierColors.GommeBleue, at, Size(w, h), r)
        drawRoundRect(CahierColors.GommeRose, at, Size(w * PINK_SHARE, h), r)
        drawRect(CahierColors.GommeRose, at + Offset(w * PINK_SHARE / 2, 0f), Size(w * PINK_SHARE / 2, h))
        drawRoundRect(CahierColors.Mine, at, Size(w, h), r, Stroke(ink))
    }
}

/** Le crayon à papier jaune, sa mine taillée et sa gomme au bout. */
private fun DrawScope.crayon(
    body: PencilPaths,
    ink: Float,
) {
    rotate(CRAYON_TILT) {
        drawPath(body.wood, CahierColors.CrayonBois)
        drawPath(body.lead, CahierColors.Mine)
        drawPath(body.body, CahierColors.Crayon)
        drawPath(body.cap, CahierColors.GommeRose)
        drawPath(body.wood, CahierColors.Mine, style = Stroke(ink))
        drawPath(body.body, CahierColors.Mine, style = Stroke(ink))
        drawPath(body.cap, CahierColors.Mine, style = Stroke(ink))
        drawLine(CahierColors.Mine, body.ridgeFrom, body.ridgeTo, ink / 2)
    }
}

/** L'éponge du tableau, jaune et trouée. */
private fun DrawScope.eponge(ink: Float) {
    val w = size.width * EPONGE_W
    val h = size.height * EPONGE_H
    val at = Offset((size.width - w) / 2, (size.height - h) / 2)
    val r = CornerRadius(h * CORNER)
    rotate(EPONGE_TILT) {
        drawRoundRect(CahierColors.Ombre, at + Offset(ink * 2, ink * 2), Size(w, h), r)
        drawRoundRect(CahierColors.Eponge, at, Size(w, h), r)
        HOLES.forEach { (x, y, k) -> drawCircle(CahierColors.EpongeTrou, h * k, at + Offset(w * x, h * y)) }
        drawRoundRect(CahierColors.Mine, at, Size(w, h), r, Stroke(ink))
    }
}

private class PencilPaths(
    val body: Path,
    val wood: Path,
    val lead: Path,
    val cap: Path,
    val ridgeFrom: Offset,
    val ridgeTo: Offset,
)

/** Les morceaux du crayon, couché à l'horizontale au centre de la case (la rotation vient au dessin). */
private fun pencilPath(
    w: Float,
    h: Float,
): PencilPaths {
    val thick = h * PENCIL_THICK
    val top = (h - thick) / 2
    val bottom = top + thick
    val left = w * (1f - PENCIL_LENGTH) / 2
    val right = w - left
    val tip = left + w * PENCIL_LENGTH * TIP_SHARE
    val capAt = right - w * PENCIL_LENGTH * CAP_SHARE
    val mid = h / 2
    val leadAt = left + (tip - left) * LEAD_SHARE
    return PencilPaths(
        body = rect(tip, top, capAt, bottom),
        wood =
            Path().apply {
                moveTo(left, mid)
                lineTo(tip, top)
                lineTo(tip, bottom)
                close()
            },
        lead =
            Path().apply {
                moveTo(left, mid)
                lineTo(leadAt, mid - thick * (leadAt - left) / (tip - left) / 2)
                lineTo(leadAt, mid + thick * (leadAt - left) / (tip - left) / 2)
                close()
            },
        cap = rect(capAt, top, right, bottom),
        ridgeFrom = Offset(tip, mid),
        ridgeTo = Offset(capAt, mid),
    )
}

private fun rect(
    l: Float,
    t: Float,
    r: Float,
    b: Float,
): Path =
    Path().apply {
        moveTo(l, t)
        lineTo(r, t)
        lineTo(r, b)
        lineTo(l, b)
        close()
    }

/** Trous de l'éponge : position (part de la largeur, de la hauteur) et rayon (part de la hauteur). */
private val HOLES =
    listOf(
        Triple(0.2f, 0.32f, 0.1f),
        Triple(0.42f, 0.66f, 0.08f),
        Triple(0.62f, 0.3f, 0.07f),
        Triple(0.8f, 0.64f, 0.1f),
        Triple(0.3f, 0.78f, 0.05f),
    )

/** La place d'un outil : 64 x 48 dp, au-dessus du minimum tactile. */
private val TOOL_SIZE = DpSize(64.dp, 48.dp)
private val INK = 1.5.dp
private val DASH = 4.dp
private val LIFT = 4.dp
private const val DISABLED_ALPHA = 0.38f
private const val TURN = 2f * PI.toFloat()
private const val WIGGLE_DEGREES = 10f
private const val CORNER = 0.22f
private const val GOMME_W = 0.66f
private const val GOMME_H = 0.42f
private const val PINK_SHARE = 0.58f
private const val GOMME_TILT = -14f
private const val CRAYON_TILT = -24f
private const val PENCIL_THICK = 0.26f
private const val PENCIL_LENGTH = 0.92f
private const val TIP_SHARE = 0.2f
private const val CAP_SHARE = 0.14f
private const val LEAD_SHARE = 0.4f
private const val EPONGE_W = 0.7f
private const val EPONGE_H = 0.5f
private const val EPONGE_TILT = 8f
