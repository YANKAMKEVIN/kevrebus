package dev.kevin.kevrebus.ui.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.min
import dev.kevin.kevrebus.domain.campaign.Campaign
import dev.kevin.kevrebus.domain.model.Rebus
import dev.kevin.kevrebus.domain.model.RebusKind
import dev.kevin.kevrebus.game.GameEvent
import dev.kevin.kevrebus.game.GameMode
import dev.kevin.kevrebus.game.Overlay
import dev.kevin.kevrebus.resources.Res
import dev.kevin.kevrebus.resources.chest_in
import dev.kevin.kevrebus.resources.game_level
import dev.kevin.kevrebus.resources.grade_1
import dev.kevin.kevrebus.resources.grade_2
import dev.kevin.kevrebus.resources.grade_3
import dev.kevin.kevrebus.resources.pause_home
import dev.kevin.kevrebus.resources.stars
import dev.kevin.kevrebus.resources.streak
import dev.kevin.kevrebus.resources.win_chest_open
import dev.kevin.kevrebus.resources.win_continue
import dev.kevin.kevrebus.resources.win_meaning
import dev.kevin.kevrebus.resources.win_origin
import dev.kevin.kevrebus.resources.win_praise_1
import dev.kevin.kevrebus.resources.win_praise_2
import dev.kevin.kevrebus.resources.win_praise_3
import dev.kevin.kevrebus.resources.win_unlock
import dev.kevin.kevrebus.ui.cahier.Tampon
import dev.kevin.kevrebus.ui.cahier.TamponEtoile
import dev.kevin.kevrebus.ui.cahier.souligne
import dev.kevin.kevrebus.ui.components.AppButton
import dev.kevin.kevrebus.ui.components.ButtonStyle
import dev.kevin.kevrebus.ui.components.LocalAnimated
import dev.kevin.kevrebus.ui.components.MAX_STARS
import dev.kevin.kevrebus.ui.components.Mascot
import dev.kevin.kevrebus.ui.components.Mood
import dev.kevin.kevrebus.ui.components.Panel
import dev.kevin.kevrebus.ui.components.ProgressPill
import dev.kevin.kevrebus.ui.components.isLowLandscape
import dev.kevin.kevrebus.ui.text.label
import dev.kevin.kevrebus.ui.text.meaningOf
import dev.kevin.kevrebus.ui.text.originOf
import dev.kevin.kevrebus.ui.text.victoryTitle
import dev.kevin.kevrebus.ui.text.worldName
import dev.kevin.kevrebus.ui.theme.CahierColors
import dev.kevin.kevrebus.ui.theme.Dimens
import dev.kevin.kevrebus.ui.theme.RebusTheme
import dev.kevin.kevrebus.ui.theme.Spacing
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource

/**
 * Victoire : la copie rendue corrigée. Le bouton « niveau suivant » est là tout de suite, sous le pouce :
 * la fête (l'appréciation du maître à l'encre rouge, Baba Hou, les étoiles tamponnées une à une, la
 * mention, les confettis) se joue autour sans jamais faire attendre. Puis le
 * proverbe trouvé, son sens et son origine : c'est la vraie récompense.
 */
@Composable
fun WinOverlay(
    overlay: Overlay.Won,
    mode: GameMode,
    rebus: Rebus,
    onEvent: (GameEvent) -> Unit,
    onStar: (Int) -> Unit,
    onChest: () -> Unit,
) {
    val animated = LocalAnimated.current
    var shown by remember { mutableIntStateOf(if (animated) 0 else overlay.stars) }
    LaunchedEffect(Unit) {
        if (animated) {
            repeat(overlay.stars) { i ->
                delay(STAGGER_MS)
                shown = i + 1
                onStar(i)
            }
            delay(STAGGER_MS)
        }
        if (overlay.chest >= 0) onChest()
    }
    Scrim(Modifier.testTag("victoire")) {
        if (animated) Confetti(Modifier.fillMaxSize())
        BoxWithConstraints(Modifier.fillMaxSize()) {
            val screen = maxHeight
            if (isLowLandscape(maxWidth, maxHeight)) {
                // Téléphone couché : la copie corrigée à gauche, les boutons à droite, sous le pouce.
                Row(Modifier.fillMaxSize().padding(Spacing.m), verticalAlignment = Alignment.CenterVertically) {
                    Copy(overlay, rebus, shown, screen, Modifier.weight(1f).fillMaxHeight())
                    WinButtons(mode, onEvent, Modifier.weight(1f))
                }
                return@BoxWithConstraints
            }
            val buttonTop = screen * BUTTON_AT
            Copy(
                overlay,
                rebus,
                shown,
                screen,
                Modifier
                    .fillMaxWidth()
                    .height(buttonTop)
                    .padding(horizontal = Spacing.l)
                    .padding(top = Spacing.l, bottom = Spacing.s),
            )
            WinButtons(mode, onEvent, Modifier.align(Alignment.TopCenter).offset(y = buttonTop))
        }
    }
}

/** La copie corrigée : l'appréciation, les tampons, la réponse et son sens, puis ce que la victoire rapporte. */
@Composable
private fun Copy(
    overlay: Overlay.Won,
    rebus: Rebus,
    shown: Int,
    screen: Dp,
    modifier: Modifier,
) {
    Column(
        modifier.verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.m, Alignment.CenterVertically),
    ) {
        val proverb = rebus.kind == RebusKind.PROVERB
        Panel(Modifier.widthIn(max = Dimens.contentMaxWidth).fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Spacing.s)) {
                val owl = if (proverb) Dimens.mascotTiny else Dimens.mascotSmall
                Mascot(Mood.CHEER, Modifier.size(min(owl, screen * MASCOT_SHARE)))
                // L'appréciation du maître, à l'encre rouge, soulignée à la règle.
                Text(
                    stringResource(victoryTitle(overlay.title)),
                    style = RebusTheme.type.title.copy(color = CahierColors.Rouge),
                    modifier = Modifier.semantics { heading() }.padding(bottom = Spacing.xs).souligne(),
                )
            }
            Stars(overlay.stars, shown)
            Column(Modifier.fillMaxWidth().testTag("sens"), verticalArrangement = Arrangement.spacedBy(Spacing.s)) { Saying(rebus) }
        }
        Panel(Modifier.widthIn(max = Dimens.menuMaxWidth).fillMaxWidth()) { Rewards(overlay) }
    }
}

/** Sous le pouce : le niveau suivant, et (sur le chemin) le retour à l'accueil. */
@Composable
private fun WinButtons(
    mode: GameMode,
    onEvent: (GameEvent) -> Unit,
    modifier: Modifier,
) {
    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.s),
    ) {
        AppButton(
            when (mode) {
                is GameMode.Route -> stringResource(Res.string.game_level, mode.number + 1)
                is GameMode.Daily -> stringResource(Res.string.win_continue)
            },
            { onEvent(GameEvent.NextClicked) },
            Modifier.widthIn(min = Dimens.buttonMinWidth).testTag("suivant"),
            ButtonStyle.PRIMARY,
        )
        if (mode is GameMode.Route) {
            AppButton(
                stringResource(Res.string.pause_home),
                { onEvent(GameEvent.HomeClicked) },
                Modifier.testTag("victoire-accueil"),
                ButtonStyle.SECONDARY,
                small = true,
            )
        }
    }
}

/** La réponse trouvée et, pour un proverbe, ce qu'il veut dire et d'où il vient. */
@Composable
private fun Saying(rebus: Rebus) {
    Text(
        if (rebus.kind == RebusKind.PROVERB) "« ${rebus.answer} »" else rebus.answer,
        style = RebusTheme.type.heading,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth(),
    )
    if (rebus.kind == RebusKind.PROVERB) {
        Text(stringResource(Res.string.win_meaning), style = RebusTheme.type.label)
        Text(meaningOf(rebus), style = RebusTheme.type.body)
        Text(stringResource(Res.string.win_origin), style = RebusTheme.type.label)
        Text(originOf(rebus), style = RebusTheme.type.body)
    }
}

/**
 * Les étoiles : un coup de tampon rouge par étoile gagnée, l'un après l'autre ; les autres restent en
 * pointillé. Quand la dernière est posée, le maître tamponne sa mention (« Bien », « Très bien »).
 */
@Composable
private fun Stars(
    earned: Int,
    shown: Int,
) {
    val label = pluralStringResource(Res.plurals.stars, earned, earned)
    Row(
        Modifier.fillMaxWidth().clearAndSetSemantics { contentDescription = label },
        horizontalArrangement = Arrangement.spacedBy(Spacing.s),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        repeat(MAX_STARS) { i -> TamponEtoile(lit = i < shown, diameter = Dimens.stampStar) }
        Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
            Tampon(stringResource(grade(earned)), landed = shown >= earned)
        }
    }
}

/** La mention du maître selon les étoiles : « Assez bien », « Bien », « Très bien ». */
private fun grade(stars: Int): StringResource =
    when (stars) {
        MAX_STARS -> Res.string.grade_3
        2 -> Res.string.grade_2
        else -> Res.string.grade_1
    }

/** Ce que la victoire rapporte : la phrase sur la performance, puis la prochaine récompense, toujours visible. */
@Composable
private fun Rewards(overlay: Overlay.Won) {
    Text(
        stringResource(
            when (overlay.stars) {
                MAX_STARS -> Res.string.win_praise_3
                2 -> Res.string.win_praise_2
                else -> Res.string.win_praise_1
            },
        ),
        style = RebusTheme.type.bodyStrong,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth(),
    )
    when {
        overlay.chest >= 0 ->
            Text(
                stringResource(Res.string.win_chest_open, stringResource(worldName(overlay.chest / 2))),
                style = RebusTheme.type.body,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().testTag("coffre"),
            )
        overlay.toChest > 0 -> {
            ProgressPill((Campaign.CHEST - overlay.toChest) / Campaign.CHEST.toFloat(), Modifier.fillMaxWidth())
            Text(
                pluralStringResource(Res.plurals.chest_in, overlay.toChest, overlay.toChest),
                style = RebusTheme.type.label,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
    overlay.unlocks?.let {
        Text(
            stringResource(Res.string.win_unlock, stringResource(it.label)),
            style = RebusTheme.type.body,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
        )
    }
    if (overlay.streak > 0) {
        Text(
            pluralStringResource(Res.plurals.streak, overlay.streak, overlay.streak),
            style = RebusTheme.type.body,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

private const val STAGGER_MS = 300L
private const val BUTTON_AT = 0.72f
private const val MASCOT_SHARE = 0.12f
