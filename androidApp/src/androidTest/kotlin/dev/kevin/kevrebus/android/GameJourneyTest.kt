package dev.kevin.kevrebus.android

import android.content.Intent
import android.graphics.Bitmap
import android.os.SystemClock
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasScrollAction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import dev.kevin.kevrebus.domain.campaign.Campaign
import dev.kevin.kevrebus.domain.model.GameState
import dev.kevin.kevrebus.domain.model.MoveResult
import dev.kevin.kevrebus.domain.model.Puzzle
import dev.kevin.kevrebus.domain.model.slots
import dev.kevin.kevrebus.domain.rules.Rules
import dev.kevin.kit.i18n.AppLanguage
import dev.kevin.kit.i18n.LanguagePreference
import dev.kevin.kit.ui.AndroidStore
import org.junit.After
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

/**
 * Parcours complet sur un vrai Android : accueil, premier niveau gagné en un geste, niveaux suivants,
 * case vidée, réponse fausse annulée, retour système (pause), reprise après fermeture, carnet et réglages.
 * Mesure le temps jusqu'au premier geste et prend une capture à chaque étape (récupérées par la CI).
 */
@RunWith(AndroidJUnit4::class)
class GameJourneyTest {
    @get:Rule
    val rule = createEmptyComposeRule()

    private lateinit var scenario: ActivityScenario<MainActivity>
    private val instrumentation = InstrumentationRegistry.getInstrumentation()
    private val context = instrumentation.targetContext
    private var launchedAt = 0L

    @Before
    fun launch() {
        context
            .getSharedPreferences("kevrebus", 0)
            .edit()
            .clear()
            .commit()
        // Les émulateurs de CI sont en anglais : on joue en français, comme le vérifie ce parcours.
        LanguagePreference(AndroidStore(context, "kevrebus")).select(AppLanguage.FRENCH)
        launchedAt = SystemClock.elapsedRealtime()
        scenario = ActivityScenario.launch(Intent(context, MainActivity::class.java).putExtra(MainActivity.EXTRA_FAST, true))
    }

    @After
    fun close() = scenario.close()

    private fun ComposeTestRule.exists(tag: String) = onAllNodes(hasTestTag(tag)).fetchSemanticsNodes().isNotEmpty()

    private fun ComposeTestRule.waitTag(tag: String) = waitUntil(TIMEOUT) { exists(tag) }

    private fun ComposeTestRule.waitGone(tag: String) = waitUntil(TIMEOUT) { !exists(tag) }

    private fun ComposeTestRule.tap(tag: String) {
        waitTag(tag)
        // Un bouton au bas d'un écran qui défile doit d'abord être amené à l'écran.
        if (onAllNodes(hasTestTag(tag) and hasAnyAncestor(hasScrollAction())).fetchSemanticsNodes().isNotEmpty()) {
            onNodeWithTag(tag).performScrollTo()
        }
        onNodeWithTag(tag).performClick()
        waitForIdle()
    }

    private fun capture(name: String) {
        rule.waitForIdle()
        val shot: Bitmap = instrumentation.uiAutomation.takeScreenshot() ?: return
        val dir = File(context.getExternalFilesDir(null), "captures").apply { mkdirs() }
        File(dir, "$name.png").outputStream().use { shot.compress(Bitmap.CompressFormat.PNG, PNG_QUALITY, it) }
    }

    /** Les tuiles à toucher, dans l'ordre, pour résoudre [puzzle]. */
    private fun solution(puzzle: Puzzle): List<Int> {
        var state = Rules.initial(puzzle.rebus, puzzle.tiles)
        val moves = ArrayList<Int>()
        while (!state.full) {
            val id = checkNotNull(Rules.nextRight(state))
            moves += id
            state = moved(Rules.place(state, id))
        }
        return moves
    }

    /** Des tuiles qui remplissent toutes les cases avec une réponse fausse (un piège dans la première case). */
    private fun losingLine(puzzle: Puzzle): List<Int>? {
        var state = Rules.initial(puzzle.rebus, puzzle.tiles)
        val trap = puzzle.tiles.firstOrNull { it.text != state.slots.first().text } ?: return null
        val moves = mutableListOf(trap.id)
        state = moved(Rules.place(state, trap.id))
        while (!state.full) {
            val id = Rules.nextRight(state) ?: puzzle.tiles.first { state.isFree(it.id) }.id
            moves += id
            state = moved(Rules.place(state, id))
        }
        return moves.takeIf { state.wrong.isNotEmpty() }
    }

    private fun moved(result: MoveResult): GameState = (result as MoveResult.Moved).state

    private fun win(number: Int) {
        solution(Campaign.puzzle(number)).forEach { rule.tap("tuile-$it") }
        rule.waitTag("victoire")
    }

    /** Une tuile qui ne va pas dans la première case. */
    private fun trap(puzzle: Puzzle): Int {
        val want =
            puzzle.rebus
                .slots()
                .first()
                .text
        return puzzle.tiles.first { it.text != want }.id
    }

    private fun next() {
        rule.tap("suivant")
        rule.waitGone("victoire")
    }

    @Test
    fun deLAccueilAuSixiemeNiveau() {
        firstGesture()
        lessons()
        failThenUndo()
        pauseThenResume()
        albumAndSettings()
    }

    /** Premier geste : accueil, un bouton, le plateau. Moins de dix secondes, deux écrans. */
    private fun firstGesture() {
        rule.waitTag("ecran-accueil")
        capture("01-accueil")
        rule.tap("jouer")
        val first = solution(Campaign.puzzle(1)).first()
        rule.waitTag("tuile-$first")
        val firstGesture = SystemClock.elapsedRealtime() - launchedAt
        assertTrue("Premier geste possible après $firstGesture ms", firstGesture < FIRST_GESTURE_MS)
        capture("02-niveau-1")
        rule.tap("tuile-$first")
        rule.waitTag("victoire")
        capture("03-victoire")
        next()
    }

    /** Niveau 2 : une tuile posée se reprend d'un toucher sur sa case. Puis les leçons suivantes. */
    private fun lessons() {
        val trap = trap(Campaign.puzzle(2))
        rule.tap("tuile-$trap")
        capture("04-case-pleine")
        rule.tap("case-0")
        rule.waitTag("tuile-$trap")
        win(2)
        next()
        win(LAST_LESSON - 1)
        next()
        capture("05-niveau-4")
        win(LAST_LESSON)
        next()
    }

    /** Niveau 5 : réponse fausse, expliquée, annulée d'un toucher. */
    private fun failThenUndo() {
        val five = Campaign.puzzle(LOSS_LEVEL)
        checkNotNull(losingLine(five)).forEach { rule.tap("tuile-$it") }
        rule.waitTag("echec")
        capture("06-echec")
        rule.tap("annuler-dernier")
        rule.waitGone("echec")
        if (five.rebus.slots().size > 1) rule.tap("recommencer")
        win(LOSS_LEVEL)
        next()
    }

    /** Niveau 6 : une tuile, retour système (pause), puis l'appli se ferme et reprend la partie. */
    private fun pauseThenResume() {
        val six = solution(Campaign.puzzle(LOSS_LEVEL + 1))
        rule.tap("tuile-${six.first()}")
        scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        rule.waitTag("pause-fenetre")
        capture("07-pause")
        rule.tap("accueil")
        rule.waitTag("ecran-accueil")
        capture("08-accueil-en-cours")
        scenario.recreate()
        rule.waitTag("ecran-accueil")
        rule.tap("jouer")
        rule.waitTag("ecran-partie")
        assertTrue("La partie en cours a repris", !rule.exists("tuile-${six.first()}"))
        capture("09-reprise")
        six.drop(1).forEach { rule.tap("tuile-$it") }
        rule.waitTag("victoire")
        rule.tap("victoire-accueil")
        rule.waitTag("ecran-accueil")
    }

    /** Carnet des proverbes et réglages. */
    private fun albumAndSettings() {
        rule.tap("carnet")
        rule.waitTag("ecran-carnet")
        capture("10-carnet")
        rule.tap("retour")
        rule.waitTag("ecran-accueil")
        rule.tap("reglages")
        rule.waitTag("ecran-reglages")
        capture("11-reglages")
        rule.tap("retour")
        rule.waitTag("ecran-accueil")
    }

    private companion object {
        const val TIMEOUT = 30_000L
        const val PNG_QUALITY = 100
        const val FIRST_GESTURE_MS = 10_000L
        const val LAST_LESSON = 4
        const val LOSS_LEVEL = 5
    }
}
