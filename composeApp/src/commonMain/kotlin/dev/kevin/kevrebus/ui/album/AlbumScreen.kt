package dev.kevin.kevrebus.ui.album

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.kevin.kevrebus.art.Farm
import dev.kevin.kevrebus.art.Land
import dev.kevin.kevrebus.art.People
import dev.kevin.kevrebus.art.Tools
import dev.kevin.kevrebus.domain.campaign.Campaign
import dev.kevin.kevrebus.domain.model.Rebus
import dev.kevin.kevrebus.presentation.album.AlbumUiState
import dev.kevin.kevrebus.presentation.album.AlbumViewModel
import dev.kevin.kevrebus.presentation.album.WorldCard
import dev.kevin.kevrebus.resources.Res
import dev.kevin.kevrebus.resources.album_best_streak
import dev.kevin.kevrebus.resources.album_beyond
import dev.kevin.kevrebus.resources.album_found
import dev.kevin.kevrebus.resources.album_locked
import dev.kevin.kevrebus.resources.album_progress
import dev.kevin.kevrebus.resources.album_stamp_done
import dev.kevin.kevrebus.resources.album_stamp_todo
import dev.kevin.kevrebus.resources.album_title
import dev.kevin.kevrebus.resources.back
import dev.kevin.kevrebus.resources.stars
import dev.kevin.kevrebus.ui.cahier.EtiquetteShape
import dev.kevin.kevrebus.ui.components.MenuScaffold
import dev.kevin.kevrebus.ui.components.Panel
import dev.kevin.kevrebus.ui.components.ProgressPill
import dev.kevin.kevrebus.ui.components.RebusIcons
import dev.kevin.kevrebus.ui.game.drawSketch
import dev.kevin.kevrebus.ui.text.meaningOf
import dev.kevin.kevrebus.ui.text.originOf
import dev.kevin.kevrebus.ui.text.worldName
import dev.kevin.kevrebus.ui.theme.CahierColors
import dev.kevin.kevrebus.ui.theme.Dimens
import dev.kevin.kevrebus.ui.theme.RebusTheme
import dev.kevin.kevrebus.ui.theme.Spacing
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AlbumScreen(viewModel: AlbumViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    AlbumScreenContent(state, viewModel::onBack)
}

/**
 * Le carnet des proverbes : une page par monde, marquée de son emblème quand ses vingt niveaux sont
 * gagnés, puis tous les proverbes trouvés, avec leur sens et leur origine, à relire quand on veut.
 */
@Composable
fun AlbumScreenContent(
    state: AlbumUiState,
    onBack: () -> Unit,
) {
    MenuScaffold(stringResource(Res.string.album_title), stringResource(Res.string.back), onBack, "ecran-carnet") {
        Column(
            Modifier.verticalScroll(rememberScrollState()).padding(bottom = Spacing.xl),
            verticalArrangement = Arrangement.spacedBy(Spacing.m),
        ) {
            Text(
                pluralStringResource(Res.plurals.stars, state.stars, state.stars) + " · " +
                    pluralStringResource(Res.plurals.album_best_streak, state.bestStreak, state.bestStreak),
                style = RebusTheme.type.bodyStrong,
            )
            state.worlds.forEach { World(it) }
            if (state.beyond > 0) {
                Text(pluralStringResource(Res.plurals.album_beyond, state.beyond, state.beyond), style = RebusTheme.type.body)
            }
            if (state.proverbs.isNotEmpty()) {
                Text(
                    stringResource(Res.string.album_found),
                    style = RebusTheme.type.heading,
                    modifier = Modifier.padding(top = Spacing.s).semantics { heading() },
                )
                state.proverbs.forEach { Saying(it) }
            }
        }
    }
}

@Composable
private fun World(card: WorldCard) {
    val reached = card.won > 0 || card.current
    val shape = EtiquetteShape(Spacing.m)
    Row(
        Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(if (reached) CahierColors.Fiche else CahierColors.Papier)
            .border(if (card.current) Dimens.border else HAIR, if (card.current) CahierColors.Encre else CahierColors.Seyes, shape)
            .padding(Spacing.m)
            .testTag("monde-${card.index}"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.m),
    ) {
        Emblem(card)
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            Text(stringResource(worldName(card.index)), style = RebusTheme.type.heading)
            if (reached) {
                ProgressPill(card.won / Campaign.WORLD.toFloat(), Modifier.fillMaxWidth())
                Text(
                    stringResource(Res.string.album_progress, card.won, Campaign.WORLD) + " · " +
                        pluralStringResource(Res.plurals.stars, card.stars, card.stars),
                    style = RebusTheme.type.label,
                )
            } else {
                Text(stringResource(Res.string.album_locked, card.index * Campaign.WORLD + 1), style = RebusTheme.type.label)
            }
        }
    }
}

/** Un proverbe trouvé : le texte, puis son sens et son origine. */
@Composable
private fun Saying(rebus: Rebus) {
    Panel(Modifier.fillMaxWidth()) {
        Text("« ${rebus.answer} »", style = RebusTheme.type.bodyStrong)
        Text(meaningOf(rebus), style = RebusTheme.type.body)
        Text(originOf(rebus), style = RebusTheme.type.caption)
    }
}

/** L'emblème du monde, tamponné à l'encre rouge une fois le monde fini, un cadenas sinon. */
@Composable
private fun Emblem(card: WorldCard) {
    val label = stringResource(if (card.done) Res.string.album_stamp_done else Res.string.album_stamp_todo)
    Box(Modifier.size(Dimens.stamp).semantics { contentDescription = label }, contentAlignment = Alignment.Center) {
        if (card.done) {
            Canvas(Modifier.size(Dimens.stamp).rotate(STAMP_TILT).clearAndSetSemantics {}) {
                val r = size.minDimension / 2
                val c = Offset(size.width / 2, size.height / 2)
                drawCircle(CahierColors.Rouge, r * OUTER, c, style = Stroke(r * RING))
                drawCircle(CahierColors.Rouge, r * INNER_RING, c, style = Stroke(r * RING / 2))
                val side = r * INNER * 2 * PICTO_SHARE
                drawSketch(EMBLEMS[card.index % EMBLEMS.size].art, Offset(c.x - side / 2, c.y - side / 2), side)
            }
        } else {
            Icon(RebusIcons.Lock, contentDescription = null, tint = CahierColors.EncreClaire, modifier = Modifier.size(Dimens.icon))
        }
    }
}

/** Un dessin par monde : le chat, l'écrit, l'arbre à palabres, le village, la musique du griot, la bibliothèque. */
private val EMBLEMS = listOf(Farm.CHAT, Tools.ECRIT, Land.ARBRE, Land.VILLAGE, People.MUSIQUE, Tools.BIBLIOTHEQUE)

private const val STAMP_TILT = -12f
private const val OUTER = 0.9f
private const val INNER = 0.72f
private const val RING = 0.1f
private const val INNER_RING = 0.74f
private val HAIR = 1.dp
private const val PICTO_SHARE = 0.75f
