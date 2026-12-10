package com.example.wordpracticeapp.presentation.root.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.appearance.AppearanceMode

@Immutable
sealed class AppRootIntent : Reducer.Intent {
    data object Started : AppRootIntent()

    data class BootstrapResolved(
        val appearance: AppearanceMode,
    ) : AppRootIntent()

    data class AppearanceResolved(val mode: AppearanceMode) : AppRootIntent()

    data class AppearanceSelected(val mode: AppearanceMode) : AppRootIntent()

    data class RouteChanged(val route: String?) : AppRootIntent()
}