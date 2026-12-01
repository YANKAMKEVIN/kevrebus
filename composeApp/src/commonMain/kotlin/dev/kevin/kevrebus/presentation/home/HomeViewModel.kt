package dev.kevin.kevrebus.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.kevin.kevrebus.domain.campaign.Campaign
import dev.kevin.kevrebus.domain.campaign.Daily
import dev.kevin.kevrebus.domain.model.Progress
import dev.kevin.kevrebus.domain.usecase.ObserveProgressUseCase
import dev.kevin.kevrebus.domain.usecase.TodayUseCase
import dev.kevin.kevrebus.game.GameMode
import dev.kevin.kevrebus.presentation.AppConfig
import dev.kevin.kevrebus.presentation.navigation.AppNavigator
import dev.kevin.kevrebus.presentation.navigation.Route
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class HomeUiState(
    /** Prochain niveau du chemin. */
    val level: Int = 1,
    /** Monde (0..5) de ce niveau. */
    val world: Int = 0,
    /** Une partie est en cours sur ce niveau. */
    val inProgress: Boolean = false,
    val stars: Int = 0,
    /** Niveaux restants avant le prochain coffre. */
    val toChest: Int = Campaign.CHEST,
    /** Le proverbe du jour s'ouvre une fois les règles apprises. */
    val dailyOpen: Boolean = false,
    val dailyDone: Boolean = false,
    val streak: Int = 0,
    val version: String = "",
)

sealed interface HomeEvent {
    data object PlayClicked : HomeEvent

    data object DailyClicked : HomeEvent

    data object AlbumClicked : HomeEvent

    data object SettingsClicked : HomeEvent
}

class HomeViewModel(
    observeProgress: ObserveProgressUseCase,
    private val today: TodayUseCase,
    private val navigator: AppNavigator,
    private val config: AppConfig,
) : ViewModel() {
    private val progress = observeProgress()

    val state: StateFlow<HomeUiState> =
        progress
            .map(::toUiState)
            .stateIn(viewModelScope, SharingStarted.Eagerly, toUiState(progress.value))

    fun onEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.PlayClicked -> navigator.open(Route.Game(GameMode.Route(progress.value.level)))
            HomeEvent.DailyClicked -> if (state.value.dailyOpen) navigator.open(Route.Game(GameMode.Daily(today())))
            HomeEvent.AlbumClicked -> navigator.open(Route.Album)
            HomeEvent.SettingsClicked -> navigator.open(Route.Settings)
        }
    }

    private fun toUiState(p: Progress): HomeUiState {
        val day = today()
        return HomeUiState(
            level = p.level,
            world = Campaign.world(p.level),
            inProgress = p.run != null,
            stars = p.totalStars,
            toChest = Campaign.toNextChest(p.won),
            dailyOpen = p.level > DAILY_FROM,
            dailyDone = p.daily.lastWin == day,
            streak = Daily.liveStreak(day, p.daily.lastWin, p.daily.streak),
            version = config.version,
        )
    }

    companion object {
        /** Le proverbe du jour s'ouvre après ce niveau. */
        const val DAILY_FROM = 5
    }
}
