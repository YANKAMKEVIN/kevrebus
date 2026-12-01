package dev.kevin.kevrebus.domain

import dev.kevin.kevrebus.art.Farm
import dev.kevin.kevrebus.art.Home
import dev.kevin.kevrebus.domain.content.word
import dev.kevin.kevrebus.domain.model.MoveEvent
import dev.kevin.kevrebus.domain.model.MoveResult
import dev.kevin.kevrebus.domain.model.Status
import dev.kevin.kevrebus.domain.model.Tile
import dev.kevin.kevrebus.domain.model.TileMode
import dev.kevin.kevrebus.domain.rules.Dealer
import dev.kevin.kevrebus.domain.rules.Rules
import dev.kevin.kevrebus.place
import dev.kevin.kevrebus.tile
import dev.kevin.kevrebus.write
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertTrue

class RulesTest {
    private val chapeau = word("Sapo", "CHA" to Farm.CHAT, "PEAU" to Home.POT)
    private val tiles = listOf(Tile(0, "POT"), Tile(1, "PEAU"), Tile(2, "CHA"), Tile(3, "PEAU"))
    private val start = Rules.initial(chapeau, tiles)

    @Test
    fun `une tuile touchee va dans la premiere case vide`() {
        val r = assertIs<MoveResult.Moved>(Rules.place(start, 2))
        assertEquals(listOf(2, null), r.state.placed)
        assertEquals(listOf(MoveEvent.Placed(2, 0)), r.events)
        // Une tuile déjà posée ou inconnue ne fait rien.
        assertEquals(MoveResult.Ignored, Rules.place(r.state, 2))
        assertEquals(MoveResult.Ignored, Rules.place(r.state, 42))
    }

    @Test
    fun `la bonne reponse gagne`() {
        val r = assertIs<MoveResult.Moved>(Rules.place(start.place(2), 1))
        assertEquals(Status.WON, r.state.status)
        assertEquals(MoveEvent.Solved, r.events.last())
        assertEquals(MoveResult.Ignored, Rules.place(r.state, 3))
        assertEquals(MoveResult.Ignored, Rules.remove(r.state, 0))
    }

    @Test
    fun `une reponse fausse montre les morceaux faux puis se reprend`() {
        val r = assertIs<MoveResult.Moved>(Rules.place(start.place(2), 0))
        assertEquals(listOf(1), r.state.wrong)
        assertEquals(MoveEvent.Wrong(listOf(1)), r.events.last())
        // Plus de case vide : une nouvelle tuile ne se pose pas.
        assertEquals(MoveResult.Ignored, Rules.place(r.state, 1))
        val retried = assertIs<MoveResult.Moved>(Rules.retry(r.state))
        assertEquals(listOf(2, null), retried.state.placed)
        assertEquals(emptyList(), retried.state.wrong)
        assertEquals(MoveResult.Ignored, Rules.retry(retried.state))
    }

    @Test
    fun `toucher une case pleine reprend sa tuile`() {
        val s = start.place(1, 2)
        val r = assertIs<MoveResult.Moved>(Rules.remove(s, 0))
        assertEquals(listOf(null, 2), r.state.placed)
        assertEquals(listOf(MoveEvent.Removed(1, 0)), r.events)
        assertEquals(MoveResult.Ignored, Rules.remove(r.state, 0))
        assertEquals(MoveResult.Ignored, Rules.remove(r.state, 9))
        // La case libérée est la prochaine remplie.
        assertEquals(listOf(3, 2), r.state.place(3).placed)
    }

    @Test
    fun `l'indice revele un morceau qui ne bouge plus`() {
        val s = start.place(1, 2)
        val r = assertIs<MoveResult.Moved>(Rules.reveal(s, 0))
        // La tuile « PEAU » mal placée revient, « CHA » quitte la case 1 pour la case 0.
        assertEquals(listOf(2, null), r.state.placed)
        assertEquals(setOf(0), r.state.locked)
        assertEquals(MoveResult.Ignored, Rules.remove(r.state, 0))
        assertEquals(MoveResult.Ignored, Rules.reveal(r.state, 0))
        assertEquals(MoveResult.Ignored, Rules.reveal(r.state, 7))
        val won = assertIs<MoveResult.Moved>(Rules.reveal(r.state, 1))
        assertEquals(Status.WON, won.state.status)
    }

    @Test
    fun `la main du tutoriel montre la bonne tuile`() {
        assertEquals(2, Rules.nextRight(start))
        assertEquals(1, Rules.nextRight(start.place(2)))
        assertNull(Rules.nextRight(start.place(2, 1)))
    }

    @Test
    fun `en lettres il y a une case par lettre`() {
        val bebe = word("bebe", "BÉ" to 'B', "BÉ" to 'B', mode = TileMode.LETTER)
        val dealt = Dealer.deal(bebe, 7, 8)
        assertEquals(8, dealt.size)
        val s = Rules.initial(bebe, dealt)
        assertEquals(4, s.slots.size)
        val done = s.write("B", "É", "B", "É")
        assertEquals(Status.WON, done.status)
        assertTrue(s.tile("B") in s.tiles.map { it.id })
    }
}
