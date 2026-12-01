package dev.kevin.kevrebus.art

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ArtTest {
    @Test
    fun `les pictogrammes ont des identifiants uniques et restent dans leur cadre`() {
        val ids = Pictos.ALL.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertTrue(Pictos.ALL.size >= 100)
        Pictos.ALL.forEach { p ->
            assertTrue(p.art.shapes.isNotEmpty(), p.id)
            assertTrue(p.words.isNotEmpty() && p.sound.isNotEmpty() && p.label.isNotEmpty(), p.id)
            p.art.shapes.forEach { s ->
                val b = s.bounds()
                assertTrue(b[0] >= -8 && b[1] >= -8 && b[2] <= 108 && b[3] <= 108, "${p.id} déborde : ${b.toList()}")
            }
        }
        assertNotNull(Pictos.byId("chat"))
        assertNull(Pictos.byId("licorne"))
    }

    @Test
    fun `le lecteur de traces comprend M L Q C Z`() {
        val cmds = PathParser.parse("M0 0 L10 0 Q10 10 0 10 C1 2 3 4 5 6 Z")
        assertEquals(
            listOf(Cmd.Move(0f, 0f), Cmd.To(10f, 0f), Cmd.Quad(10f, 10f, 0f, 10f), Cmd.Cubic(1f, 2f, 3f, 4f, 5f, 6f), Cmd.Close),
            cmds,
        )
        assertFailsWith<IllegalArgumentException> { PathParser.parse("L0 0") }
        assertFailsWith<IllegalArgumentException> { PathParser.parse("M0") }
    }

    @Test
    fun `un dessin se deplace se reduit et se retourne`() {
        val s =
            sketch {
                circle(10, 20, 5, Ink.RED)
                oval(0, 0, 20, 10, Ink.BLUE)
                box(0, 0, 10, 10, Ink.GREEN, 2)
                line("M0 0 L10 0", width = 2)
            }
        val moved = s.moved(10f, 10f, 0.5f)
        assertEquals(Shape.Circle(15f, 20f, 2.5f, Ink.RED, Paint.Filled), moved.shapes[0])
        val mirrored = s.mirrored()
        assertEquals(Shape.Circle(90f, 20f, 5f, Ink.RED, Paint.Filled), mirrored.shapes[0])
        assertEquals(Shape.Oval(80f, 0f, 20f, 10f, Ink.BLUE, Paint.Filled), mirrored.shapes[1])
        val line = moved.shapes[3] as Shape.Trace
        assertEquals(Paint.Line(1f), line.paint)
        assertEquals(listOf(Cmd.Move(10f, 10f), Cmd.To(15f, 10f)), line.cmds)
    }
}
