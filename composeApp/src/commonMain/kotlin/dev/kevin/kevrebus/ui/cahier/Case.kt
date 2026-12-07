package dev.kevin.kevrebus.ui.cahier

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import dev.kevin.kevrebus.ui.theme.CahierColors
import dev.kevin.kit.ui.skin.IconSpec

/**
 * Le bouton à icône : une case de cahier, carrée, tracée à l'encre et doublée d'un filet bleu, posée sur
 * son ombre. Elle s'enfonce sous le doigt ; au clavier, un pointillé rouge l'entoure.
 */
@Composable
fun Case(
    spec: IconSpec,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val focused by interaction.collectIsFocusedAsState()
    val sink by animateFloatAsState(if (pressed) 1f else 0f)
    Box(
        modifier
            .size(spec.size)
            .graphicsLayer { alpha = if (spec.enabled) 1f else DISABLED_ALPHA }
            .clickable(interactionSource = interaction, indication = null, enabled = spec.enabled, role = Role.Button, onClick = onClick)
            .caseDeCahier(focused, sink),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            spec.icon,
            contentDescription = spec.label,
            tint = CahierColors.Encre,
            modifier = Modifier.size(spec.size * ICON_SHARE).graphicsLayer { translationY = sink * DROP.toPx() },
        )
    }
}

private fun Modifier.caseDeCahier(
    focused: Boolean,
    sink: Float,
): Modifier =
    drawWithCache {
        val drop = DROP.toPx()
        val ink = INK.toPx()
        val inset = INSET.toPx()
        val face = Size(size.width - drop, size.height - drop)
        val dashed = Stroke(ink, pathEffect = PathEffect.dashPathEffect(floatArrayOf(DASH.toPx(), DASH.toPx())))
        onDrawBehind {
            drawRect(CahierColors.Ombre, Offset(drop, drop), face)
            val at = Offset(drop * sink, drop * sink)
            drawRect(CahierColors.Fiche, at, face)
            drawRect(CahierColors.Encre, at + Offset(ink / 2, ink / 2), Size(face.width - ink, face.height - ink), style = Stroke(ink))
            drawRect(
                CahierColors.Seyes,
                at + Offset(inset, inset),
                Size(face.width - 2 * inset, face.height - 2 * inset),
                style = Stroke(ink / 2),
            )
            if (focused) {
                val gap = FOCUS_GAP.toPx()
                drawRect(CahierColors.Rouge, Offset(-gap, -gap), Size(size.width + 2 * gap, size.height + 2 * gap), style = dashed)
            }
        }
    }

private val DROP = 3.dp
private val INK = 2.dp
private val INSET = 5.dp
private val DASH = 4.dp
private val FOCUS_GAP = 3.dp
private const val ICON_SHARE = 0.5f
private const val DISABLED_ALPHA = 0.4f
