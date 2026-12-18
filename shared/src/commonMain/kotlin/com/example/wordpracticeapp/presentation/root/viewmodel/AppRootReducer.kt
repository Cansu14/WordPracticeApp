package com.example.wordpracticeapp.presentation.root.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.presentation.root.AppRoute

class AppRootReducer : Reducer<AppRootIntent, AppRootState, AppRootEffect> {
    override fun reduce(
        state: AppRootState,
        intent: AppRootIntent,
    ): Pair<AppRootState, AppRootEffect?> = when (intent) {
        AppRootIntent.Started -> state.copy(isBootstrapping = true) to null

        is AppRootIntent.BootstrapResolved -> {
            val destination = if (intent.hasActiveSession) AppRoute.Home else AppRoute.Login
            state.copy(
                isBootstrapping = false,
                startDestination = destination,
                currentRoute = destination,
                showBottomBar = AppRoute.showsBottomBar(destination),
                appearance = intent.appearance,
                uiLanguage = intent.uiLanguage,
            ) to null
        }

        is AppRootIntent.AppearanceResolved -> state.copy(appearance = intent.mode) to null

        is AppRootIntent.AppearanceSelected -> state.copy(appearance = intent.mode) to null

        is AppRootIntent.RouteChanged -> state.copy(
            currentRoute = intent.route,
            showBottomBar = AppRoute.showsBottomBar(intent.route),
        ) to null

        is AppRootIntent.UiLanguageSelected -> state.copy(uiLanguage = intent.language) to null
    }
}