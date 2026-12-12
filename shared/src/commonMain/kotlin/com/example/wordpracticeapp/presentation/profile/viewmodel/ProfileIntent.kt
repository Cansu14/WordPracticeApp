package com.example.wordpracticeapp.presentation.profile.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.domain.profile.ProfileSummary
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab

sealed interface ProfileIntent : Reducer.Intent {
    data object Opened : ProfileIntent

    data object RetryClicked : ProfileIntent

    data object ScreenResumed : ProfileIntent

    data class LoadSucceeded(val summary: ProfileSummary) : ProfileIntent

    data class LoadFailed(val error: WordsLoadError) : ProfileIntent

    data class UiLanguageOptionSelected(val language: UiLanguage) : ProfileIntent

    data class NotificationsToggled(val enabled: Boolean) : ProfileIntent

    data object LogOutClicked : ProfileIntent

    data object LogOutConfirmDismissed : ProfileIntent

    data object LogOutConfirmed : ProfileIntent

    data object LogOutSucceeded : ProfileIntent

    data object LogOutFailed : ProfileIntent

    data class BottomTabSelected(val tab: WordPracticeMainTab) : ProfileIntent
}