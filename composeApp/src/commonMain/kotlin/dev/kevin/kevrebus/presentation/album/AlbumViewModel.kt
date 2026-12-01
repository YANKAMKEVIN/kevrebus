package dev.kevin.kevrebus.presentation.album

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.kevin.kevrebus.domain.campaign.Campaign
import dev.kevin.kevrebus.domain.model.Progress
import dev.kevin.kevrebus.domain.model.Rebus
import dev.kevin.kevrebus.domain.model.RebusKind
import dev.kevin.kevrebus.domain.usecase.ObserveProgressUseCase
import dev.kevin.kevrebus.presentation.navigation.AppNavigator
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/** Un monde du carnet. */
data class WorldCard(
    val index: Int,
    /** Niveaux gagnés dans ce monde (0..20). */
    val won: Int,
    val stars: Int,
    /** Les vingt niveaux sont gagnés. */
    val done: Boolean,
    /** Monde en cours. */
    val current: Boolean,
)

data class AlbumUiState(
    val worlds: List<WorldCard> = emptyList(),
    val stars: Int = 0,
    val bestStreak: Int = 0,
    /** Niveaux gagnés au-delà du chemin. */
    val beyond: Int = 0,
    /** Les proverbes trouvés sur le chemin, dans l'ordre, avec leur sens et leur origine. */
    val proverbs: List<Rebus> = emptyList(),
)

class AlbumViewModel(
    observeProgress: ObserveProgressUseCase,
    private val navigator: AppNavigator,
) : ViewModel() {
    private val progress = observeProgress()

    val state: StateFlow<AlbumUiState> =
        progress
            .map(::toUiState)
            .stateIn(viewModelScope, SharingStarted.Eagerly, toUiState(progress.value))

    fun onBack() = navigator.back()

    private fun toUiState(p: Progress): AlbumUiState {
        val worlds =
            (0 until Campaign.WORLDS).map { i ->
                val from = i * Campaign.WORLD
                val won = (p.won - from).coerceIn(0, Campaign.WORLD)
                WorldCard(
                    index = i,
                    won = won,
                    stars =
                        p.stars
                            .drop(from)
                            .take(Campaign.WORLD)
                            .sum(),
                    done = won == Campaign.WORLD,
                    current = Campaign.world(p.level) == i && p.level <= Campaign.LEVELS,
                )
            }
        val proverbs =
            (1..p.won.coerceAtMost(Campaign.LEVELS))
                .map { Campaign.rebus(it) }
                .filter { it.kind == RebusKind.PROVERB }
        return AlbumUiState(worlds, p.totalStars, p.daily.bestStreak, (p.won - Campaign.LEVELS).coerceAtLeast(0), proverbs)
    }
}
