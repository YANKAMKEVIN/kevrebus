package dev.kevin.kevrebus.ui.cahier

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.kevin.kevrebus.ui.theme.CahierColors

/**
 * La réglure Seyès des cahiers d'écolier : un grand carreau de 8 mm (ici [SQUARE]) coupé de trois lignes
 * fines, les verticales du carreau, et la marge rouge à gauche. Tout est calculé une fois par taille
 * (`drawWithCache`) : l'image ne coûte rien quand rien ne bouge.
 */
fun Modifier.seyes(
    margin: Dp? = MARGIN,
    square: Dp = SQUARE,
): Modifier =
    drawWithCache {
        val step = square.toPx()
        val fine = step / FINE_LINES
        val thin = THIN.toPx()
        val bold = BOLD.toPx()
        val marginX = margin?.toPx()
        val fineColor = CahierColors.Seyes.copy(alpha = FINE_ALPHA)
        val boldColor = CahierColors.Seyes.copy(alpha = BOLD_ALPHA)
        val marginColor = CahierColors.Rouge.copy(alpha = MARGIN_ALPHA)
        val rows = (size.height / fine).toInt() + 1
        val columns = (size.width / step).toInt() + 1
        onDrawBehind {
            for (i in 1..rows) {
                val y = i * fine
                val major = i % FINE_LINES == 0
                drawLine(if (major) boldColor else fineColor, Offset(0f, y), Offset(size.width, y), if (major) bold else thin)
            }
            for (j in 1..columns) {
                val x = (marginX ?: 0f) + j * step
                if (x < size.width) drawLine(fineColor, Offset(x, 0f), Offset(x, size.height), thin)
            }
            if (marginX != null) {
                drawLine(marginColor, Offset(marginX, 0f), Offset(marginX, size.height), bold * 2)
            }
        }
    }

/** Le fond de tous les écrans : une page de cahier réglée, le contenu dans la zone sûre. */
@Composable
fun Seyes(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier
            .fillMaxSize()
            .background(CahierColors.Papier)
            .seyes()
            .safeDrawingPadding(),
        content = content,
    )
}

/** Largeur de la marge rouge : de quoi y loger un petit dessin ou une note du maître. */
val MARGIN = 44.dp
private val SQUARE = 32.dp
private const val FINE_LINES = 4
private val THIN = 0.75.dp
private val BOLD = 1.dp
private const val FINE_ALPHA = 0.32f
private const val BOLD_ALPHA = 0.7f
private const val MARGIN_ALPHA = 0.75f
