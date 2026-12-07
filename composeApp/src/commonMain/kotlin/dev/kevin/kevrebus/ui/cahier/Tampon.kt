package dev.kevin.kevrebus.ui.cahier

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.kevin.kevrebus.ui.components.LocalAnimated
import dev.kevin.kevrebus.ui.components.RebusIcons
import dev.kevin.kevrebus.ui.theme.CahierColors
import dev.kevin.kevrebus.ui.theme.RebusTheme
import dev.kevin.kevrebus.ui.theme.Spacing

/**
 * Le tampon du maître : un cadre double à l'encre rouge, penché, et son mot (« Très bien »). Quand
 * [landed] devient vrai, il se pose : il arrive de plus haut, plus grand, et s'écrase sur la page.
 */
@Composable
fun Tampon(
    text: String,
    modifier: Modifier = Modifier,
    landed: Boolean = true,
    tilt: Float = TILT,
) {
    val press = rememberPress(landed)
    Box(
        modifier
            .graphicsLayer {
                rotationZ = tilt
                val s = 1f + (1f - press.value) * LIFT
                scaleX = s
                scaleY = s
                alpha = press.value
            }.drawWithCache {
                val ink = INK.toPx()
                val gap = GAP.toPx()
                val r = CornerRadius(RADIUS.toPx())
                onDrawBehind {
                    drawRoundRect(CahierColors.Rouge, Offset(ink / 2, ink / 2), Size(size.width - ink, size.height - ink), r, Stroke(ink))
                    drawRoundRect(
                        CahierColors.Rouge,
                        Offset(gap, gap),
                        Size(size.width - 2 * gap, size.height - 2 * gap),
                        r,
                        Stroke(ink / 2),
                    )
                }
            }.padding(horizontal = Spacing.m, vertical = Spacing.xs),
        contentAlignment = Alignment.Center,
    ) {
        Text(text, style = RebusTheme.type.heading.copy(color = CahierColors.Rouge), textAlign = TextAlign.Center, maxLines = 1)
    }
}

/** Une étoile tamponnée dans un rond rouge ; tant qu'elle n'est pas gagnée, son rond reste en pointillé. */
@Composable
fun TamponEtoile(
    lit: Boolean,
    diameter: Dp,
    modifier: Modifier = Modifier,
) {
    val press = rememberPress(lit)
    Box(
        modifier.size(diameter).drawWithCache {
            val ink = INK.toPx()
            val dashed = Stroke(ink / 2, pathEffect = PathEffect.dashPathEffect(floatArrayOf(DASH.toPx(), DASH.toPx())))
            onDrawBehind { drawCircle(CahierColors.EncreClaire, size.minDimension / 2 - ink, style = dashed) }
        },
        contentAlignment = Alignment.Center,
    ) {
        if (lit) {
            Box(
                Modifier
                    .size(diameter)
                    .graphicsLayer {
                        rotationZ = TILT
                        val s = 1f + (1f - press.value) * LIFT
                        scaleX = s
                        scaleY = s
                        alpha = press.value
                    }.drawWithCache {
                        val ink = INK.toPx()
                        onDrawBehind {
                            val r = size.minDimension / 2
                            drawCircle(CahierColors.Rouge, r - ink / 2, style = Stroke(ink))
                            drawCircle(CahierColors.Rouge, r - ink * 2.5f, style = Stroke(ink / 2))
                        }
                    },
                contentAlignment = Alignment.Center,
            ) {
                Icon(RebusIcons.Star, contentDescription = null, tint = CahierColors.Rouge, modifier = Modifier.size(diameter * STAR_SHARE))
            }
        }
    }
}

/** L'avancée du coup de tampon (0 en l'air, 1 posé) ; posé d'emblée quand les animations sont coupées. */
@Composable
private fun rememberPress(landed: Boolean): Animatable<Float, *> {
    val animated = LocalAnimated.current
    val press = remember { Animatable(if (landed && !animated) 1f else 0f) }
    LaunchedEffect(landed, animated) {
        when {
            !landed -> press.snapTo(0f)
            !animated -> press.snapTo(1f)
            else -> press.animateTo(1f, tween(PRESS_MS, easing = FastOutSlowInEasing))
        }
    }
    return press
}

private val INK = 3.dp
private val GAP = 6.dp
private val RADIUS = 6.dp
private val DASH = 4.dp
private const val TILT = -9f
private const val LIFT = 0.9f
private const val PRESS_MS = 260
private const val STAR_SHARE = 0.55f
