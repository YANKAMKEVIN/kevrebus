package dev.kevin.kevrebus.outils

import dev.kevin.kevrebus.art.Cmd
import dev.kevin.kevrebus.art.Paint
import dev.kevin.kevrebus.art.Picto
import dev.kevin.kevrebus.art.Pictos
import dev.kevin.kevrebus.art.Shape
import dev.kevin.kevrebus.art.Sketch
import java.io.File
import kotlin.test.Test

/**
 * Planche contact de tous les pictogrammes, en SVG (`core/build/planche.svg`), pour les relire d'un
 * coup d'œil (un navigateur l'affiche telle quelle).
 */
class Planche {
    private fun color(argb: Long): String {
        val a = (argb shr 24 and 0xFF) / 255.0
        return "rgba(${argb shr 16 and 0xFF},${argb shr 8 and 0xFF},${argb and 0xFF},$a)"
    }

    private fun path(cmds: List<Cmd>): String =
        cmds.joinToString(" ") {
            when (it) {
                is Cmd.Move -> "M${it.x} ${it.y}"
                is Cmd.To -> "L${it.x} ${it.y}"
                is Cmd.Quad -> "Q${it.cx} ${it.cy} ${it.x} ${it.y}"
                is Cmd.Cubic -> "C${it.c1x} ${it.c1y} ${it.c2x} ${it.c2y} ${it.x} ${it.y}"
                Cmd.Close -> "Z"
            }
        }

    private fun svg(shape: Shape): String {
        val ink = color(shape.ink.argb)
        val outline = color(dev.kevin.kevrebus.art.Ink.OUTLINE.argb)
        val style =
            when (val p = shape.paint) {
                Paint.Filled -> "fill=\"$ink\" stroke=\"$outline\" stroke-width=\"${Sketch.OUTLINE_WIDTH}\" stroke-linejoin=\"round\""
                Paint.Flat -> "fill=\"$ink\""
                is Paint.Line -> "fill=\"none\" stroke=\"$ink\" stroke-width=\"${p.width}\" $ROUND"
            }
        return when (shape) {
            is Shape.Circle -> "<circle cx=\"${shape.x}\" cy=\"${shape.y}\" r=\"${shape.r}\" $style/>"
            is Shape.Oval ->
                "<ellipse cx=\"${shape.x + shape.w / 2}\" cy=\"${shape.y + shape.h / 2}\" " +
                    "rx=\"${shape.w / 2}\" ry=\"${shape.h / 2}\" $style/>"
            is Shape.Box ->
                "<rect x=\"${shape.x}\" y=\"${shape.y}\" width=\"${shape.w}\" height=\"${shape.h}\" rx=\"${shape.r}\" $style/>"
            is Shape.Trace -> "<path d=\"${path(shape.cmds)}\" $style/>"
        }
    }

    fun sheet(pictos: List<Picto>): String {
        val cols = 8
        val rows = (pictos.size + cols - 1) / cols
        val cell = 120
        val sb = StringBuilder()
        sb.append("<svg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 ${cols * cell} ${rows * cell}\">")
        sb.append("<rect width=\"100%\" height=\"100%\" fill=\"#FFF4DC\"/>")
        pictos.forEachIndexed { i, p ->
            val x = i % cols * cell
            val y = i / cols * cell
            sb.append("<g transform=\"translate(${x + 10} $y)\">")
            sb.append("<rect width=\"100\" height=\"100\" fill=\"#FFFBF3\" stroke=\"#ddd\"/>")
            p.art.shapes.forEach { sb.append(svg(it)) }
            sb.append("<text x=\"50\" y=\"113\" font-size=\"11\" text-anchor=\"middle\" font-family=\"sans-serif\">${p.id}</text></g>")
        }
        return sb.append("</svg>").toString()
    }

    @Test
    fun `ecrit la planche des pictogrammes`() {
        val out = File("build/planche.svg")
        out.parentFile.mkdirs()
        out.writeText(sheet(Pictos.ALL))
    }

    private companion object {
        const val ROUND = "stroke-linecap=\"round\" stroke-linejoin=\"round\""
    }
}
