package com.example.wordpracticeapp.presentation.root

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.wordpracticeapp.presentation.home.HomeScreen
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeIntent
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeViewModel
import com.example.wordpracticeapp.presentation.addword.AddWordScreen
import com.example.wordpracticeapp.presentation.editcategories.EditCategoriesScreen
import com.example.wordpracticeapp.presentation.practice.PracticeScreen
import com.example.wordpracticeapp.presentation.filtercards.FilterCardsScreen
import com.example.wordpracticeapp.presentation.practice.session.PracticeSessionScreen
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
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootIntent
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootViewModel
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeBottomNav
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

    val mainTab = currentRoute.toMainTab()

    Column(modifier = modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = state.startDestination!!,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) {
        composable(AppRoute.Login) {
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
        composable(AppRoute.Register) {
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
        composable(AppRoute.Home) {
            val homeViewModel: HomeViewModel = koinViewModel()
            LaunchedEffect(currentRoute) {
                if (currentRoute == AppRoute.Home) {
                    homeViewModel.sendIntent(HomeIntent.ScreenResumed)
                }
            }
            HomeScreen(
                viewModel = homeViewModel,
                onNavigateToPractice = {
                    navController.navigate(AppRoute.Practice) {
                        launchSingleTop = true
                    }
                },
            )
        }
        composable(AppRoute.Words) {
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
        composable(AppRoute.Practice) {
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
        composable(AppRoute.Profile) {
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
        composable(AppRoute.AddWord) {
            AddWordScreen(
                onNavigateBack = { navController.popBackStack() },
            )
        }
        composable(AppRoute.EditCategories) {
            EditCategoriesScreen(
                onNavigateBack = { navController.popBackStack() },
            )
        }
        composable(AppRoute.FilterCards) {
            FilterCardsScreen(
                onNavigateBack = { navController.popBackStack() },
            )
        }
        composable(AppRoute.PracticeSession) {
            PracticeSessionScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
            )
        }
        }
        if (mainTab != null) {
            WordPracticeBottomNav(
                selectedTab = mainTab,
                onTabSelected = { tab ->
                    val route = tab.toRoute()
                    if (route != currentRoute) {
                        navController.navigate(route) {
                            launchSingleTop = true
                        }
                    }
                },
            )
        }
    }
}