package dev.kevin.kevrebus.scene

import dev.kevin.kevrebus.domain.model.Glyph
import dev.kevin.kevrebus.domain.model.Puzzle
import dev.kevin.kevrebus.domain.model.RebusKind
import dev.kevin.kevrebus.domain.model.TileMode

/** Un rectangle en pixels. */
data class Rect(
    val x: Float,
    val y: Float,
    val w: Float,
    val h: Float,
) {
    val cx: Float get() = x + w / 2

    val cy: Float get() = y + h / 2

    fun contains(
        px: Float,
        py: Float,
    ): Boolean = px >= x && px <= x + w && py >= y && py <= y + h

    /** Rectangle entre celui-ci (t = 0) et [other] (t = 1). */
    fun lerp(
        other: Rect,
        t: Float,
    ): Rect = Rect(x + (other.x - x) * t, y + (other.y - y) * t, w + (other.w - w) * t, h + (other.h - h) * t)
}

/** Un dessin, une lettre ou un nombre du rébus, au-dessus des cases du morceau [part]. */
data class GlyphCell(
    val part: Int,
    val glyph: Glyph,
    val rect: Rect,
)

/** Un texte posé sur le plateau : un mot donné en clair, ou un « + » entre deux dessins ([part] = -1). */
data class TextCell(
    val part: Int,
    val text: String,
    val rect: Rect,
)

/**
 * Géométrie du plateau pour une surface de [width] x [height] pixels ([density] pixels par dp).
 * En haut, le rébus : chaque morceau caché montre ses dessins au-dessus de ses cases, les petits mots
 * s'écrivent en clair sur la ligne des cases, et le tout passe à la ligne puis rapetisse jusqu'à tenir.
 * En bas, le plateau des tuiles, en rangées centrées.
 */
class BoardGeometry(
    val width: Float,
    val height: Float,
    val density: Float,
    private val puzzle: Puzzle,
) {
    private val margin = MARGIN_DP * density
    val rebusHeight: Float = height * REBUS_SHARE

    val glyphs: List<GlyphCell>
    val texts: List<TextCell>
    val slots: List<Rect>
    val slotFont: Float
    val glyphSize: Float

    val tiles: List<Rect>
    val tileFont: Float

    /** Vrai si tout tient sans déborder (sinon on a dessiné à la plus petite taille permise). */
    val fitted: Boolean

    init {
        var k = 1f
        var layout = layoutRebus(k)
        while (layout == null && k > MIN_SCALE) {
            k *= SCALE_STEP
            layout = layoutRebus(k)
        }
        val done = layout ?: requireNotNull(layoutRebus(k, force = true))
        glyphs = done.glyphs
        texts = done.texts
        slots = done.slots
        slotFont = done.font
        glyphSize = done.glyph

        var t = 1f
        var tray = layoutTray(t)
        while (tray == null && t > MIN_TILE_SCALE) {
            t = maxOf(MIN_TILE_SCALE, t * SCALE_STEP)
            tray = layoutTray(t)
        }
        val trayDone = tray ?: requireNotNull(layoutTray(t, force = true))
        tiles = trayDone.first
        tileFont = trayDone.second
        fitted = layout != null && tray != null
    }

    /** Où dessiner la tuile dans la pose [pose] (entre le plateau et une case). */
    fun tileRect(
        id: Int,
        pose: TilePose,
    ): Rect {
        val a = if (pose.from >= 0) slots[pose.from] else tiles[id]
        val b = if (pose.to >= 0) slots[pose.to] else tiles[id]
        return a.lerp(b, ease(pose.progress))
    }

    private class Item(
        val part: Int,
        val width: Float,
        val glue: Boolean,
        val glyphs: List<Glyph> = emptyList(),
        val slotWidths: List<Float> = emptyList(),
        val text: String = "",
    ) {
        val hidden: Boolean get() = slotWidths.isNotEmpty()
    }

    private class RebusLayout(
        val glyphs: MutableList<GlyphCell>,
        val texts: MutableList<TextCell>,
        val slots: MutableList<Rect>,
        val font: Float,
        val glyph: Float,
    )

    /** Les tailles du rébus à l'échelle [k]. */
    private inner class Metrics(
        k: Float,
    ) {
        val d = density * k
        val glyph = GLYPH_DP * d
        val slotH = SLOT_DP * d
        val font = slotH * FONT_SHARE
        val charW = font * CHAR_SHARE
        val pad = PAD_DP * d
        val small = SMALL_GAP_DP * d
        val rowGap = ROW_GAP_DP * d
        val fullRow = glyph + LANE_GAP_DP * d + slotH

        fun gap(item: Item): Float = if (item.glue) small else charW

        fun rowHeight(row: List<Item>): Float = if (row.any { it.hidden }) fullRow else slotH
    }

    private fun items(m: Metrics): List<Item> {
        val rebus = puzzle.rebus
        val items = ArrayList<Item>()
        rebus.parts.forEachIndexed { i, p ->
            if (p.hidden) {
                if (rebus.kind == RebusKind.WORD && i > 0) items += Item(-1, m.font * PLUS_SHARE, true, text = "+")
                val widths =
                    when (rebus.mode) {
                        TileMode.CHUNK -> listOf(maxOf(m.slotH * MIN_SLOT_RATIO, p.text.length * m.charW + 2 * m.pad))
                        TileMode.LETTER -> List(p.text.length) { m.slotH * LETTER_RATIO }
                    }
                val slotsW = widths.sum() + m.small * (widths.size - 1)
                val glyphsW = p.glyphs.size * m.glyph + m.small * (p.glyphs.size - 1)
                items += Item(i, maxOf(slotsW, glyphsW), p.glue || rebus.kind == RebusKind.WORD, p.glyphs, widths)
            } else {
                items += Item(i, p.text.length * m.charW, p.glue, text = p.text)
            }
        }
        return items
    }

    /** Range les morceaux en lignes qui tiennent dans [avail]. */
    private fun rows(
        items: List<Item>,
        m: Metrics,
        avail: Float,
    ): List<List<Item>> {
        val rows = ArrayList<MutableList<Item>>()
        var used = 0f
        for (item in items) {
            if (rows.isEmpty() || used + m.gap(item) + item.width > avail) {
                rows += mutableListOf(item)
                used = item.width
            } else {
                rows.last() += item
                used += m.gap(item) + item.width
            }
        }
        return rows
    }

    private fun layoutRebus(
        k: Float,
        force: Boolean = false,
    ): RebusLayout? {
        val m = Metrics(k)
        val items = items(m)
        val avail = width - 2 * margin
        if (!force && items.any { it.width > avail }) return null
        val rows = rows(items, m, avail)
        val total = rows.sumOf { m.rowHeight(it).toDouble() }.toFloat() + m.rowGap * (rows.size - 1)
        if (!force && total > rebusHeight - 2 * margin) return null
        val out = RebusLayout(ArrayList(), ArrayList(), ArrayList(), m.font, m.glyph)
        var top = (rebusHeight - total) / 2
        rows.forEach { row ->
            place(row, top, m, out)
            top += m.rowHeight(row) + m.rowGap
        }
        return out
    }

    /** Pose une ligne du rébus, centrée, à partir de [top]. */
    private fun place(
        row: List<Item>,
        top: Float,
        m: Metrics,
        out: RebusLayout,
    ) {
        val rowW = row.sumOf { it.width.toDouble() }.toFloat() + row.drop(1).sumOf { m.gap(it).toDouble() }.toFloat()
        var x = (width - rowW) / 2
        val lane = top + m.rowHeight(row) - m.slotH
        row.forEachIndexed { j, item ->
            if (j > 0) x += m.gap(item)
            when {
                item.hidden -> {
                    val gw = item.glyphs.size * m.glyph + m.small * (item.glyphs.size - 1)
                    var gx = x + (item.width - gw) / 2
                    item.glyphs.forEach { g ->
                        out.glyphs += GlyphCell(item.part, g, Rect(gx, top, m.glyph, m.glyph))
                        gx += m.glyph + m.small
                    }
                    val sw = item.slotWidths.sum() + m.small * (item.slotWidths.size - 1)
                    var sx = x + (item.width - sw) / 2
                    item.slotWidths.forEach { w ->
                        out.slots += Rect(sx, lane, w, m.slotH)
                        sx += w + m.small
                    }
                }
                item.part < 0 -> out.texts += TextCell(-1, item.text, Rect(x, top, item.width, m.glyph))
                else -> out.texts += TextCell(item.part, item.text, Rect(x, lane, item.width, m.slotH))
            }
            x += item.width
        }
    }

    private fun layoutTray(
        k: Float,
        force: Boolean = false,
    ): Pair<List<Rect>, Float>? {
        val d = density * k
        val tileH = TILE_DP * d
        val font = tileH * FONT_SHARE
        val charW = font * CHAR_SHARE
        val pad = PAD_DP * d
        val gap = TILE_GAP_DP * d
        val widths = puzzle.tiles.map { maxOf(tileH, it.text.length * charW + 2 * pad) }
        val avail = width - 2 * margin
        val rows = ArrayList<MutableList<Int>>()
        var used = 0f
        widths.forEachIndexed { i, w ->
            if (rows.isEmpty() || used + gap + w > avail) {
                rows += mutableListOf(i)
                used = w
            } else {
                rows.last() += i
                used += gap + w
            }
        }
        val trayTop = rebusHeight
        val trayH = height - trayTop - margin
        val total = rows.size * tileH + (rows.size - 1) * gap
        if (!force && (total > trayH || widths.any { it > avail })) return null
        val rects = arrayOfNulls<Rect>(widths.size)
        var y = trayTop + (trayH - total) / 2
        rows.forEach { row ->
            val rowW = row.sumOf { widths[it].toDouble() }.toFloat() + gap * (row.size - 1)
            var x = (width - rowW) / 2
            row.forEach { i ->
                rects[i] = Rect(x, y, widths[i], tileH)
                x += widths[i] + gap
            }
            y += tileH + gap
        }
        return rects.map { requireNotNull(it) } to font
    }

    companion object {
        const val REBUS_SHARE = 0.6f
        const val MARGIN_DP = 12f
        const val GLYPH_DP = 72f
        const val SLOT_DP = 48f
        const val TILE_DP = 52f
        const val PAD_DP = 10f
        const val SMALL_GAP_DP = 4f
        const val LANE_GAP_DP = 8f
        const val ROW_GAP_DP = 14f
        const val TILE_GAP_DP = 10f
        const val FONT_SHARE = 0.46f
        const val CHAR_SHARE = 0.64f
        const val PLUS_SHARE = 1.2f
        const val MIN_SLOT_RATIO = 1.4f
        const val LETTER_RATIO = 0.82f
        const val SCALE_STEP = 0.92f
        const val MIN_SCALE = 0.35f

        /** Une tuile ne descend jamais sous 44 dp de haut. */
        const val MIN_TILE_SCALE = 44f / TILE_DP

        /** Courbe douce des vols de tuiles. */
        fun ease(t: Float): Float {
            val c = t.coerceIn(0f, 1f)
            return c * c * (3 - 2 * c)
        }
    }
}
