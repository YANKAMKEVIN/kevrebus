package dev.kevin.kevrebus.ui.cahier

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.kevin.kevrebus.ui.theme.CahierColors
import dev.kevin.kevrebus.ui.theme.RebusTheme
import dev.kevin.kevrebus.ui.theme.Spacing

/** Une ligne de l'étiquette : son intitulé imprimé (« Nom ») et ce qu'on y a écrit à la main. */
class LigneEtiquette(
    val label: String,
    val value: String,
)

/**
 * L'étiquette collée sur la couverture du cahier, qui porte le titre du jeu : un cadre aux coins creusés
 * tracé deux fois à l'encre, la matière écrite en grand à la plume, puis les lignes pointillées « Nom »
 * et « Classe » remplies à la main. [pen] se pose au bout du titre (la plume qui écrit).
 */
@Composable
fun EtiquetteCahier(
    subjectLabel: String,
    title: String,
    lines: List<LigneEtiquette>,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
    pen: @Composable () -> Unit = {},
) {
    Column(
        modifier
            .padding(end = SHADOW, bottom = SHADOW)
            .etiquetteCahier()
            .padding(horizontal = Spacing.xl, vertical = if (compact) Spacing.s else Spacing.m),
        verticalArrangement = Arrangement.spacedBy(if (compact) Spacing.xxs else Spacing.xs),
    ) {
        Text(subjectLabel, style = RebusTheme.type.label)
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text(
                title,
                style = (if (compact) RebusTheme.type.title else RebusTheme.type.display).copy(color = CahierColors.Encre),
                textAlign = TextAlign.Center,
                modifier = Modifier.semantics { heading() }.padding(bottom = Spacing.xs).souligne(double = true),
            )
            Box(Modifier.align(Alignment.BottomEnd)) { pen() }
        }
        lines.forEach { Ligne(it) }
    }
}

/** « Nom : Baba Hou » sur sa ligne pointillée. */
@Composable
private fun Ligne(line: LigneEtiquette) {
    Row(
        Modifier.fillMaxWidth().pointilles(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(Spacing.s),
    ) {
        Text("${line.label} :", style = RebusTheme.type.label, modifier = Modifier.padding(top = LABEL_DROP))
        Text(line.value, style = RebusTheme.type.heading, maxLines = 2, modifier = Modifier.weight(1f, fill = false))
    }
}

private fun Modifier.pointilles(): Modifier =
    drawBehind {
        val w = DOT.toPx()
        val y = size.height - w
        val dots = PathEffect.dashPathEffect(floatArrayOf(w, w * 2))
        drawLine(CahierColors.EncreClaire, Offset(0f, y), Offset(size.width, y), w, pathEffect = dots)
    }

/** Le papier de l'étiquette, son ombre en aplat et son double cadre aux coins creusés. */
private fun Modifier.etiquetteCahier(): Modifier =
    drawWithCache {
        val notch = NOTCH.toPx()
        val shadow = SHADOW.toPx()
        val outer = etiquettePath(size, notch)
        val inner = etiquettePath(size, notch, inset = FRAME_GAP.toPx())
        val thick = Stroke(FRAME.toPx())
        val thin = Stroke(FRAME.toPx() / 2)
        onDrawBehind {
            translate(shadow, shadow) { drawPath(outer, CahierColors.Ombre) }
            drawPath(outer, CahierColors.Fiche)
            drawPath(outer, CahierColors.Encre, style = thick)
            drawPath(inner, CahierColors.Encre, style = thin)
        }
    }

private val NOTCH = 18.dp
private val FRAME = 3.dp
private val FRAME_GAP = 7.dp
private val SHADOW = 6.dp
private val DOT = 1.5.dp

/** Abaisse l'intitulé imprimé sur la ligne d'écriture de la première ligne manuscrite. */
private val LABEL_DROP = 9.dp
