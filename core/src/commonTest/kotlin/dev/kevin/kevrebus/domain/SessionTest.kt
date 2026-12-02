package dev.kevin.kevrebus.domain

import dev.kevin.kevrebus.art.Farm
import dev.kevin.kevrebus.art.Home
import dev.kevin.kevrebus.domain.content.ProverbsRiddles
import dev.kevin.kevrebus.domain.content.word
import dev.kevin.kevrebus.domain.model.MoveResult
import dev.kevin.kevrebus.domain.model.Puzzle
import dev.kevin.kevrebus.domain.model.Status
import dev.kevin.kevrebus.domain.model.Tile
import dev.kevin.kevrebus.domain.session.GameSession
import dev.kevin.kevrebus.domain.session.Hint
import dev.kevin.kevrebus.domain.session.HintText
import dev.kevin.kevrebus.domain.session.Move
import dev.kevin.kevrebus.domain.session.SavedRun
import dev.kevin.kevrebus.domain.text.HintVoices
import dev.kevin.kit.i18n.AppLanguage
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertTrue

class SessionTest {
    private val puzzle =
        Puzzle(
            word("Sapo", "CHA" to Farm.CHAT, "PEAU" to Home.POT),
            listOf(Tile(0, "POT"), Tile(1, "PEAU"), Tile(2, "CHA")),
        )

    @Test
    fun `sans erreur ni indice c'est trois etoiles`() {
        val s = GameSession(puzzle)
        s.tapTile(2)
        s.tapTile(1)
        assertEquals(Status.WON, s.state.status)
        assertEquals(3, s.stars())
        assertFalse(s.canUndo)
        assertNull(s.hint())
    }

    @Test
    fun `une erreur coute une etoile un indice deux`() {
        val s = GameSession(puzzle)
        s.tapTile(2)
        s.tapTile(0)
        assertEquals(1, s.errors)
        assertIs<MoveResult.Moved>(s.retry())
        s.tapTile(1)
        assertEquals(2, s.stars())
        val h = GameSession(puzzle)
        h.hint()
        h.tapTile(2)
        h.tapTile(1)
        assertEquals(1, h.stars())
    }

    @Test
    fun `annuler retire le dernier geste`() {
        val s = GameSession(puzzle)
        assertFalse(s.undo())
        s.tapTile(0)
        s.tapSlot(0)
        s.tapTile(2)
        assertTrue(s.undo())
        assertEquals(listOf(null, null), s.state.placed)
        assertEquals(listOf(Move.place(0), Move.remove(0)), s.moves)
        s.restart()
        assertEquals(emptyList(), s.moves)
    }

    @Test
    fun `l'indice explique d'abord puis revele`() {
        val s = GameSession(puzzle)
        s.tapTile(1)
        val (first, none) = s.hint()!!
        val explain = assertIs<Hint.Explain>(first)
        assertEquals(0, explain.part)
        assertNull(none)
        assertEquals("Un chat : lis à voix haute et garde le son, pas l'orthographe.", french(explain))
        val (second, moved) = s.hint()!!
        assertEquals(Hint.Reveal(0), second)
        assertIs<MoveResult.Moved>(moved)
        assertEquals(setOf(0), s.state.locked)
        // Après une révélation, on ne peut plus annuler ce qui précède.
        assertFalse(s.canUndo)
        assertEquals(2, s.hints)
        assertEquals(listOf(Move.place(1), Move.reveal(0)), s.moves)
    }

    @Test
    fun `une partie sauvegardee reprend a l'identique`() {
        val s = GameSession(puzzle)
        s.tapTile(1)
        s.hint()
        s.hint()
        val saved = s.snapshot()
        assertEquals(SavedRun(listOf(1, Move.reveal(0)), 0, 2, listOf(0)), saved)
        val again = GameSession(puzzle, saved)
        assertEquals(s.state, again.state)
        assertEquals(2, again.hints)
        // Une sauvegarde abîmée s'arrête au premier coup impossible.
        val broken = GameSession(puzzle, SavedRun(listOf(2, 2, 1), explained = listOf(0, 9)))
        assertEquals(listOf(2, null), broken.state.placed)
        assertEquals(listOf(0), broken.snapshot().explained)
    }

    @Test
    fun `les indices parlent de lettres de nombres et de devinettes`() {
        val ciel = ProverbsRiddles.ALL.first()
        val text = french(HintText.explain(ciel, ciel.hiddenParts.first()))
        assertEquals("Une scie puis la lettre L (« elle ») : dis-le vite, tu entends le mot caché, écrit autrement.", text)
        val fumee = ProverbsRiddles.ALL[1]
        assertTrue(french(HintText.explain(fumee, fumee.hiddenParts[1])).startsWith("Le nombre 100 (« cent »)"))
        assertTrue("ce que montre" in french(HintText.explain(fumee, fumee.hiddenParts[0])))
    }

    private fun french(hint: Hint.Explain): String = HintVoices.of(AppLanguage.FRENCH).explain(hint)
}
