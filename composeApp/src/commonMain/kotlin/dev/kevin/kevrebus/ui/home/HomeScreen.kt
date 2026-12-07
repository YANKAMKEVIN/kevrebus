package dev.kevin.kevrebus.ui.home

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.min
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.kevin.kevrebus.domain.campaign.Campaign
import dev.kevin.kevrebus.presentation.home.HomeEvent
import dev.kevin.kevrebus.presentation.home.HomeUiState
import dev.kevin.kevrebus.presentation.home.HomeViewModel
import dev.kevin.kevrebus.resources.Res
import dev.kevin.kevrebus.resources.album_title
import dev.kevin.kevrebus.resources.app_title
import dev.kevin.kevrebus.resources.chest_in
import dev.kevin.kevrebus.resources.game_beyond
import dev.kevin.kevrebus.resources.game_daily
import dev.kevin.kevrebus.resources.game_level
import dev.kevin.kevrebus.resources.home_daily_done
import dev.kevin.kevrebus.resources.home_daily_locked
import dev.kevin.kevrebus.resources.home_daily_pitch
import dev.kevin.kevrebus.resources.home_play
import dev.kevin.kevrebus.resources.home_resume
import dev.kevin.kevrebus.resources.label_class
import dev.kevin.kevrebus.resources.label_name
import dev.kevin.kevrebus.resources.label_subject
import dev.kevin.kevrebus.resources.owl_name
import dev.kevin.kevrebus.resources.rebus_in_french
import dev.kevin.kevrebus.resources.settings_title
import dev.kevin.kevrebus.resources.stars
import dev.kevin.kevrebus.resources.streak
import dev.kevin.kevrebus.ui.cahier.EtiquetteCahier
import dev.kevin.kevrebus.ui.cahier.LigneEtiquette
import dev.kevin.kevrebus.ui.cahier.MARGIN
import dev.kevin.kevrebus.ui.cahier.Plume
import dev.kevin.kevrebus.ui.components.AppButton
import dev.kevin.kevrebus.ui.components.ButtonStyle
import dev.kevin.kevrebus.ui.components.IconButton
import dev.kevin.kevrebus.ui.components.Mascot
import dev.kevin.kevrebus.ui.components.Mood
import dev.kevin.kevrebus.ui.components.ProgressPill
import dev.kevin.kevrebus.ui.components.RebusIcons
import dev.kevin.kevrebus.ui.components.ScreenBackground
import dev.kevin.kevrebus.ui.components.isLowLandscape
import dev.kevin.kevrebus.ui.components.pulse
import dev.kevin.kevrebus.ui.text.worldName
import dev.kevin.kevrebus.ui.theme.CahierColors
import dev.kevin.kevrebus.ui.theme.Dimens
import dev.kevin.kevrebus.ui.theme.RebusTheme
import dev.kevin.kevrebus.ui.theme.Spacing
import dev.kevin.kit.i18n.AppLanguage
import dev.kevin.kit.ui.i18n.LocalAppLanguage
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeScreen(viewModel: HomeViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    HomeScreenContent(state, viewModel::onEvent)
}

/**
 * L'accueil : la couverture du cahier. L'étiquette « Matière, Nom, Classe » porte le titre et le monde en
 * cours, Baba Hou se tient dessous, la règle graduée compte les niveaux jusqu'au coffre. Un seul gros
 * bouton, l'étiquette « Écrire », sous le pouce ; le proverbe du jour vient en second. Téléphone couché :
 * la couverture à gauche, les boutons à droite.
 */
@Composable
fun HomeScreenContent(
    state: HomeUiState,
    onEvent: (HomeEvent) -> Unit,
) {
    ScreenBackground(Modifier.testTag("ecran-accueil")) {
        BoxWithConstraints(Modifier.fillMaxSize()) {
            val screen = maxHeight
            if (isLowLandscape(maxWidth, maxHeight)) {
                Column(Modifier.fillMaxSize()) {
                    TopRow(state, onEvent)
                    Row(
                        Modifier.weight(1f).fillMaxWidth().padding(start = MARGIN, end = Spacing.l),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Cover(state, Modifier.weight(1f), mascot = min(Dimens.mascotSmall, screen * MASCOT_SHARE), compact = true)
                        Actions(state, onEvent, Modifier.weight(1f))
                    }
                }
                return@BoxWithConstraints
            }
            val buttonTop = screen * BUTTON_AT
            Column(Modifier.fillMaxWidth().height(buttonTop), horizontalAlignment = Alignment.CenterHorizontally) {
                TopRow(state, onEvent)
                Cover(
                    state,
                    Modifier.weight(1f).fillMaxWidth().padding(start = MARGIN, end = Spacing.l),
                    mascot = min(Dimens.mascot, screen * MASCOT_SHARE),
                    compact = false,
                )
            }
            Actions(state, onEvent, Modifier.align(Alignment.TopCenter).offset(y = buttonTop).padding(start = MARGIN, end = Spacing.l))
        }
    }
}

/** La couverture : l'étiquette du cahier, Baba Hou, et la règle jusqu'au coffre. */
@Composable
private fun Cover(
    state: HomeUiState,
    modifier: Modifier,
    mascot: Dp,
    compact: Boolean,
) {
    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(if (compact) Spacing.xs else Spacing.m, Alignment.CenterVertically),
    ) {
        val beyond = state.level > Campaign.LEVELS
        EtiquetteCahier(
            subjectLabel = stringResource(Res.string.label_subject),
            title = stringResource(Res.string.app_title),
            lines =
                listOf(
                    LigneEtiquette(stringResource(Res.string.label_name), stringResource(Res.string.owl_name)),
                    LigneEtiquette(
                        stringResource(Res.string.label_class),
                        stringResource(if (beyond) Res.string.game_beyond else worldName(state.world)),
                    ),
                ),
            modifier = Modifier.widthIn(max = Dimens.menuMaxWidth).fillMaxWidth(),
            compact = compact,
            pen = { Plume(Modifier.offset(x = Spacing.l, y = -Spacing.xs)) },
        )
        if (LocalAppLanguage.current != AppLanguage.FRENCH) {
            // Les rébus jouent sur les sons du français : on prévient qui joue dans une autre langue.
            Text(
                stringResource(Res.string.rebus_in_french),
                Modifier.testTag("rebus-en-francais"),
                style = RebusTheme.type.label,
                textAlign = TextAlign.Center,
            )
        }
        Row(
            Modifier.widthIn(max = Dimens.menuMaxWidth).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Spacing.m),
        ) {
            Mascot(Mood.HAPPY, Modifier.size(mascot))
            if (!beyond) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                    ProgressPill((Campaign.CHEST - state.toChest) / Campaign.CHEST.toFloat(), Modifier.fillMaxWidth())
                    Text(pluralStringResource(Res.plurals.chest_in, state.toChest, state.toChest), style = RebusTheme.type.label)
                }
            }
        }
    }
}

/** Sous le pouce : l'étiquette « Écrire » (le niveau en dessous), puis le proverbe du jour. */
@Composable
private fun Actions(
    state: HomeUiState,
    onEvent: (HomeEvent) -> Unit,
    modifier: Modifier,
) {
    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.m),
    ) {
        val beat by pulse(active = state.level == 1 && !state.inProgress)
        AppButton(
            stringResource(Res.string.home_play),
            { onEvent(HomeEvent.PlayClicked) },
            Modifier
                .widthIn(min = Dimens.buttonMinWidth)
                .testTag("jouer")
                .graphicsLayer {
                    scaleX = 1f + beat * PLAY_GROW
                    scaleY = 1f + beat * PLAY_GROW
                },
            ButtonStyle.PRIMARY,
            caption = stringResource(if (state.inProgress) Res.string.home_resume else Res.string.game_level, state.level),
        )
        Daily(state, onEvent)
    }
}

/** Les étoiles tamponnées à gauche ; carnet des proverbes et réglages, deux cases, à droite. */
@Composable
private fun TopRow(
    state: HomeUiState,
    onEvent: (HomeEvent) -> Unit,
) {
    val starsLabel = pluralStringResource(Res.plurals.stars, state.stars, state.stars)
    Row(
        Modifier.fillMaxWidth().height(Dimens.topBar).padding(start = MARGIN + Spacing.s, end = Spacing.m),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.s),
    ) {
        Row(
            Modifier
                .graphicsLayer { rotationZ = STAMP_TILT }
                .border(Dimens.border, CahierColors.Rouge, RoundedCornerShape(Spacing.xs))
                .padding(horizontal = Spacing.s)
                .clearAndSetSemantics { contentDescription = starsLabel },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
        ) {
            Icon(RebusIcons.Star, contentDescription = null, tint = CahierColors.Rouge, modifier = Modifier.size(Dimens.star))
            Text("${state.stars}", style = RebusTheme.type.number.copy(color = CahierColors.Rouge))
        }
        Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(Spacing.m, Alignment.End)) {
            IconButton(
                RebusIcons.Album,
                stringResource(Res.string.album_title),
                { onEvent(HomeEvent.AlbumClicked) },
                Modifier.testTag("carnet"),
            )
            IconButton(
                RebusIcons.Settings,
                stringResource(Res.string.settings_title),
                { onEvent(HomeEvent.SettingsClicked) },
                Modifier.testTag("reglages"),
            )
        }
    }
}

/** Le proverbe du jour : un par jour, qui fait grandir une série. Fermé tant que les règles s'apprennent. */
@Composable
private fun Daily(
    state: HomeUiState,
    onEvent: (HomeEvent) -> Unit,
) {
    if (!state.dailyOpen) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            Icon(RebusIcons.Lock, contentDescription = null, tint = CahierColors.EncreClaire, modifier = Modifier.size(Dimens.star))
            Text(stringResource(Res.string.home_daily_locked, HomeViewModel.DAILY_FROM + 1), style = RebusTheme.type.label)
        }
        return
    }
    AppButton(
        stringResource(if (state.dailyDone) Res.string.home_daily_done else Res.string.game_daily),
        { onEvent(HomeEvent.DailyClicked) },
        Modifier.widthIn(min = Dimens.buttonMinWidth).testTag("jour"),
        enabled = !state.dailyDone,
        small = true,
    )
    if (state.streak > 0) {
        Text(pluralStringResource(Res.plurals.streak, state.streak, state.streak), style = RebusTheme.type.label)
    } else {
        Text(stringResource(Res.string.home_daily_pitch), style = RebusTheme.type.label)
    }
}

private const val BUTTON_AT = 0.73f
private const val MASCOT_SHARE = 0.17f
private const val PLAY_GROW = 0.05f
private const val STAMP_TILT = -6f
