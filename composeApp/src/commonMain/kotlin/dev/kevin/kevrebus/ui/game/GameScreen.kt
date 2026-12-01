package dev.kevin.kevrebus.ui.game

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.kevin.kevrebus.game.GameEvent
import dev.kevin.kevrebus.game.GameMode
import dev.kevin.kevrebus.game.GameUiState
import dev.kevin.kevrebus.game.Overlay
import dev.kevin.kevrebus.presentation.game.GameViewModel
import dev.kevin.kevrebus.scene.BoardScene
import dev.kevin.kevrebus.ui.components.ScreenBackground
import dev.kevin.kit.ui.KeepScreenOn
import dev.kevin.kit.ui.PlatformBackHandler
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun GameScreen(
    mode: GameMode,
    viewModel: GameViewModel = koinViewModel { parametersOf(mode) },
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    KeepScreenOn()
    PlatformBackHandler(enabled = true) { viewModel.onBack() }
    GameScreenContent(state, viewModel.scene, viewModel::now, viewModel::onEvent, viewModel::starShown, viewModel::chestShown)
}

/**
 * L'écran de jeu. De haut en bas, toujours au même endroit : la barre du niveau, le bandeau de
 * conseil (hauteur fixe : le plateau ne bouge jamais), le plateau (rébus puis tuiles), puis les
 * trois outils sous le pouce.
 */
@Composable
fun GameScreenContent(
    state: GameUiState,
    scene: BoardScene,
    now: () -> Long,
    onEvent: (GameEvent) -> Unit,
    onStar: (Int) -> Unit = {},
    onChest: () -> Unit = {},
) {
    ScreenBackground(Modifier.testTag("ecran-partie")) {
        Column(Modifier.fillMaxSize()) {
            GameTopBar(state, onEvent)
            MessageStrip(state, onEvent)
            BoardView(
                state = state,
                scene = scene,
                now = now,
                onEvent = onEvent,
                modifier = Modifier.weight(1f).fillMaxWidth(),
            )
            GameToolBar(state, onEvent)
        }
        when (val overlay = state.overlay) {
            Overlay.None -> Unit
            Overlay.Pause -> PauseSheet(onEvent)
            is Overlay.Won -> WinOverlay(overlay, state.mode, state.game.rebus, onEvent, onStar, onChest)
            is Overlay.Lost -> LostOverlay(overlay, state.canUndo, onEvent)
        }
    }
}
