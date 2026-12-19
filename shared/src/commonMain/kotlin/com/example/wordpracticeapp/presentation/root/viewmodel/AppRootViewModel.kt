package com.example.wordpracticeapp.presentation.root.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.appearance.GetAppearanceUseCaseImpl
import com.example.wordpracticeapp.domain.appearance.SaveAppearanceUseCaseImpl
import com.example.wordpracticeapp.domain.auth.HasActiveSessionUseCaseImpl
import com.example.wordpracticeapp.domain.auth.ObserveAuthSessionRestoredUseCaseImpl
import com.example.wordpracticeapp.domain.language.GetUiLanguageUseCaseImpl
import com.example.wordpracticeapp.domain.language.SaveUiLanguageUseCaseImpl
import com.example.wordpracticeapp.domain.language.UiLanguage
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class AppRootViewModel(
    private val getAppearance: GetAppearanceUseCaseImpl,
    private val saveAppearance: SaveAppearanceUseCaseImpl,
    private val hasActiveSession: HasActiveSessionUseCaseImpl,
    private val observeAuthSessionRestored: ObserveAuthSessionRestoredUseCaseImpl,
    private val getUiLanguage: GetUiLanguageUseCaseImpl,
    private val saveUiLanguage: SaveUiLanguageUseCaseImpl,
    reducer: AppRootReducer,
    initialState: AppRootState = AppRootState(),
) : BaseViewModel<AppRootIntent, AppRootState, AppRootEffect>(
    initialState,
    reducer,
) {
    private var bootstrapStarted = false

    override fun sendIntent(event: AppRootIntent) {
        if (event == AppRootIntent.Started && bootstrapStarted) return
        super.sendIntent(event)
        if (event is AppRootIntent.AppearanceSelected) persistAppearance(event)
        if (event is AppRootIntent.UiLanguageSelected) persistUiLanguage(event.language)
        if (event == AppRootIntent.Started) {
            bootstrapStarted = true
            bootstrap()
            observeExternalAuthSession()
        }
    }

    private fun persistAppearance(event: AppRootIntent.AppearanceSelected) {
        viewModelScope.launch {
            runCatching { saveAppearance(event.mode).first() }
        }
    }

    private fun persistUiLanguage(language: UiLanguage) {
        viewModelScope.launch {
            runCatching { saveUiLanguage(language).first() }
        }
    }

    private fun bootstrap() {
        viewModelScope.launch {
            val appearance = runCatching { getAppearance(Unit).first() }
                .getOrDefault(com.example.wordpracticeapp.domain.appearance.AppearanceMode.Default)
            val sessionActive = runCatching { hasActiveSession(Unit).first() }
                .getOrDefault(false)
            val uiLanguage = runCatching { getUiLanguage(Unit).first() }
                .getOrDefault(UiLanguage.English)
            sendIntent(
                AppRootIntent.BootstrapResolved(
                    appearance = appearance,
                    hasActiveSession = sessionActive,
                    uiLanguage = uiLanguage,
                ),
            )
        }
    }

    private fun observeExternalAuthSession() {
        viewModelScope.launch {
            observeAuthSessionRestored(Unit).collect {
                sendIntent(AppRootIntent.AuthSessionRestored)
            }
        }
    }
}
