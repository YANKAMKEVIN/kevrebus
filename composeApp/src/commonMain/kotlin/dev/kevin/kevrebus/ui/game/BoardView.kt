package dev.kevin.kevrebus.ui.game

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import dev.kevin.kevrebus.domain.model.Glyph
import dev.kevin.kevrebus.domain.model.Puzzle
import dev.kevin.kevrebus.game.GameEvent
import dev.kevin.kevrebus.game.GameUiState
import dev.kevin.kevrebus.resources.Res
import dev.kevin.kevrebus.resources.rebus_drawing
import dev.kevin.kevrebus.resources.rebus_letter
import dev.kevin.kevrebus.resources.rebus_number
import dev.kevin.kevrebus.resources.slot_empty
import dev.kevin.kevrebus.resources.slot_filled
import dev.kevin.kevrebus.resources.slot_locked
import dev.kevin.kevrebus.resources.slot_wrong
import dev.kevin.kevrebus.resources.tile_label
import dev.kevin.kevrebus.scene.BoardGeometry
import dev.kevin.kevrebus.scene.BoardScene
import dev.kevin.kevrebus.scene.Rect
import dev.kevin.kevrebus.ui.components.LocalAnimated
import dev.kevin.kevrebus.ui.components.RebusIcons
import dev.kevin.kevrebus.ui.theme.CahierColors
import dev.kevin.kevrebus.ui.theme.Dimens
import dev.kevin.kevrebus.ui.theme.RebusTheme
import org.jetbrains.compose.resources.stringResource
import kotlin.math.PI
import kotlin.math.max
import kotlin.math.roundToInt
import kotlin.math.sin

/**
 * Le plateau : le rébus en haut (dessins au-dessus de leurs cases), les tuiles en bas. Il ne
 * redessine en continu que pendant une animation ou quand quelque chose doit battre (indice, main
 * du tutoriel) ; au repos, il ne coûte rien. Chaque tuile libre et chaque case est une cible tactile
 * d'au moins 44 dp, lisible par un lecteur d'écran.
 */
@Composable
fun BoardView(
    state: GameUiState,
    scene: BoardScene,
    now: () -> Long,
    onEvent: (GameEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val game = state.game
    val animated = LocalAnimated.current
    val pulsing = animated && (state.hint != null || state.pointAt != null)
    var frame by remember { mutableLongStateOf(now()) }
    LaunchedEffect(game, pulsing) {
        do {
            withFrameNanos { }
            val t = now()
            frame = t
        } while (scene.animating(t) || pulsing)
    }
    val text = BoardText(rememberTextMeasurer(TEXT_CACHE), RebusTheme.type.board, LocalDensity.current)
    BoxWithConstraints(modifier.fillMaxSize()) {
        val density = LocalDensity.current
        val g =
            remember(constraints.maxWidth, constraints.maxHeight, game.rebus) {
                BoardGeometry(
                    constraints.maxWidth.toFloat(),
                    constraints.maxHeight.toFloat(),
                    density.density,
                    Puzzle(game.rebus, game.tiles),
                )
            }
        val beat = if (animated) (sin(frame % BEAT_MS / BEAT_MS.toFloat() * 2 * PI.toFloat()) + 1f) / 2f else 1f
        Canvas(Modifier.fillMaxSize().testTag("plateau").clearAndSetSemantics {}) {
            drawBoard(g, game, scene, frame, BoardMarks(state.hint?.part, beat), text)
        }
        g.glyphs.forEachIndexed { i, cell ->
            val label =
                when (val glyph = cell.glyph) {
                    is Glyph.Drawing -> stringResource(Res.string.rebus_drawing, glyph.picto.label)
                    is Glyph.Letter -> stringResource(Res.string.rebus_letter, glyph.char.toString())
                    is Glyph.Numeral -> stringResource(Res.string.rebus_number, glyph.value)
                }
            Box(Modifier.place(cell.rect).testTag("dessin-$i").semantics { contentDescription = label })
        }
        g.slots.forEachIndexed { s, r -> SlotTarget(s, r, state, onEvent) }
        game.tiles.forEach { tile ->
            if (game.isFree(tile.id)) {
                key(tile.id) { TileTarget(tile.id, tile.text, g.tiles[tile.id], onEvent) }
            }
        }
        val pointed = state.pointAt
        if (pointed != null && game.isFree(pointed)) {
            val r = g.tiles[pointed]
            val bob = if (animated) sin(frame % BOB_MS / BOB_MS.toFloat() * 2 * PI.toFloat()) else 0f
            val hand = with(density) { Dimens.hand.toPx() }
            Icon(
                RebusIcons.Hand,
                contentDescription = null,
                tint = CahierColors.Encre,
                modifier =
                    Modifier
                        .offset { IntOffset((r.cx - hand * HAND_TIP_X).roundToInt(), (r.cy - hand * HAND_TIP_Y).roundToInt()) }
                        .size(Dimens.hand)
                        .graphicsLayer { translationY = bob * hand * BOB_AMOUNT },
            )
        }
    }
}

/** Cible d'une tuile libre : la toucher la pose dans la première case vide. */
@Composable
private fun TileTarget(
    id: Int,
    text: String,
    r: Rect,
    onEvent: (GameEvent) -> Unit,
) {
    val label = stringResource(Res.string.tile_label, text)
    Box(
        Modifier
            .place(r)
            .testTag("tuile-$id")
            .semantics { contentDescription = label }
            .clickable(remember { MutableInteractionSource() }, indication = null, role = Role.Button) {
                onEvent(GameEvent.TileTapped(id))
            },
    )
}

/** Cible d'une case : la toucher quand elle est pleine renvoie sa tuile au plateau. */
@Composable
private fun SlotTarget(
    s: Int,
    r: Rect,
    state: GameUiState,
    onEvent: (GameEvent) -> Unit,
) {
    val game = state.game
    val tile = game.placed[s]
    val part = game.slots[s].part
    val label =
        when {
            tile == null -> stringResource(Res.string.slot_empty, s + 1)
            part in game.locked -> stringResource(Res.string.slot_locked, s + 1, game.text(tile))
            else -> stringResource(Res.string.slot_filled, s + 1, game.text(tile))
        }
    val wrong = stringResource(Res.string.slot_wrong)
    val modifier =
        Modifier
            .place(r)
            .testTag("case-$s")
            .semantics { contentDescription = if (part in game.wrong) "$label ($wrong)" else label }
    val removable = tile != null && part !in game.locked
    val interaction = remember { MutableInteractionSource() }
    Box(
        if (removable) {
            modifier.clickable(interaction, indication = null, role = Role.Button) { onEvent(GameEvent.SlotTapped(s)) }
        } else {
            modifier
        },
    )
}

/** Pose une cible sur le rectangle [r] du plateau, agrandie au besoin jusqu'à 44 dp. */
@Composable
private fun Modifier.place(r: Rect): Modifier {
    val density = LocalDensity.current
    val min = with(density) { MIN_TARGET.toPx() }
    val w = max(r.w, min)
    val h = max(r.h, min)
    return this
        .offset { IntOffset((r.cx - w / 2).roundToInt(), (r.cy - h / 2).roundToInt()) }
        .size(with(density) { w.toDp() }, with(density) { h.toDp() })
}

private val MIN_TARGET = 44.dp
private const val TEXT_CACHE = 64
private const val BEAT_MS = 1100L
private const val BOB_MS = 900L
private const val BOB_AMOUNT = 0.14f
private const val HAND_TIP_X = 0.38f
private const val HAND_TIP_Y = 0.12f
