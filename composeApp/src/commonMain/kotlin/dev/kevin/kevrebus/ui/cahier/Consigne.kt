package dev.kevin.kevrebus.ui.cahier

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.kevin.kevrebus.ui.theme.CahierColors
import dev.kevin.kevrebus.ui.theme.Dimens
import dev.kevin.kevrebus.ui.theme.RebusTheme
import dev.kevin.kevrebus.ui.theme.Spacing
import dev.kevin.kit.ui.skin.NoticeTone

/**
 * La consigne, écrite à même la page (plus de bulle) : à l'encre violette quand elle explique, à l'encre
 * rouge du maître quand elle conseille ou corrige, avec un trait rouge dans la marge. Le papier est
 * éclairci sous le texte pour que les lignes Seyès ne gênent pas la lecture.
 */
@Composable
fun Consigne(
    text: String,
    tone: NoticeTone,
    icon: ImageVector?,
    modifier: Modifier = Modifier,
    maxLines: Int = MAX_LINES,
) {
    val ink = inkOf(tone)
    Row(
        modifier
            .drawBehind {
                drawRect(CahierColors.Papier.copy(alpha = WASH))
                val w = BAR.toPx()
                drawLine(ink, Offset(w / 2, 0f), Offset(w / 2, size.height), w)
            }.padding(start = BAR + Spacing.s, end = Spacing.s, top = Spacing.xxs, bottom = Spacing.xxs),
        horizontalArrangement = Arrangement.spacedBy(Spacing.s),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        icon?.let { Icon(it, contentDescription = null, tint = ink, modifier = Modifier.size(Dimens.icon)) }
        Text(
            text,
            style = RebusTheme.type.bodyStrong.copy(color = ink),
            maxLines = maxLines,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/** L'encre d'une consigne : violette pour expliquer, rouge pour conseiller ou mettre en garde. */
fun inkOf(tone: NoticeTone): Color = if (tone == NoticeTone.INFO) CahierColors.Encre else CahierColors.Rouge

private val BAR = 3.dp
private const val WASH = 0.88f
private const val MAX_LINES = 3
