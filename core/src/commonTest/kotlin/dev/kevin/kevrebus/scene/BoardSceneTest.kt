package dev.kevin.kevrebus.scene

import dev.kevin.kevrebus.art.Farm
import dev.kevin.kevrebus.art.Home
import dev.kevin.kevrebus.domain.content.word
import dev.kevin.kevrebus.domain.model.MoveResult
import dev.kevin.kevrebus.domain.model.Puzzle
import dev.kevin.kevrebus.domain.model.Tile
import dev.kevin.kevrebus.domain.rules.Rules
import dev.kevin.kevrebus.place
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertTrue

class BoardSceneTest {
    private val puzzle =
        Puzzle(word("Sapo", "CHA" to Farm.CHAT, "PEAU" to Home.POT), listOf(Tile(0, "POT"), Tile(1, "PEAU"), Tile(2, "CHA")))
    private val timing = Timing()
    private val start = Rules.initial(puzzle.rebus, puzzle.tiles)

    @Test
    fun `une tuile vole du plateau vers sa case`() {
        val scene = BoardScene(puzzle, timing).also { it.reset(start) }
        assertFalse(scene.animating(0))
        val r = assertIs<MoveResult.Moved>(Rules.place(start, 2))
        val cues = scene.apply(r.events, 1_000)
        assertEquals(listOf(Cue(1_000, CueKind.PLACE, 0)), cues)
        assertEquals(TilePose(-1, 0, 0f), scene.tile(2, 1_000))
        assertEquals(0.5f, scene.tile(2, 1_000 + timing.flyMs / 2).progress)
        assertEquals(TilePose(-1, 0, 1f), scene.tile(2, 5_000))
        assertTrue(scene.animating(1_100))
        assertFalse(scene.animating(1_000 + timing.flyMs))
    }

    @Test
    fun `une erreur secoue les morceaux faux apres le vol`() {
        val scene = BoardScene(puzzle, timing).also { it.reset(start) }
        val r = assertIs<MoveResult.Moved>(Rules.place(start.place(2), 0))
        val cues = scene.apply(r.events, 0)
        assertEquals(CueKind.WRONG, cues.last().kind)
        assertEquals(-1f, scene.shake(1, 0))
        assertTrue(scene.shake(1, timing.flyMs + 10) in 0f..1f)
        assertEquals(-1f, scene.shake(0, timing.flyMs + 10))
        assertEquals(-1f, scene.shake(1, 10_000))
    }

    @Test
    fun `une tuile reprise d'une case part de cette case`() {
        val scene = BoardScene(puzzle, timing)
        val s = start.place(1, 2)
        scene.reset(s)
        assertEquals(TilePose(1, 1, 1f), scene.tile(2, 0))
        val r = assertIs<MoveResult.Moved>(Rules.reveal(s, 0))
        scene.reveal(0, 100)
        scene.apply(r.events, 100)
        assertEquals(1, scene.tile(2, 100).from)
        assertEquals(0, scene.tile(2, 100).to)
        assertEquals(TilePose(0, -1, 0f), scene.tile(1, 100))
        assertEquals(-1f, scene.revealed(0, 100))
        assertEquals(1f, scene.revealed(0, 10_000))
        assertEquals(-1f, scene.revealed(1, 10_000))
    }

    @Test
    fun `la victoire lance une vague case apres case`() {
        val scene = BoardScene(puzzle, timing).also { it.reset(start) }
        val r = assertIs<MoveResult.Moved>(Rules.place(start.place(2), 1))
        val cues = scene.apply(r.events, 0)
        assertEquals(CueKind.SOLVED, cues.last().kind)
        val t = timing.flyMs + timing.waveGapMs / 2
        assertTrue(scene.wave(0, t) >= 0f)
        assertEquals(-1f, scene.wave(1, t))
        assertEquals(1f, scene.wave(1, 10_000))
        val done = BoardScene(puzzle, Timing.INSTANT).also { it.reset(r.state) }
        assertEquals(1f, done.wave(0, 0))
        assertFalse(done.animating(0))
    }
}
