package dev.kevin.kevrebus.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import dev.kevin.kevrebus.ui.cahier.MARGIN
import dev.kevin.kevrebus.ui.cahier.souligne
import dev.kevin.kevrebus.ui.theme.Dimens
import dev.kevin.kevrebus.ui.theme.RebusTheme
import dev.kevin.kevrebus.ui.theme.Spacing
import dev.kevin.kit.ui.skin.LocalGameSkin

/** Fond de tous les écrans (la page du cahier), contenu dans la zone sûre. */
@Composable
fun ScreenBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) = LocalGameSkin.current.Backdrop(modifier, content)

/** Le support des textes hors du plateau (une fiche collée sur la page). */
@Composable
fun Panel(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) = LocalGameSkin.current.Panel(modifier, content)

/**
 * Écran secondaire (réglages, carnet) : la case retour dans la marge, le titre souligné deux fois à la
 * règle comme celui d'une leçon, puis le contenu de largeur bornée.
 */
@Composable
fun MenuScaffold(
    title: String,
    backLabel: String,
    onBack: () -> Unit,
    tag: String,
    content: @Composable ColumnScope.() -> Unit,
) {
    ScreenBackground(Modifier.testTag(tag)) {
        Column(Modifier.fillMaxSize().padding(end = Spacing.l)) {
            Row(
                Modifier.fillMaxWidth().height(Dimens.topBar + Spacing.s).padding(top = Spacing.s),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(RebusIcons.Back, backLabel, onBack, Modifier.padding(horizontal = MARGIN_BUTTON).testTag("retour"))
                Text(
                    title,
                    style = RebusTheme.type.title,
                    maxLines = 1,
                    modifier =
                        Modifier
                            .padding(start = Spacing.m)
                            .semantics { heading() }
                            .padding(bottom = Spacing.xs)
                            .souligne(double = true),
                )
            }
            Column(
                Modifier
                    .padding(start = MARGIN + Spacing.m, top = Spacing.s)
                    .widthIn(max = Dimens.contentMaxWidth)
                    .fillMaxWidth()
                    .align(Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(Spacing.m),
                content = content,
            )
        }
    }
}

/** Jauge de progression (vers le prochain coffre), dessinée par l'habillage. */
@Composable
fun ProgressPill(
    fraction: Float,
    modifier: Modifier = Modifier,
) = LocalGameSkin.current.Gauge(fraction, modifier)

const val MAX_STARS = 3

/** La case retour tient dans la marge rouge : 48 dp, à peine décalée vers la page. */
private val MARGIN_BUTTON = Spacing.xxs
