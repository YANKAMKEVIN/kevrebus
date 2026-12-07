package dev.kevin.kevrebus.ui.cahier

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.kevin.kevrebus.ui.theme.CahierColors
import dev.kevin.kevrebus.ui.theme.Dimens
import dev.kevin.kevrebus.ui.theme.RebusTheme
import dev.kevin.kevrebus.ui.theme.Spacing
import dev.kevin.kit.ui.skin.ButtonRank
import dev.kevin.kit.ui.skin.ButtonSpec

/**
 * Le bouton à texte : une étiquette de cahier aux coins creusés, collée sur la page.
 *  - l'action : l'étiquette passée à l'encre violette, le texte à la plume en clair, un filet intérieur ;
 *  - le secondaire : l'étiquette blanche bordée d'encre, filet bleu Seyès à l'intérieur ;
 *  - le discret : un mot à l'encre souligné à la règle en rouge.
 * Elle s'enfonce sous le doigt ; au clavier, un pointillé rouge l'entoure.
 */
@Composable
fun Etiquette(
    spec: ButtonSpec,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val focused by interaction.collectIsFocusedAsState()
    val sink by animateFloatAsState(if (pressed) 1f else 0f)
    val ghost = spec.rank == ButtonRank.GHOST
    val primary = spec.rank == ButtonRank.PRIMARY
    val height = if (spec.small) Dimens.buttonHeightSmall else Dimens.buttonHeight
    Box(
        modifier
            .defaultMinSize(minHeight = height)
            .graphicsLayer {
                translationY = sink * LIP.toPx()
                alpha = if (spec.enabled) 1f else DISABLED_ALPHA
            }.clickable(interactionSource = interaction, indication = null, enabled = spec.enabled, role = Role.Button, onClick = onClick)
            .then(if (ghost) Modifier else Modifier.etiquette(primary, focused, sink))
            .padding(start = Spacing.xl, end = Spacing.xl, top = Spacing.xs, bottom = if (ghost) Spacing.xs else LIP + Spacing.xs),
        contentAlignment = Alignment.Center,
    ) {
        val textColor = if (primary) CahierColors.Fiche else CahierColors.Encre
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                spec.text,
                style = (if (spec.small) RebusTheme.type.heading else RebusTheme.type.button).copy(color = textColor),
                textAlign = TextAlign.Center,
                maxLines = 1,
                modifier = if (ghost) Modifier.padding(bottom = Spacing.xxs).souligne() else Modifier,
            )
            spec.caption?.let {
                Text(
                    it,
                    style = RebusTheme.type.label.copy(color = if (primary) CahierColors.Fiche else CahierColors.EncreClaire),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                )
            }
        }
    }
}

/** Dessine l'étiquette derrière le texte : son relief, sa face, son filet, et le pointillé du focus. */
private fun Modifier.etiquette(
    primary: Boolean,
    focused: Boolean,
    sink: Float,
): Modifier =
    drawWithCache {
        val lip = LIP.toPx()
        val face = Size(size.width, size.height - lip)
        val notch = NOTCH.toPx()
        val outline = etiquettePath(face, notch)
        val frame = etiquettePath(face, notch, inset = FRAME_INSET.toPx())
        val border = Stroke(BORDER.toPx())
        val thread = Stroke(THREAD.toPx())
        val dashed = Stroke(BORDER.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(DASH.toPx(), DASH.toPx())))
        val focus = etiquettePath(Size(face.width + 2 * FOCUS_GAP.toPx(), face.height + 2 * FOCUS_GAP.toPx()), notch)
        onDrawBehind {
            translate(top = lip * (1f - sink)) {
                drawPath(outline, if (primary) CahierColors.EncreAppuyee else CahierColors.Ombre)
            }
            if (primary) {
                drawPath(outline, CahierColors.Encre)
                drawPath(frame, CahierColors.Fiche.copy(alpha = FRAME_ALPHA), style = thread)
            } else {
                drawPath(outline, CahierColors.Fiche)
                drawPath(outline, CahierColors.Encre, style = border)
                drawPath(frame, CahierColors.Seyes, style = thread)
            }
            if (focused) {
                translate(-FOCUS_GAP.toPx(), -FOCUS_GAP.toPx()) { drawPath(focus, CahierColors.Rouge, style = dashed) }
            }
        }
    }

/** Décalage de la face de l'étiquette pour son relief. */
private val LIP = 4.dp
private val NOTCH = 10.dp
private val FRAME_INSET = 5.dp
private val BORDER = 2.dp
private val THREAD = 1.dp
private val DASH = 5.dp
private val FOCUS_GAP = 4.dp
private const val FRAME_ALPHA = 0.75f
private const val DISABLED_ALPHA = 0.45f
