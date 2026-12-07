package dev.kevin.kevrebus.ui.cahier

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import dev.kevin.kevrebus.ui.theme.CahierColors

/**
 * La jauge : une règle graduée de la trousse, dont la part gagnée est passée au surligneur jaune. Les
 * graduations sont tracées une fois par taille ; seule la longueur surlignée dépend de [fraction].
 */
@Composable
fun RegleGraduee(
    fraction: Float,
    modifier: Modifier = Modifier,
) {
    val f = fraction.coerceIn(0f, 1f)
    Box(
        modifier
            .height(HEIGHT)
            .semantics { progressBarRangeInfo = ProgressBarRangeInfo(f, 0f..1f) }
            .drawWithCache {
                val ink = INK.toPx()
                val small = size.height * SMALL_TICK
                val big = size.height * BIG_TICK
                val step = size.width / TICKS
                onDrawBehind {
                    drawRect(CahierColors.Fiche)
                    drawRect(CahierColors.Surligneur, Offset.Zero, Size(size.width * f, size.height))
                    for (i in 1 until TICKS) {
                        val x = i * step
                        val h = if (i % MAJOR == 0) big else small
                        drawLine(CahierColors.Encre, Offset(x, 0f), Offset(x, h), ink / 2)
                    }
                    drawRect(CahierColors.Encre, Offset(ink / 2, ink / 2), Size(size.width - ink, size.height - ink), style = Stroke(ink))
                }
            },
    )
}

private val HEIGHT = 16.dp
private val INK = 1.5.dp
private const val TICKS = 20
private const val MAJOR = 5
private const val SMALL_TICK = 0.3f
private const val BIG_TICK = 0.55f
