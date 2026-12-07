package dev.kevin.kevrebus.ui.cahier

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import dev.kevin.kevrebus.ui.theme.CahierColors
import dev.kevin.kevrebus.ui.theme.Spacing

/**
 * La fiche : une feuille blanche collée sur la page du cahier, avec son ombre en aplat (sans flou),
 * un fin bord bleu et sa propre marge rouge. Elle porte les textes hors du plateau (fenêtres, carnet).
 */
@Composable
fun Fiche(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier
            .padding(end = SHADOW, bottom = SHADOW)
            .fiche()
            .padding(start = Spacing.l + MARGIN_AT, end = Spacing.l, top = Spacing.l, bottom = Spacing.l),
        verticalArrangement = Arrangement.spacedBy(Spacing.s),
        content = content,
    )
}

/** Dessine la feuille derrière son contenu : l'ombre décalée, le papier, le bord et la marge. */
fun Modifier.fiche(margin: Boolean = true): Modifier =
    drawWithCache {
        val shadow = SHADOW.toPx()
        val hair = HAIR.toPx()
        val marginX = MARGIN_AT.toPx()
        onDrawBehind {
            drawRect(CahierColors.Ombre, Offset(shadow, shadow), size)
            drawRect(CahierColors.Fiche, Offset.Zero, size)
            drawRect(CahierColors.Seyes, Offset(hair / 2, hair / 2), Size(size.width - hair, size.height - hair), style = Stroke(hair))
            if (margin) {
                drawLine(CahierColors.Rouge.copy(alpha = MARGIN_ALPHA), Offset(marginX, 0f), Offset(marginX, size.height), hair * 2)
            }
        }
    }

private val SHADOW = 5.dp
private val HAIR = 1.dp
private val MARGIN_AT = 10.dp
private const val MARGIN_ALPHA = 0.7f
