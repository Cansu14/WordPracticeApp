package com.example.wordpracticeapp.presentation.profile.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.domain.profile.ProfileSummary
import com.example.wordpracticeapp.domain.words.WordsLoadError
sealed interface ProfileIntent : Reducer.Intent {
    data object Opened : ProfileIntent

    data object RetryClicked : ProfileIntent

    data object ScreenResumed : ProfileIntent

    data class LoadSucceeded(
        val summary: ProfileSummary,
        val notificationsEnabled: Boolean,
    ) : ProfileIntent

    data class LoadFailed(val error: WordsLoadError) : ProfileIntent

    data class UiLanguageOptionSelected(val language: UiLanguage) : ProfileIntent

    data class NotificationsToggled(val enabled: Boolean) : ProfileIntent

    data object LogOutClicked : ProfileIntent

    data object LogOutConfirmDismissed : ProfileIntent

    data object LogOutConfirmed : ProfileIntent

    data object LogOutSucceeded : ProfileIntent

    data object LogOutFailed : ProfileIntent

    data object EditNameClicked : ProfileIntent

    data object EditNameDismissed : ProfileIntent

    data class EditNameChanged(val value: String) : ProfileIntent

    data object EditNameSaveClicked : ProfileIntent

    data class EditNameSaveSucceeded(val displayName: String) : ProfileIntent

    data object EditNameSaveFailed : ProfileIntent

}