package dev.kevin.kevrebus.ui.game

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.unit.Density
import dev.kevin.kevrebus.domain.model.GameState
import dev.kevin.kevrebus.domain.model.Glyph
import dev.kevin.kevrebus.scene.BoardGeometry
import dev.kevin.kevrebus.scene.BoardScene
import dev.kevin.kevrebus.scene.Rect
import dev.kevin.kevrebus.ui.theme.CahierColors
import kotlin.math.PI
import kotlin.math.sin

/** De quoi écrire sur le plateau : le mesureur de texte, le style de base et la densité de l'écran. */
class BoardText(
    val measurer: TextMeasurer,
    val style: TextStyle,
    val density: Density,
)

/** Ce que l'image doit souligner en plus de la scène : le morceau de l'indice, et son battement (0..1). */
class BoardMarks(
    val hintPart: Int?,
    val beat: Float,
)

/** Dessine tout le plateau à l'instant [t] : le rébus, ses cases, puis les tuiles (celles qui volent en dernier). */
fun DrawScope.drawBoard(
    g: BoardGeometry,
    game: GameState,
    scene: BoardScene,
    t: Long,
    marks: BoardMarks,
    text: BoardText,
) {
    drawRebus(g, marks, text)
    drawSlots(g, game, scene, t, marks)
    drawTiles(g, game, scene, t, text)
    // Les pastilles passent par-dessus les tuiles posées.
    g.slots.forEachIndexed { s, r ->
        val part = game.slots[s].part
        if (part in game.wrong) badge(r, g.density, CahierColors.Rouge, cross = true)
        if (part in game.locked) badge(r, g.density, CahierColors.Vert, cross = false)
    }
}

/** Les dessins, lettres et nombres sur leurs cartes, et les petits mots écrits entre eux. */
private fun DrawScope.drawRebus(
    g: BoardGeometry,
    marks: BoardMarks,
    text: BoardText,
) {
    g.glyphs.forEach { cell ->
        val glow = if (cell.part == marks.hintPart) marks.beat else 0f
        card(cell.rect, g.density, glow)
        when (val glyph = cell.glyph) {
            is Glyph.Drawing -> drawSketch(glyph.picto.art, Offset(cell.rect.x, cell.rect.y), cell.rect.w)
            is Glyph.Letter -> write(glyph.char.toString(), cell.rect, g.glyphSize * GLYPH_FONT, text)
            is Glyph.Numeral -> write(glyph.value.toString(), cell.rect, g.glyphSize * GLYPH_FONT, text)
        }
    }
    g.texts.forEach { cell ->
        val plus = cell.part < 0
        val size = if (plus) g.glyphSize * PLUS_FONT else g.slotFont
        write(cell.text, cell.rect, size, text, if (plus) CahierColors.EncreClaire else CahierColors.Encre)
    }
}

/** Les cases (elles tremblent quand leur morceau est faux), et les places vides du plateau. */
private fun DrawScope.drawSlots(
    g: BoardGeometry,
    game: GameState,
    scene: BoardScene,
    t: Long,
    marks: BoardMarks,
) {
    g.slots.forEachIndexed { s, r ->
        val part = game.slots[s].part
        slot(r.shaken(scene.shake(part, t)), g.density, if (part == marks.hintPart) marks.beat else 0f)
    }
    // Places vides du plateau : on voit d'où vient chaque tuile posée.
    game.tiles.forEach { tile -> if (!game.isFree(tile.id)) ghost(g.tiles[tile.id], g.density) }
}

/** Les tuiles, posées ou au plateau ; celles qui volent passent par-dessus les autres. */
private fun DrawScope.drawTiles(
    g: BoardGeometry,
    game: GameState,
    scene: BoardScene,
    t: Long,
    text: BoardText,
) {
    val (still, flying) = game.tiles.partition { scene.tile(it.id, t).progress >= 1f }
    (still + flying).forEach { tile ->
        val pose = scene.tile(tile.id, t)
        var r = g.tileRect(tile.id, pose)
        val slot = pose.to
        var sparkle = false
        if (slot >= 0) {
            val part = game.slots[slot].part
            r = r.shaken(scene.shake(part, t))
            val wave = scene.wave(slot, t)
            if (wave in 0f..1f) r = r.grown(sin(wave * PI.toFloat()) * WAVE_GROW)
            sparkle = scene.revealed(part, t) in 0f..SPARKLE_END
        }
        val font = if (slot >= 0 && pose.progress >= 1f) g.slotFont else g.tileFont
        tile(r, tile.text, font, g.density, text, sparkle)
    }
}

/** Décale [this] d'un tremblement à l'avancée [shake] (0..1), ou le laisse en place (négatif). */
private fun Rect.shaken(shake: Float): Rect =
    if (shake < 0f) this else copy(x = x + sin(shake * SHAKE_TURNS * PI.toFloat()) * (1f - shake) * h * SHAKE_AMOUNT)

/** Vignette collée sous un dessin (bord bleu, ombre en aplat), surlignée en jaune quand l'indice en parle. */
private fun DrawScope.card(
    r: Rect,
    unit: Float,
    glow: Float,
) {
    val radius = CornerRadius(r.w * CARD_RADIUS)
    if (glow > 0f) {
        drawRoundRect(CahierColors.Surligneur.copy(alpha = GLOW_ALPHA * glow), r.offset(-HALO * unit), r.size(2 * HALO * unit), radius)
    }
    drawRoundRect(CahierColors.Ombre, Offset(r.x + LIP * unit, r.y + LIP * unit), r.size(), radius)
    drawRoundRect(CahierColors.Fiche, r.offset(), r.size(), radius)
    drawRoundRect(CahierColors.Seyes, r.offset(), r.size(), radius, style = Stroke(BORDER * unit))
}

/** Une case à remplir : papier blanc bordé de pointillés à l'encre, surlignée quand l'indice en parle. */
private fun DrawScope.slot(
    r: Rect,
    unit: Float,
    glow: Float,
) {
    val radius = CornerRadius(r.h * TILE_RADIUS)
    if (glow > 0f) {
        drawRoundRect(CahierColors.Surligneur.copy(alpha = GLOW_ALPHA * glow), r.offset(-HALO * unit), r.size(2 * HALO * unit), radius)
    }
    drawRoundRect(CahierColors.Fiche, r.offset(), r.size(), radius)
    val dash = PathEffect.dashPathEffect(floatArrayOf(DASH * unit, DASH * unit))
    drawRoundRect(CahierColors.EncreClaire, r.offset(), r.size(), radius, style = Stroke(BORDER * unit, pathEffect = dash))
}

/** Pastille au coin d'une case : une croix (faux) ou un point (révélé). Le signe double la couleur. */
private fun DrawScope.badge(
    r: Rect,
    unit: Float,
    color: Color,
    cross: Boolean,
) {
    val c = Offset(r.x + r.w - BADGE_INSET * unit, r.y + BADGE_INSET * unit)
    val size = BADGE * unit
    drawCircle(CahierColors.Blanc, size + BORDER * unit, c)
    drawCircle(color, size, c)
    val a = size * MARK
    if (cross) {
        drawLine(CahierColors.Blanc, c + Offset(-a, -a), c + Offset(a, a), BORDER * unit, StrokeCap.Round)
        drawLine(CahierColors.Blanc, c + Offset(-a, a), c + Offset(a, -a), BORDER * unit, StrokeCap.Round)
    } else {
        drawCircle(CahierColors.Blanc, a * STAR_DOT, c)
    }
}

/** Place laissée par une tuile posée. */
private fun DrawScope.ghost(
    r: Rect,
    unit: Float,
) {
    drawRoundRect(CahierColors.Seyes.copy(alpha = GHOST_ALPHA), r.offset(), r.size(), CornerRadius(r.h * TILE_RADIUS))
    drawRoundRect(CahierColors.Seyes, r.offset(), r.size(), CornerRadius(r.h * TILE_RADIUS), style = Stroke(BORDER * unit / 2))
}

/** Une tuile : une étiquette blanche bordée d'encre violette, sur sa tranche bleue, et son mot à la plume. */
@Suppress("LongParameterList")
private fun DrawScope.tile(
    r: Rect,
    label: String,
    font: Float,
    unit: Float,
    text: BoardText,
    sparkle: Boolean,
) {
    val radius = CornerRadius(r.h * TILE_RADIUS)
    val lip = LIP * unit
    drawRoundRect(CahierColors.Ombre, Offset(r.x, r.y + lip * 2), r.size(), radius)
    drawRoundRect(CahierColors.Seyes, Offset(r.x, r.y + lip), r.size(), radius)
    drawRoundRect(CahierColors.Fiche, r.offset(), r.size(), radius)
    drawRoundRect(if (sparkle) CahierColors.Vert else CahierColors.Encre, r.offset(), r.size(), radius, style = Stroke(BORDER * unit))
    write(label, r, font, text)
}

/** Écrit [label] centré dans [r], en rapetissant le texte s'il déborde. */
private fun DrawScope.write(
    label: String,
    r: Rect,
    sizePx: Float,
    text: BoardText,
    color: Color = CahierColors.Encre,
) {
    var size = sizePx
    var layout = text.measurer.measure(label, text.style.copy(color = color, fontSize = with(text.density) { size.toSp() }))
    val room = r.w * TEXT_ROOM
    if (layout.size.width > room) {
        size *= room / layout.size.width
        layout = text.measurer.measure(label, text.style.copy(color = color, fontSize = with(text.density) { size.toSp() }))
    }
    drawText(layout, topLeft = Offset(r.cx - layout.size.width / 2f, r.cy - layout.size.height / 2f))
}

private fun Rect.offset(by: Float = 0f) = Offset(x + by, y + by)

private fun Rect.size(grow: Float = 0f) = Size(w + grow, h + grow)

private fun Rect.grown(k: Float): Rect = Rect(x - w * k / 2, y - h * k / 2, w * (1 + k), h * (1 + k))

private const val GLYPH_FONT = 0.5f
private const val PLUS_FONT = 0.4f
private const val CARD_RADIUS = 0.05f
private const val TILE_RADIUS = 0.12f
private const val HALO = 5f
private const val GLOW_ALPHA = 0.55f
private const val BORDER = 2f
private const val DASH = 5f
private const val LIP = 2.5f
private const val BADGE = 8f
private const val BADGE_INSET = 2f
private const val MARK = 0.45f
private const val STAR_DOT = 0.7f
private const val SHAKE_TURNS = 6f
private const val SHAKE_AMOUNT = 0.18f
private const val WAVE_GROW = 0.14f
private const val TEXT_ROOM = 0.88f
private const val SPARKLE_END = 0.999f
private const val GHOST_ALPHA = 0.25f
