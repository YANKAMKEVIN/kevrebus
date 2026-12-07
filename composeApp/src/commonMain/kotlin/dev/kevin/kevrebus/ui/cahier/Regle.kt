package dev.kevin.kevrebus.ui.cahier

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.kevin.kevrebus.ui.theme.CahierColors

/**
 * Souligné à la règle, au stylo rouge, comme les intitulés d'une leçon : un trait net sous le texte,
 * doublé si [double] (le titre d'une page).
 */
fun Modifier.souligne(
    double: Boolean = false,
    color: Color = CahierColors.Rouge,
): Modifier =
    drawBehind {
        val w = STROKE.toPx()
        val y = size.height - w
        drawLine(color, Offset(0f, y), Offset(size.width, y), w)
        if (double) {
            val y2 = y - GAP.toPx()
            drawLine(color, Offset(0f, y2), Offset(size.width, y2), w)
        }
    }

private val STROKE = 2.dp
private val GAP = 4.dp
