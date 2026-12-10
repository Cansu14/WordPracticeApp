package com.example.wordpracticeapp.presentation.root

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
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
import com.example.wordpracticeapp.deviceLanguageCode
import com.example.wordpracticeapp.domain.language.DefaultUiLanguage
import com.example.wordpracticeapp.presentation.home.HomeScreen
import com.example.wordpracticeapp.presentation.i18n.LocalUiLanguage
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootIntent
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootViewModel
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AppRoot(
    modifier: Modifier = Modifier,
    onDarkThemeChanged: (isDark: Boolean) -> Unit = {},
) {
    val viewModel: AppRootViewModel = koinViewModel()
    val uiLanguage = remember {
        DefaultUiLanguage.forDeviceLocale(deviceLanguageCode())
    }

    val rootState by viewModel.state.collectAsStateWithLifecycle()
    val appearanceSelection = remember(rootState.appearance) {
        AppearanceSelection(
            mode = rootState.appearance,
            onSelect = { viewModel.sendIntent(AppRootIntent.AppearanceSelected(it)) },
        )
    }

    WordPracticeTheme(appearance = rootState.appearance) {
        val isDark = WordPracticeTheme.colors.isDark
        LaunchedEffect(isDark) { onDarkThemeChanged(isDark) }
        CompositionLocalProvider(
            LocalUiLanguage provides uiLanguage,
            LocalUiStrings provides uiStrings(uiLanguage),
            LocalAppearanceSelection provides appearanceSelection,
        ) {
            AppRootContent(
                viewModel = viewModel,
                modifier = modifier,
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

    LaunchedEffect(viewModel) {
        viewModel.sendIntent(AppRootIntent.Started)
    }

    if (!state.isReady) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(WordPracticeTheme.colors.page),
        )
        return
    }

    val navController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    LaunchedEffect(currentRoute) {
        viewModel.sendIntent(AppRootIntent.RouteChanged(currentRoute))
    }

    NavHost(
        navController = navController,
        startDestination = state.startDestination!!,
        modifier = modifier,
    ) {
        composable(AppRoute.Home) {
            HomeScreen()
        }
    }
}