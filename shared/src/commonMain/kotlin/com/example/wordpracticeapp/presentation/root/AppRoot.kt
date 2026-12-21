package com.example.wordpracticeapp.presentation.root

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraphBuilder
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.dialog
import androidx.navigation.compose.rememberNavController
import com.example.wordpracticeapp.presentation.home.HomeScreen
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeIntent
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeViewModel
import com.example.wordpracticeapp.presentation.addword.AddWordScreen
import com.example.wordpracticeapp.presentation.editcategories.EditCategoriesScreen
import com.example.wordpracticeapp.presentation.practice.PracticeScreen
import com.example.wordpracticeapp.presentation.filtercards.FilterCardsScreen
import com.example.wordpracticeapp.presentation.practice.session.PracticeSessionScreen
import com.example.wordpracticeapp.presentation.practicemultiplechoice.PracticeMultipleChoiceScreen
import com.example.wordpracticeapp.presentation.practicewriting.PracticeWritingScreen
import com.example.wordpracticeapp.presentation.practicecardonly.PracticeCardOnlyScreen
import com.example.wordpracticeapp.presentation.practiceresult.PracticeResultScreen
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.presentation.practice.viewmodel.PracticeIntent
import com.example.wordpracticeapp.presentation.practice.viewmodel.PracticeViewModel
import com.example.wordpracticeapp.presentation.profile.ProfileScreen
import com.example.wordpracticeapp.presentation.profile.viewmodel.ProfileIntent
import com.example.wordpracticeapp.presentation.profile.viewmodel.ProfileViewModel
import com.example.wordpracticeapp.presentation.words.WordsScreen
import com.example.wordpracticeapp.presentation.words.viewmodel.WordsIntent
import com.example.wordpracticeapp.presentation.words.viewmodel.WordsViewModel
import com.example.wordpracticeapp.presentation.login.LoginScreen
import com.example.wordpracticeapp.presentation.register.RegisterScreen
import com.example.wordpracticeapp.presentation.i18n.LocalUiLanguage
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootEffect
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootIntent
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootViewModel
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeBottomNav
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AppRoot(
    modifier: Modifier = Modifier,
    onDarkThemeChanged: (isDark: Boolean) -> Unit = {},
) {
    val viewModel: AppRootViewModel = koinViewModel()
    val rootState by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.sendIntent(AppRootIntent.Started)
    }

    val appearanceSelection = remember(rootState.appearance) {
        AppearanceSelection(
            mode = rootState.appearance,
            onSelect = { viewModel.sendIntent(AppRootIntent.AppearanceSelected(it)) },
        )
    }

    WordPracticeTheme(appearance = rootState.appearance) {
        val isDark = WordPracticeTheme.colors.isDark
        LaunchedEffect(isDark) { onDarkThemeChanged(isDark) }
        if (rootState.isReady) {
            CompositionLocalProvider(
                LocalUiLanguage provides rootState.uiLanguage,
                LocalUiStrings provides uiStrings(rootState.uiLanguage),
                LocalAppearanceSelection provides appearanceSelection,
            ) {
                AppRootContent(
                    viewModel = viewModel,
                    modifier = modifier,
                )
            }
        } else {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .background(WordPracticeTheme.colors.bg),
            )
        }
    }
}

@Composable
internal fun AppRootContent(
    viewModel: AppRootViewModel,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val navController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    LaunchedEffect(currentRoute) {
        viewModel.sendIntent(AppRootIntent.RouteChanged(currentRoute))
    }
    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when (effect) {
                AppRootEffect.NavigateToHome -> {
                    navController.navigate(AppRoute.Home) {
                        popUpTo(AppRoute.Login) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = WordPracticeTheme.colors.bg,
        contentColor = WordPracticeTheme.colors.text1,
        // Top safe area only. Bottom bar owns the navigation inset so it is not applied twice.
        contentWindowInsets = WindowInsets.statusBars,
        bottomBar = {
            WordPracticeBottomNav(
                selectedTab = currentRoute.toMainTab() ?: WordPracticeMainTab.Home,
                visible = state.showBottomBar,
                onTabSelected = { tab ->
                    val route = tab.toRoute()
                    if (route != currentRoute) {
                        navController.navigate(route) {
                            // Pop to Home (not Login startDestination) so tab VMs can save/restore.
                            popUpTo(AppRoute.Home) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
            )
        },
    ) { padding ->
        val screenTopInset = (padding.calculateTopPadding() - WordPracticeDimens.screenTopInsetTrim)
            .coerceAtLeast(0.dp)
        CompositionLocalProvider(
            LocalScaffoldPadding provides padding,
            LocalScreenTopInset provides screenTopInset,
        ) {
            NavHost(
                navController = navController,
                startDestination = state.startDestination!!,
                modifier = Modifier.fillMaxSize(),
                enterTransition = {
                    if (initialState.isMainTab() && targetState.isMainTab()) {
                        fadeIn(tween(TAB_SWITCH_FADE_MS))
                    } else {
                        slideInHorizontally(tween(STACK_SLIDE_MS)) { fullWidth -> fullWidth }
                    }
                },
                exitTransition = {
                    if (initialState.isMainTab() && targetState.isMainTab()) {
                        fadeOut(tween(TAB_SWITCH_FADE_MS))
                    } else {
                        slideOutHorizontally(tween(STACK_SLIDE_MS)) { fullWidth -> -fullWidth / 4 }
                    }
                },
                popEnterTransition = {
                    if (initialState.isMainTab() && targetState.isMainTab()) {
                        fadeIn(tween(TAB_SWITCH_FADE_MS))
                    } else {
                        slideInHorizontally(tween(STACK_SLIDE_MS)) { fullWidth -> -fullWidth / 4 }
                    }
                },
                popExitTransition = {
                    if (initialState.isMainTab() && targetState.isMainTab()) {
                        fadeOut(tween(TAB_SWITCH_FADE_MS))
                    } else {
                        slideOutHorizontally(tween(STACK_SLIDE_MS)) { fullWidth -> fullWidth }
                    }
                },
            ) {
                destination(AppRoute.Login) {
                    LoginScreen(
                        onNavigateToHome = {
                            navController.navigate(AppRoute.Home) {
                                popUpTo(AppRoute.Login) { inclusive = true }
                            }
                        },
                        onNavigateToCreateAccount = {
                            navController.navigate(AppRoute.Register)
                        },
                        onNavigateToForgotPassword = {
                            // Forgot-password flow arrives in a later card.
                        },
                    )
                }
                destination(AppRoute.Register) {
                    RegisterScreen(
                        onNavigateToHome = {
                            navController.navigate(AppRoute.Home) {
                                popUpTo(AppRoute.Login) { inclusive = true }
                            }
                        },
                        onNavigateToLogin = {
                            navController.navigate(AppRoute.Login) {
                                popUpTo(AppRoute.Register) { inclusive = true }
                            }
                        },
                    )
                }
                destination(AppRoute.Home) {
                    val homeViewModel: HomeViewModel = koinViewModel()
                    LaunchedEffect(currentRoute) {
                        if (currentRoute == AppRoute.Home) {
                            homeViewModel.sendIntent(HomeIntent.ScreenResumed)
                        }
                    }
                    HomeScreen(
                        viewModel = homeViewModel,
                    )
                }
                destination(AppRoute.Words) {
                    val wordsViewModel: WordsViewModel = koinViewModel()
                    LaunchedEffect(currentRoute) {
                        if (currentRoute == AppRoute.Words) {
                            wordsViewModel.sendIntent(WordsIntent.ScreenResumed)
                        }
                    }
                    WordsScreen(
                        viewModel = wordsViewModel,
                        onNavigateToEditCategories = {
                            navController.navigate(AppRoute.EditCategories)
                        },
                        onNavigateToAddWord = {
                            navController.navigate(AppRoute.AddWord)
                        },
                    )
                }
                destination(AppRoute.Practice) {
                    val practiceViewModel: PracticeViewModel = koinViewModel()
                    LaunchedEffect(currentRoute) {
                        if (currentRoute == AppRoute.Practice) {
                            practiceViewModel.sendIntent(PracticeIntent.ScreenResumed)
                        }
                    }
                    PracticeScreen(
                        viewModel = practiceViewModel,
                        onNavigateToFilterCards = {
                            navController.navigate(AppRoute.FilterCards)
                        },
                        onNavigateToPracticeSession = {
                            navController.navigate(AppRoute.PracticeSession)
                        },
                    )
                }
                destination(AppRoute.Profile) {
                    val profileViewModel: ProfileViewModel = koinViewModel()
                    LaunchedEffect(currentRoute) {
                        if (currentRoute == AppRoute.Profile) {
                            profileViewModel.sendIntent(ProfileIntent.ScreenResumed)
                        }
                    }
                    ProfileScreen(
                        viewModel = profileViewModel,
                        onUiLanguageChanged = { language ->
                            viewModel.sendIntent(AppRootIntent.UiLanguageSelected(language))
                        },
                        onSignedOut = {
                            navController.navigate(AppRoute.Login) {
                                popUpTo(AppRoute.Home) { inclusive = true }
                            }
                        },
                    )
                }
                destination(AppRoute.AddWord) {
                    AddWordScreen(
                        onNavigateBack = { navController.popBackStack() },
                    )
                }
                destination(AppRoute.EditCategories) {
                    EditCategoriesScreen(
                        onNavigateBack = { navController.popBackStack() },
                    )
                }
                destination(AppRoute.FilterCards) {
                    FilterCardsScreen(
                        onNavigateBack = { navController.popBackStack() },
                    )
                }
                destination(AppRoute.PracticeSession) {
                    PracticeSessionScreen(
                        onNavigateBack = {
                            navController.popBackStack()
                        },
                        onNavigateToGameplay = { mode ->
                            navController.navigate(mode.toGameplayRoute()) {
                                popUpTo(AppRoute.PracticeSession) { inclusive = true }
                            }
                        },
                    )
                }
                destination(AppRoute.PracticeMultipleChoice) {
                    PracticeMultipleChoiceScreen(
                        onNavigateBack = {
                            navController.popBackStack(AppRoute.Practice, inclusive = false)
                        },
                        onNavigateToResult = {
                            // Keep the last gameplay page under the finish dialog.
                            navController.navigate(AppRoute.PracticeResult)
                        },
                    )
                }
                destination(AppRoute.PracticeWriting) {
                    PracticeWritingScreen(
                        onNavigateBack = {
                            navController.popBackStack(AppRoute.Practice, inclusive = false)
                        },
                        onNavigateToResult = {
                            navController.navigate(AppRoute.PracticeResult)
                        },
                    )
                }
                destination(AppRoute.PracticeCardOnly) {
                    PracticeCardOnlyScreen(
                        onNavigateBack = {
                            navController.popBackStack(AppRoute.Practice, inclusive = false)
                        },
                        onNavigateToResult = {
                            navController.navigate(AppRoute.PracticeResult)
                        },
                    )
                }
                dialog(
                    route = AppRoute.PracticeResult,
                    dialogProperties = DialogProperties(
                        usePlatformDefaultWidth = false,
                    ),
                ) {
                    PracticeResultScreen(
                        onNavigateRestart = {
                            navController.navigate(AppRoute.PracticeSession) {
                                popUpTo(AppRoute.Practice) { inclusive = false }
                            }
                        },
                        onNavigateToPracticeTab = {
                            navController.navigate(AppRoute.Practice) {
                                popUpTo(AppRoute.Practice) { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                    )
                }
            }
        }
    }
}

/**
 * Scaffold padding, read by each destination for its own route. Padding picked from the
 * current route instead would re-pad the outgoing screen mid-transition and make it jump.
 * Top inset is applied on every route; bottom inset is skipped on auth screens.
 */
private val LocalScaffoldPadding = compositionLocalOf { PaddingValues() }

private val ownInsetsRoutes = setOf(
    AppRoute.Login,
    AppRoute.Register,
)

@Composable
private fun DestinationFrame(
    route: String,
    content: @Composable () -> Unit,
) {
    val padding = LocalScaffoldPadding.current
    val frame = if (route in ownInsetsRoutes) {
        Modifier
    } else {
        // Full-bleed top so scrolling content can travel under the status bar.
        Modifier.padding(bottom = padding.calculateBottomPadding())
    }
    Box(Modifier.fillMaxSize().then(frame)) {
        content()
    }
}

private fun NavGraphBuilder.destination(
    route: String,
    arguments: List<NamedNavArgument> = emptyList(),
    content: @Composable (NavBackStackEntry) -> Unit,
) {
    composable(route = route, arguments = arguments) { entry ->
        DestinationFrame(route) { content(entry) }
    }
}

private const val TAB_SWITCH_FADE_MS = 180
private const val STACK_SLIDE_MS = 280

private fun NavBackStackEntry.isMainTab(): Boolean =
    AppRoute.showsBottomBar(destination.route)

private fun PracticeChallengeMode.toGameplayRoute(): String = when (this) {
    PracticeChallengeMode.MultipleChoice -> AppRoute.PracticeMultipleChoice
    PracticeChallengeMode.Writing -> AppRoute.PracticeWriting
    PracticeChallengeMode.CardOnly -> AppRoute.PracticeCardOnly
}