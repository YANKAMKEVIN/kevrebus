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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import dev.kevin.kevrebus.ui.cahier.Outil
import dev.kevin.kevrebus.ui.cahier.OutilTrousse
import dev.kevin.kevrebus.ui.cahier.souligne
import dev.kevin.kevrebus.ui.components.IconButton
import dev.kevin.kevrebus.ui.components.LocalUiFeedback
import dev.kevin.kevrebus.ui.components.RebusIcons
import dev.kevin.kevrebus.ui.components.pulse
import dev.kevin.kevrebus.ui.text.worldName
import dev.kevin.kevrebus.ui.theme.CahierColors
import dev.kevin.kevrebus.ui.theme.Dimens
import dev.kevin.kevrebus.ui.theme.RebusTheme
import dev.kevin.kevrebus.ui.theme.Spacing
import org.jetbrains.compose.resources.stringResource

/** Barre du haut : la case pause dans la marge, le niveau souligné à la règle et le monde au centre. */
@Composable
fun GameTopBar(
    state: GameUiState,
    onEvent: (GameEvent) -> Unit,
) {
    Box(Modifier.fillMaxWidth().height(Dimens.topBar).padding(horizontal = Spacing.m)) {
        IconButton(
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
                        modifier = Modifier.semantics { heading() }.souligne(),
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
                        modifier = Modifier.semantics { heading() }.souligne(),
                    )
            }
        }
    }
}

/**
 * Les trois outils, sortis de la trousse : la gomme annule la dernière tuile, le crayon donne l'indice (il
 * coûte une étoile), l'éponge vide les cases.
 */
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
            Outil.GOMME,
            stringResource(Res.string.tool_undo),
            "annuler",
            enabled = state.canUndo && playing,
        ) { onEvent(GameEvent.UndoClicked) }
        Tool(
            Outil.CRAYON,
            stringResource(Res.string.tool_hint),
            "indice",
            enabled = playing,
            urgent = playing && state.lesson == Lesson.HINT && state.hint == null,
        ) { onEvent(GameEvent.HintClicked) }
        Tool(
            Outil.EPONGE,
            stringResource(Res.string.tool_restart),
            "recommencer",
            enabled =
                playing && state.game.placed.any { it != null },
        ) {
            onEvent(GameEvent.RestartClicked)
        }
    }
}

/** Un outil : l'objet de la trousse et son nom dessous. [urgent] le fait gigoter (leçon de l'indice). */
@Composable
private fun Tool(
    outil: Outil,
    label: String,
    tag: String,
    enabled: Boolean,
    urgent: Boolean = false,
    onClick: () -> Unit,
) {
    val feedback = LocalUiFeedback.current
    val beat = pulse(urgent)
    Column(
        Modifier.widthIn(min = Dimens.toolWidth),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.xxs),
    ) {
        OutilTrousse(
            outil = outil,
            label = label,
            enabled = enabled,
            wiggle = beat,
            onClick = {
                feedback()
                onClick()
            },
            modifier = Modifier.testTag(tag),
        )
        Text(
            label,
            style = RebusTheme.type.label.copy(color = toolInk(enabled, urgent)),
            modifier = Modifier.clearAndSetSemantics {}.then(if (urgent) Modifier.souligne() else Modifier),
        )
    }
}

/** Le nom d'un outil : rouge quand la leçon le désigne, violet s'il sert, pâli sinon. */
private fun toolInk(
    enabled: Boolean,
    urgent: Boolean,
) = when {
    urgent -> CahierColors.Rouge
    enabled -> CahierColors.Encre
    else -> CahierColors.EncreClaire
}
