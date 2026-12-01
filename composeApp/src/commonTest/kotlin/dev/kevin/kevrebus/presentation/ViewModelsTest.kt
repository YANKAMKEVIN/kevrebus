package dev.kevin.kevrebus.presentation

import dev.kevin.kevrebus.domain.campaign.Campaign
import dev.kevin.kevrebus.domain.model.DailyProgress
import dev.kevin.kevrebus.domain.model.Progress
import dev.kevin.kevrebus.domain.repository.Calendar
import dev.kevin.kevrebus.domain.session.SavedRun
import dev.kevin.kevrebus.domain.usecase.ObserveProgressUseCase
import dev.kevin.kevrebus.domain.usecase.RecordDailyWinUseCase
import dev.kevin.kevrebus.domain.usecase.RecordWinUseCase
import dev.kevin.kevrebus.domain.usecase.ResetProgressUseCase
import dev.kevin.kevrebus.domain.usecase.SaveDailyRunUseCase
import dev.kevin.kevrebus.domain.usecase.SaveRunUseCase
import dev.kevin.kevrebus.domain.usecase.TodayUseCase
import dev.kevin.kevrebus.domain.usecase.UpdateSettingsUseCase
import dev.kevin.kevrebus.game.GameDeps
import dev.kevin.kevrebus.game.GameEvent
import dev.kevin.kevrebus.game.GameMode
import dev.kevin.kevrebus.game.Overlay
import dev.kevin.kevrebus.presentation.album.AlbumViewModel
import dev.kevin.kevrebus.presentation.feedback.Sounds
import dev.kevin.kevrebus.presentation.game.GameViewModel
import dev.kevin.kevrebus.presentation.home.HomeEvent
import dev.kevin.kevrebus.presentation.home.HomeViewModel
import dev.kevin.kevrebus.presentation.navigation.AppNavigator
import dev.kevin.kevrebus.presentation.navigation.Route
import dev.kevin.kevrebus.presentation.settings.SettingsEvent
import dev.kevin.kevrebus.presentation.settings.SettingsViewModel
import dev.kevin.kevrebus.scene.Timing
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertTrue

class ViewModelsTest {
    private val day = 20_000L
    private val calendar = Calendar { day }
    private val navigator = AppNavigator()
    private val config = AppConfig(fast = true, version = "1.2.3")

    private fun home(repo: FakeProgressRepository) = HomeViewModel(ObserveProgressUseCase(repo), TodayUseCase(calendar), navigator, config)

    private fun game(
        repo: FakeProgressRepository,
        mode: GameMode,
        sounds: RecordingSounds = RecordingSounds(),
    ): GameViewModel {
        val feedback = feedbackFor(repo, sounds)
        val clock = GameClock()
        val deps =
            GameDeps(
                observeProgress = ObserveProgressUseCase(repo),
                saveRun = SaveRunUseCase(repo),
                saveDailyRun = SaveDailyRunUseCase(repo),
                recordWin = RecordWinUseCase(repo),
                recordDailyWin = RecordDailyWinUseCase(repo),
                feedback = feedback,
                timing = Timing.INSTANT,
                clock = clock::now,
            )
        return GameViewModel(mode, deps, navigator, feedback, clock)
    }

    @Test
    fun `l'accueil d'un nouveau joueur propose le niveau 1 et ferme le proverbe du jour`() =
        withMain {
            val vm = home(FakeProgressRepository())
            val s = vm.state.value
            assertEquals(1, s.level)
            assertEquals(0, s.world)
            assertFalse(s.inProgress)
            assertFalse(s.dailyOpen)
            assertEquals(Campaign.CHEST, s.toChest)
            assertEquals("1.2.3", s.version)
            vm.onEvent(HomeEvent.DailyClicked)
            assertEquals(Route.Home, navigator.current)
            vm.onEvent(HomeEvent.PlayClicked)
            assertEquals(Route.Game(GameMode.Route(1)), navigator.current)
        }

    @Test
    fun `l'accueil suit la progression - partie en cours et etoiles et coffre et serie`() =
        withMain {
            val repo =
                FakeProgressRepository(
                    Progress(
                        level = 14,
                        stars = List(13) { 2 },
                        run = SavedRun(listOf(1)),
                        daily = DailyProgress(lastWin = day - 1, streak = 4, bestStreak = 6),
                    ),
                )
            val vm = home(repo)
            val s = vm.state.value
            assertEquals(14, s.level)
            assertEquals(0, s.world)
            assertTrue(s.inProgress)
            assertEquals(26, s.stars)
            assertEquals(7, s.toChest)
            assertTrue(s.dailyOpen)
            assertFalse(s.dailyDone)
            assertEquals(4, s.streak)
            vm.onEvent(HomeEvent.DailyClicked)
            assertEquals(Route.Game(GameMode.Daily(day)), navigator.current)
            navigator.home()
            vm.onEvent(HomeEvent.AlbumClicked)
            assertEquals(Route.Album, navigator.current)
            navigator.home()
            vm.onEvent(HomeEvent.SettingsClicked)
            assertEquals(Route.Settings, navigator.current)
        }

    @Test
    fun `une serie interrompue retombe a zero et le proverbe du jour trouve se ferme`() =
        withMain {
            val broken = home(FakeProgressRepository(Progress(level = 9, daily = DailyProgress(lastWin = day - 3, streak = 5))))
            assertEquals(0, broken.state.value.streak)
            val done = home(FakeProgressRepository(Progress(level = 9, daily = DailyProgress(lastWin = day, streak = 5))))
            assertTrue(done.state.value.dailyDone)
            assertEquals(5, done.state.value.streak)
        }

    @Test
    fun `les reglages s'ecrivent tout de suite et l'effacement demande deux touchers`() =
        withMain {
            val repo = FakeProgressRepository(Progress(level = 8, stars = List(7) { 3 }))
            navigator.open(Route.Settings)
            val vm =
                SettingsViewModel(ObserveProgressUseCase(repo), UpdateSettingsUseCase(repo), ResetProgressUseCase(repo), navigator, config)
            vm.onEvent(SettingsEvent.MusicChanged(0.2f))
            vm.onEvent(SettingsEvent.SfxChanged(7f))
            vm.onEvent(SettingsEvent.HapticsToggled)
            assertEquals(0.2f, vm.state.value.music)
            assertEquals(1f, vm.state.value.sfx)
            assertFalse(vm.state.value.haptics)
            vm.onEvent(SettingsEvent.ResetClicked)
            assertTrue(vm.state.value.isResetArmed)
            assertEquals(8, repo.progress.value.level)
            vm.onEvent(SettingsEvent.ResetClicked)
            assertFalse(vm.state.value.isResetArmed)
            assertEquals(1, repo.progress.value.level)
            assertFalse(repo.progress.value.settings.haptics)
            vm.onEvent(SettingsEvent.BackClicked)
            assertEquals(Route.Home, navigator.current)
        }

    @Test
    fun `le carnet marque les mondes finis et liste les proverbes trouves`() =
        withMain {
            val repo = FakeProgressRepository(Progress(level = 44, stars = List(43) { 3 }, daily = DailyProgress(bestStreak = 6)))
            navigator.open(Route.Album)
            val vm = AlbumViewModel(ObserveProgressUseCase(repo), navigator)
            val s = vm.state.value
            assertEquals(Campaign.WORLDS, s.worlds.size)
            assertTrue(s.worlds[0].done)
            assertEquals(60, s.worlds[0].stars)
            assertEquals(3, s.worlds[2].won)
            assertTrue(s.worlds[2].current)
            assertFalse(s.worlds[2].done)
            assertEquals(0, s.worlds[3].won)
            assertEquals(129, s.stars)
            assertEquals(listOf(Campaign.rebus(41), Campaign.rebus(42), Campaign.rebus(43)), s.proverbs)
            assertEquals(6, s.bestStreak)
            assertEquals(0, s.beyond)
            vm.onBack()
            assertEquals(Route.Home, navigator.current)
        }

    @Test
    fun `apres le chemin le carnet compte les niveaux en plus`() =
        withMain {
            val repo = FakeProgressRepository(Progress(level = 124, stars = List(123) { 1 }))
            val s = AlbumViewModel(ObserveProgressUseCase(repo), navigator).state.value
            assertTrue(s.worlds.all { it.done && !it.current })
            assertEquals(3, s.beyond)
            assertEquals(80, s.proverbs.size)
        }

    @Test
    fun `gagner le niveau 1 puis suivant ouvre le niveau 2 a la place`() =
        withMain {
            val repo = FakeProgressRepository()
            val sounds = RecordingSounds()
            navigator.open(Route.Game(GameMode.Route(1)))
            val vm = game(repo, GameMode.Route(1), sounds)
            assertTrue(vm.now() >= 0)
            vm.onEvent(GameEvent.TileTapped(vm.state.value.pointAt!!))
            val won = assertIs<Overlay.Won>(vm.state.value.overlay)
            assertEquals(3, won.stars)
            assertEquals(2, repo.progress.value.level)
            vm.starShown(0)
            vm.chestShown()
            assertEquals(listOf(Sounds.star(0), Sounds.CHEST), sounds.played.takeLast(2))
            vm.onEvent(GameEvent.NextClicked)
            assertEquals(listOf(Route.Home, Route.Game(GameMode.Route(2))), navigator.entries.value.map { it.route })
        }

    @Test
    fun `le retour systeme ouvre la pause puis la referme et quitte une partie finie`() =
        withMain {
            val repo = FakeProgressRepository()
            navigator.open(Route.Game(GameMode.Route(1)))
            val vm = game(repo, GameMode.Route(1))
            vm.onBack()
            assertEquals(Overlay.Pause, vm.state.value.overlay)
            vm.onBack()
            assertEquals(Overlay.None, vm.state.value.overlay)
            vm.onEvent(GameEvent.TileTapped(vm.state.value.pointAt!!))
            vm.onBack()
            assertEquals(Route.Home, navigator.current)
        }

    @Test
    fun `accueil depuis la pause et suite du proverbe du jour ramenent a l'accueil`() =
        withMain {
            val repo = FakeProgressRepository(Progress(level = 9))
            navigator.open(Route.Game(GameMode.Daily(day)))
            val vm = game(repo, GameMode.Daily(day))
            vm.onEvent(GameEvent.PauseClicked)
            vm.onEvent(GameEvent.HomeClicked)
            assertEquals(Route.Home, navigator.current)
            navigator.open(Route.Game(GameMode.Daily(day)))
            vm.onEvent(GameEvent.NextClicked)
            assertEquals(Route.Home, navigator.current)
        }
}
