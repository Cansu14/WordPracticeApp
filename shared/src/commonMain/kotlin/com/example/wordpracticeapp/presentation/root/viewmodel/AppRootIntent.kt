package com.example.wordpracticeapp.presentation.root.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.domain.language.UiLanguage

@Immutable
sealed class AppRootIntent : Reducer.Intent {
    data object Started : AppRootIntent()

    data class BootstrapResolved(
        val appearance: AppearanceMode,
        val hasActiveSession: Boolean,
        val uiLanguage: UiLanguage,
    ) : AppRootIntent()

    data class AppearanceResolved(val mode: AppearanceMode) : AppRootIntent()

    data class AppearanceSelected(val mode: AppearanceMode) : AppRootIntent()

    data class RouteChanged(val route: String?) : AppRootIntent()

    data class UiLanguageSelected(val language: UiLanguage) : AppRootIntent()

    /** Email confirm / OAuth deep link imported a session. */
    data object AuthSessionRestored : AppRootIntent()
}