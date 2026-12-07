package dev.kevin.kevrebus.ui.game

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import dev.kevin.kevrebus.game.GameEvent
import dev.kevin.kevrebus.game.Overlay
import dev.kevin.kevrebus.resources.Res
import dev.kevin.kevrebus.resources.lost_retry
import dev.kevin.kevrebus.resources.lost_text
import dev.kevin.kevrebus.resources.lost_title
import dev.kevin.kevrebus.resources.lost_undo
import dev.kevin.kevrebus.resources.pause_home
import dev.kevin.kevrebus.resources.pause_restart
import dev.kevin.kevrebus.resources.pause_resume
import dev.kevin.kevrebus.resources.pause_saved
import dev.kevin.kevrebus.resources.pause_title
import dev.kevin.kevrebus.ui.cahier.souligne
import dev.kevin.kevrebus.ui.components.AppButton
import dev.kevin.kevrebus.ui.components.ButtonStyle
import dev.kevin.kevrebus.ui.components.Mascot
import dev.kevin.kevrebus.ui.components.Mood
import dev.kevin.kevrebus.ui.components.Panel
import dev.kevin.kevrebus.ui.theme.CahierColors
import dev.kevin.kevrebus.ui.theme.Dimens
import dev.kevin.kevrebus.ui.theme.RebusTheme
import dev.kevin.kevrebus.ui.theme.Spacing
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource

/** Voile violet nuit qui arrête les touchers : le plateau reste visible dessous, à sa place. */
@Composable
fun Scrim(
    modifier: Modifier = Modifier,
    onDismiss: (() -> Unit)? = null,
    color: Color = CahierColors.Voile,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier
            .fillMaxSize()
            .background(color)
            .pointerInput(onDismiss) { detectTapGestures { onDismiss?.invoke() } },
        content = content,
    )
}

/** Pause : reprendre est le geste évident ; toucher à côté reprend aussi. */
@Composable
fun PauseSheet(onEvent: (GameEvent) -> Unit) {
    Scrim(Modifier.testTag("pause-fenetre"), onDismiss = { onEvent(GameEvent.ResumeClicked) }) {
        Panel(
            Modifier
                .align(Alignment.Center)
                .padding(Spacing.xl)
                .widthIn(max = Dimens.menuMaxWidth)
                .fillMaxWidth(),
        ) {
            Text(
                stringResource(Res.string.pause_title),
                style = RebusTheme.type.title,
                textAlign = TextAlign.Center,
                modifier = Modifier.align(Alignment.CenterHorizontally).titre(double = true),
            )
            Text(
                stringResource(Res.string.pause_saved),
                style = RebusTheme.type.body,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(bottom = Spacing.s),
            )
            AppButton(
                stringResource(Res.string.pause_resume),
                { onEvent(GameEvent.ResumeClicked) },
                Modifier.fillMaxWidth().testTag("reprendre"),
                ButtonStyle.PRIMARY,
            )
            AppButton(
                stringResource(Res.string.pause_restart),
                { onEvent(GameEvent.RestartClicked) },
                Modifier.fillMaxWidth(),
                small = true,
            )
            AppButton(
                stringResource(Res.string.pause_home),
                { onEvent(GameEvent.HomeClicked) },
                Modifier.fillMaxWidth().testTag("accueil"),
                small = true,
            )
        }
    }
}

/**
 * Réponse fausse : l'appréciation du maître à l'encre rouge, courte, expliquée, sans punition.
 * Le voile reste léger pour qu'on voie les morceaux
 * barrés d'une croix ; « Réessayer » vide seulement ces morceaux, on garde le reste.
 */
@Composable
fun LostOverlay(
    overlay: Overlay.Lost,
    canUndo: Boolean,
    onEvent: (GameEvent) -> Unit,
) {
    Scrim(Modifier.testTag("echec"), color = CahierColors.Voile.copy(alpha = LIGHT_SCRIM)) {
        Column(
            Modifier
                .align(Alignment.BottomCenter)
                .padding(Spacing.l)
                .widthIn(max = Dimens.contentMaxWidth),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Mascot(Mood.SAD, Modifier.size(Dimens.mascotSmall))
            Panel(Modifier.fillMaxWidth()) {
                // L'appréciation du maître, à l'encre rouge : courte, jamais punitive.
                Text(
                    stringResource(Res.string.lost_title),
                    style = RebusTheme.type.title.copy(color = CahierColors.Rouge),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.align(Alignment.CenterHorizontally).titre(double = false),
                )
                Text(
                    pluralStringResource(Res.plurals.lost_text, overlay.parts.size, overlay.parts.size),
                    style = RebusTheme.type.body,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(bottom = Spacing.s),
                )
                Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(Spacing.s)) {
                    AppButton(
                        stringResource(Res.string.lost_retry),
                        { onEvent(GameEvent.RetryClicked) },
                        Modifier.fillMaxWidth().testTag("rejouer"),
                        ButtonStyle.PRIMARY,
                    )
                    if (canUndo) {
                        AppButton(
                            stringResource(Res.string.lost_undo),
                            { onEvent(GameEvent.UndoClicked) },
                            Modifier.fillMaxWidth().testTag("annuler-dernier"),
                            ButtonStyle.SECONDARY,
                            small = true,
                        )
                    }
                }
            }
        }
    }
}

/** Un titre de fenêtre : un intitulé pour le lecteur d'écran, souligné à la règle. */
private fun Modifier.titre(double: Boolean): Modifier = semantics { heading() }.padding(bottom = Spacing.xs).souligne(double = double)

private const val LIGHT_SCRIM = 0.3f
