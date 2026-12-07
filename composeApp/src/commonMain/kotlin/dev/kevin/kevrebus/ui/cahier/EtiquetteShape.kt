package dev.kevin.kevrebus.ui.cahier

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection

/**
 * La forme des étiquettes de cahier : un rectangle aux quatre coins creusés en quart de cercle, comme
 * les étiquettes « Nom, Classe, Matière » qu'on colle sur la couverture.
 */
class EtiquetteShape(
    private val notch: Dp,
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline = Outline.Generic(etiquettePath(size, with(density) { notch.toPx() }))
}

/** Le contour d'une étiquette de taille [size], aux coins creusés de rayon [notch] (en pixels). */
fun etiquettePath(
    size: Size,
    notch: Float,
    inset: Float = 0f,
): Path {
    val r = notch.coerceAtMost(minOf(size.width, size.height) / 2 - inset).coerceAtLeast(0f)
    val l = inset
    val t = inset
    val w = size.width - inset
    val h = size.height - inset
    return Path().apply {
        moveTo(l + r, t)
        lineTo(w - r, t)
        arcTo(Rect(w - r, t - r, w + r, t + r), HALF, -QUARTER, false)
        lineTo(w, h - r)
        arcTo(Rect(w - r, h - r, w + r, h + r), THREE_QUARTERS, -QUARTER, false)
        lineTo(l + r, h)
        arcTo(Rect(l - r, h - r, l + r, h + r), 0f, -QUARTER, false)
        lineTo(l, t + r)
        arcTo(Rect(l - r, t - r, l + r, t + r), QUARTER, -QUARTER, false)
        close()
    }
}

private const val QUARTER = 90f
private const val HALF = 180f
private const val THREE_QUARTERS = 270f
