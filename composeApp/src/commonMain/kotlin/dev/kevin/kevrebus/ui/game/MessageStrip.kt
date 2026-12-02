package dev.kevin.kevrebus.ui.game

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import dev.kevin.kevrebus.domain.campaign.Lesson
import dev.kevin.kevrebus.domain.model.RebusKind
import dev.kevin.kevrebus.domain.session.Hint
import dev.kevin.kevrebus.game.GameEvent
import dev.kevin.kevrebus.game.GameMode
import dev.kevin.kevrebus.game.GameUiState
import dev.kevin.kevrebus.resources.Res
import dev.kevin.kevrebus.resources.game_proverb
import dev.kevin.kevrebus.resources.game_word
import dev.kevin.kevrebus.resources.hint_reveal
import dev.kevin.kevrebus.resources.lesson_fix
import dev.kevin.kevrebus.resources.lesson_hint
import dev.kevin.kevrebus.resources.lesson_sounds
import dev.kevin.kevrebus.resources.lesson_tap
import dev.kevin.kevrebus.resources.upcoming
import dev.kevin.kevrebus.ui.components.Mascot
import dev.kevin.kevrebus.ui.components.Mood
import dev.kevin.kevrebus.ui.text.hintText
import dev.kevin.kevrebus.ui.text.label
import dev.kevin.kevrebus.ui.theme.Dimens
import dev.kevin.kevrebus.ui.theme.RebusColors
import dev.kevin.kevrebus.ui.theme.RebusTheme
import dev.kevin.kevrebus.ui.theme.Spacing
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

private enum class Tone(
    val border: Color,
    val mood: Mood,
) {
    INFO(RebusColors.CreamLine, Mood.HAPPY),
    ADVICE(RebusColors.Gold, Mood.THINK),
}

private class Message(
    val text: String,
    val tone: Tone,
)

/**
 * Bandeau de Baba Hou, de hauteur fixe : une seule phrase à la fois, la plus utile sur le moment
 * (l'indice demandé, la leçon du niveau, la nouveauté qui approche, sinon la consigne). Toucher un
 * indice le referme.
 */
@Composable
fun MessageStrip(
    state: GameUiState,
    onEvent: (GameEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val message = messageFor(state)
    Box(
        modifier.fillMaxWidth().height(Dimens.messageStrip).padding(horizontal = Spacing.m, vertical = Spacing.xxs),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            Modifier
                .clip(RoundedCornerShape(Dimens.cardRadius))
                .background(RebusColors.Paper)
                .border(Dimens.border, message.tone.border, RoundedCornerShape(Dimens.cardRadius))
                .then(if (state.hint != null) Modifier.clickable { onEvent(GameEvent.HintDismissed) } else Modifier)
                .padding(horizontal = Spacing.s, vertical = Spacing.xxs)
                .testTag("conseil")
                .semantics { liveRegion = LiveRegionMode.Polite },
            horizontalArrangement = Arrangement.spacedBy(Spacing.s),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Mascot(message.tone.mood, Modifier.size(Dimens.mascotTiny))
            Text(
                message.text,
                style = RebusTheme.type.bodyStrong,
                maxLines = MAX_LINES,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun messageFor(state: GameUiState): Message {
    val hint = state.hint
    val lesson = state.lesson
    val upcoming = state.upcoming
    return when {
        hint is Hint.Explain -> Message(hintText(hint), Tone.ADVICE)
        hint is Hint.Reveal -> Message(stringResource(Res.string.hint_reveal), Tone.ADVICE)
        lesson != null -> Message(stringResource(lesson.text), Tone.ADVICE)
        upcoming != null && upcoming.level - UPCOMING_NOTICE <= ((state.mode as? GameMode.Route)?.number ?: 0) ->
            Message(stringResource(Res.string.upcoming, upcoming.level, stringResource(upcoming.label)), Tone.INFO)
        state.game.rebus.kind == RebusKind.WORD -> Message(stringResource(Res.string.game_word), Tone.INFO)
        else -> Message(stringResource(Res.string.game_proverb), Tone.INFO)
    }
}

private val Lesson.text: StringResource
    get() =
        when (this) {
            Lesson.TAP -> Res.string.lesson_tap
            Lesson.SOUNDS -> Res.string.lesson_sounds
            Lesson.FIX -> Res.string.lesson_fix
            Lesson.HINT -> Res.string.lesson_hint
        }

private const val MAX_LINES = 3

/** La nouveauté s'annonce dans les cinq niveaux qui la précèdent. */
private const val UPCOMING_NOTICE = 5
