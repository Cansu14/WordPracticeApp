package com.example.wordpracticeapp.presentation.root.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.appearance.GetAppearanceUseCaseImpl
import com.example.wordpracticeapp.domain.appearance.SaveAppearanceUseCaseImpl
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class AppRootViewModel(
    private val getAppearance: GetAppearanceUseCaseImpl,
    private val saveAppearance: SaveAppearanceUseCaseImpl,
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
        if (event == AppRootIntent.Started) {
            bootstrapStarted = true
            bootstrap()
        }
    }

    private fun persistAppearance(event: AppRootIntent.AppearanceSelected) {
        viewModelScope.launch {
            runCatching { saveAppearance(event.mode).first() }
        }
    }

    private fun bootstrap() {
        viewModelScope.launch {
            val appearance = runCatching { getAppearance(Unit).first() }
                .getOrDefault(com.example.wordpracticeapp.domain.appearance.AppearanceMode.Default)
            sendIntent(AppRootIntent.BootstrapResolved(appearance = appearance))
        }
    }
}