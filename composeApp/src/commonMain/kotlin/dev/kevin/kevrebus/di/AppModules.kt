package dev.kevin.kevrebus.di

import dev.kevin.kevrebus.data.repository.ProgressRepositoryImpl
import dev.kevin.kevrebus.data.time.SystemCalendar
import dev.kevin.kevrebus.domain.repository.Calendar
import dev.kevin.kevrebus.domain.repository.ProgressRepository
import dev.kevin.kevrebus.domain.usecase.ObserveProgressUseCase
import dev.kevin.kevrebus.domain.usecase.RecordDailyWinUseCase
import dev.kevin.kevrebus.domain.usecase.RecordWinUseCase
import dev.kevin.kevrebus.domain.usecase.ResetProgressUseCase
import dev.kevin.kevrebus.domain.usecase.SaveDailyRunUseCase
import dev.kevin.kevrebus.domain.usecase.SaveRunUseCase
import dev.kevin.kevrebus.domain.usecase.TodayUseCase
import dev.kevin.kevrebus.domain.usecase.UpdateSettingsUseCase
import dev.kevin.kevrebus.game.GameDeps
import dev.kevin.kevrebus.game.GameMode
import dev.kevin.kevrebus.presentation.AppConfig
import dev.kevin.kevrebus.presentation.AppController
import dev.kevin.kevrebus.presentation.GameClock
import dev.kevin.kevrebus.presentation.album.AlbumViewModel
import dev.kevin.kevrebus.presentation.feedback.GameFeedback
import dev.kevin.kevrebus.presentation.game.GameViewModel
import dev.kevin.kevrebus.presentation.home.HomeViewModel
import dev.kevin.kevrebus.presentation.navigation.AppNavigator
import dev.kevin.kevrebus.presentation.settings.SettingsViewModel
import dev.kevin.kevrebus.scene.Timing
import dev.kevin.kit.i18n.LanguagePreference
import dev.kevin.kit.ui.PlatformServices
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/** Services du système fournis par la plateforme (stockage, vibrations, sons) et réglages de lancement. */
fun platformModule(
    services: PlatformServices,
    config: AppConfig,
): Module =
    module {
        single { services }
        single { services.store }
        single { LanguagePreference(services.store) }
        single { services.haptics }
        single { services.sounds }
        single { config }
    }

val dataModule: Module =
    module {
        single<ProgressRepository> { ProgressRepositoryImpl(get()) }
        single<Calendar> { SystemCalendar() }
    }

val domainModule: Module =
    module {
        factory { ObserveProgressUseCase(get()) }
        factory { SaveRunUseCase(get()) }
        factory { SaveDailyRunUseCase(get()) }
        factory { RecordWinUseCase(get()) }
        factory { RecordDailyWinUseCase(get()) }
        factory { UpdateSettingsUseCase(get()) }
        factory { ResetProgressUseCase(get()) }
        factory { TodayUseCase(get()) }
    }

val presentationModule: Module =
    module {
        single { AppNavigator() }
        single { GameClock() }
        single {
            val progress = get<ObserveProgressUseCase>()
            GameFeedback(get(), get()) { progress().value.settings }
        }
        single { AppController(get(), get(), get()) }
        factory {
            val clock = get<GameClock>()
            GameDeps(
                observeProgress = get(),
                saveRun = get(),
                saveDailyRun = get(),
                recordWin = get(),
                recordDailyWin = get(),
                feedback = get<GameFeedback>(),
                timing = if (get<AppConfig>().fast) Timing.INSTANT else Timing(),
                clock = clock::now,
            )
        }
        viewModel { HomeViewModel(get(), get(), get(), get()) }
        viewModel { SettingsViewModel(get(), get(), get(), get(), get()) }
        viewModel { AlbumViewModel(get(), get()) }
        viewModel { (mode: GameMode) -> GameViewModel(mode, get(), get(), get(), get()) }
    }

/** Tous les modules de l'appli. */
fun appModules(
    services: PlatformServices,
    config: AppConfig,
): List<Module> = listOf(platformModule(services, config), dataModule, domainModule, presentationModule)
