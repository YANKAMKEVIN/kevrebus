package dev.kevin.kevrebus.ui.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import dev.kevin.kevrebus.domain.campaign.Campaign
import dev.kevin.kevrebus.domain.campaign.Lesson
import dev.kevin.kevrebus.domain.model.Status
import dev.kevin.kevrebus.game.GameEvent
import dev.kevin.kevrebus.game.GameMode
import dev.kevin.kevrebus.game.GameUiState
import dev.kevin.kevrebus.game.Overlay
import dev.kevin.kevrebus.resources.Res
import dev.kevin.kevrebus.resources.game_beyond
import dev.kevin.kevrebus.resources.game_daily
import dev.kevin.kevrebus.resources.game_level
import dev.kevin.kevrebus.resources.game_pause
import dev.kevin.kevrebus.resources.tool_hint
import dev.kevin.kevrebus.resources.tool_restart
import dev.kevin.kevrebus.resources.tool_undo
import dev.kevin.kevrebus.ui.components.RebusIcons
import dev.kevin.kevrebus.ui.components.RoundIconButton
import dev.kevin.kevrebus.ui.components.pulse
import dev.kevin.kevrebus.ui.text.worldName
import dev.kevin.kevrebus.ui.theme.Dimens
import dev.kevin.kevrebus.ui.theme.RebusColors
import dev.kevin.kevrebus.ui.theme.RebusTheme
import dev.kevin.kevrebus.ui.theme.Spacing
import org.jetbrains.compose.resources.stringResource

/** Barre du haut : pause à gauche, niveau et monde au centre, étoiles possibles à droite. */
@Composable
fun GameTopBar(
    state: GameUiState,
    onEvent: (GameEvent) -> Unit,
) {
    Box(Modifier.fillMaxWidth().height(Dimens.topBar).padding(horizontal = Spacing.m)) {
        RoundIconButton(
            RebusIcons.Pause,
            stringResource(Res.string.game_pause),
            { onEvent(GameEvent.PauseClicked) },
            Modifier.align(Alignment.CenterStart).testTag("pause"),
        )
        Column(Modifier.align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally) {
            when (val mode = state.mode) {
                is GameMode.Route -> {
                    Text(
                        stringResource(Res.string.game_level, mode.number),
                        style = RebusTheme.type.heading,
                        modifier = Modifier.semantics { heading() },
                    )
                    Text(
                        if (mode.number > Campaign.LEVELS) {
                            stringResource(Res.string.game_beyond)
                        } else {
                            stringResource(worldName(Campaign.world(mode.number)))
                        },
                        style = RebusTheme.type.label,
                    )
                }
                is GameMode.Daily ->
                    Text(
                        stringResource(Res.string.game_daily),
                        style = RebusTheme.type.heading,
                        modifier = Modifier.semantics { heading() },
                    )
            }
        }
    }
}

/** Les trois outils : annuler la dernière tuile, l'indice (il coûte une étoile), vider les cases. */
@Composable
fun GameToolBar(
    state: GameUiState,
    onEvent: (GameEvent) -> Unit,
) {
    val playing = state.game.status == Status.PLAYING && state.overlay == Overlay.None
    Row(
        Modifier.fillMaxWidth().height(Dimens.toolBar).padding(horizontal = Spacing.l),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Tool(
            RebusIcons.Undo,
            stringResource(Res.string.tool_undo),
            "annuler",
            enabled = state.canUndo && playing,
        ) { onEvent(GameEvent.UndoClicked) }
        Tool(
            RebusIcons.Hint,
            stringResource(Res.string.tool_hint),
            "indice",
            enabled = playing,
            urgent = playing && state.lesson == Lesson.HINT && state.hint == null,
        ) { onEvent(GameEvent.HintClicked) }
        Tool(
            RebusIcons.Restart,
            stringResource(Res.string.tool_restart),
            "recommencer",
            enabled =
                playing && state.game.placed.any { it != null },
        ) {
            onEvent(GameEvent.RestartClicked)
        }
    }
}

/** Un outil : bouton rond et son nom dessous. [urgent] le fait battre en jaune (leçon de l'indice). */
@Composable
private fun Tool(
    icon: ImageVector,
    label: String,
    tag: String,
    enabled: Boolean,
    urgent: Boolean = false,
    onClick: () -> Unit,
) {
    val beat by pulse(urgent)
    Column(
        Modifier.widthIn(min = Dimens.toolWidth),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.xxs),
    ) {
        RoundIconButton(
            icon = icon,
            contentDescription = label,
            onClick = onClick,
            enabled = enabled,
            size = Dimens.toolButton,
            background = if (urgent) RebusColors.Gold else RebusColors.Paper,
            modifier =
                Modifier.testTag(tag).graphicsLayer {
                    scaleX = 1f + beat * URGENT_GROW
                    scaleY = 1f + beat * URGENT_GROW
                },
        )
        Text(
            label,
            style = RebusTheme.type.label.copy(color = if (enabled) RebusColors.Ink else RebusColors.InkSoft),
            modifier = Modifier.clearAndSetSemantics {},
        )
    }
}

private const val URGENT_GROW = 0.12f
