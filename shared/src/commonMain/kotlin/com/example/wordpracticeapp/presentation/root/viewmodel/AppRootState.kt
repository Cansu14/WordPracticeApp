package com.example.wordpracticeapp.presentation.root.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.root.AppRoute

@Immutable
data class AppRootState(
    val isBootstrapping: Boolean = true,
    val startDestination: String? = null,
    val currentRoute: String? = null,
    val showBottomBar: Boolean = false,
    val appearance: AppearanceMode = AppearanceMode.Default,
    val uiLanguage: UiLanguage = UiLanguage.English,
    val pendingHomeAfterAuth: Boolean = false,
) : Reducer.State {

    val isReady: Boolean get() = !isBootstrapping && startDestination != null

    companion object {
        val defaultStartDestination: String = AppRoute.Home
    }
}