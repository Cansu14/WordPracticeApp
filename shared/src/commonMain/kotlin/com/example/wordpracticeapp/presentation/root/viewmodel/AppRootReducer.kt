package com.example.wordpracticeapp.presentation.root.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.presentation.root.AppRoute

class AppRootReducer : Reducer<AppRootIntent, AppRootState, AppRootEffect> {
    override fun reduce(
        state: AppRootState,
        intent: AppRootIntent,
    ): Pair<AppRootState, AppRootEffect?> = when (intent) {
        AppRootIntent.Started -> state.copy(isBootstrapping = true) to null

        is AppRootIntent.BootstrapResolved -> state.copy(
            isBootstrapping = false,
            startDestination = AppRoute.Home,
            currentRoute = AppRoute.Home,
            appearance = intent.appearance,
        ) to null

        is AppRootIntent.AppearanceResolved -> state.copy(appearance = intent.mode) to null

        is AppRootIntent.AppearanceSelected -> state.copy(appearance = intent.mode) to null

        is AppRootIntent.RouteChanged -> state.copy(currentRoute = intent.route) to null
    }
}