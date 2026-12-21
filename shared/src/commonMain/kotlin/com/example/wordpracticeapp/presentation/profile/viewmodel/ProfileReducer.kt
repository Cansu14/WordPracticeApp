package com.example.wordpracticeapp.presentation.profile.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.profile.ProfileSummary

class ProfileReducer : Reducer<ProfileIntent, ProfileState, ProfileEffect> {
    override fun reduce(
        state: ProfileState,
        intent: ProfileIntent,
    ): Pair<ProfileState, ProfileEffect?> = when (intent) {
        ProfileIntent.RetryClicked -> state.copy(status = ProfileStatus.Loading) to null

        ProfileIntent.Opened -> when (state.status) {
            is ProfileStatus.Ready,
            is ProfileStatus.Error,
            -> state to null
            else -> state.copy(status = ProfileStatus.Loading) to null
        }

        ProfileIntent.ScreenResumed -> state to null

        is ProfileIntent.LoadSucceeded -> {
            val content = intent.summary.toReadyContent(
                notificationsEnabled = intent.notificationsEnabled,
            )
            state.copy(status = ProfileStatus.Ready(content)) to null
        }

        is ProfileIntent.LoadFailed -> state.copy(
            status = ProfileStatus.Error(intent.error),
        ) to null

        is ProfileIntent.UiLanguageOptionSelected -> state to ProfileEffect.UiLanguageChanged(intent.language)

        is ProfileIntent.NotificationsToggled -> updateReady(state) { content ->
            content.copy(notificationsEnabled = intent.enabled)
        } to null

        ProfileIntent.LogOutClicked -> updateReady(state) { content ->
            if (content.logOutInFlight) content else content.copy(logOutConfirmVisible = true)
        } to null

        ProfileIntent.LogOutConfirmDismissed -> updateReady(state) { content ->
            content.copy(logOutConfirmVisible = false)
        } to null

        ProfileIntent.LogOutConfirmed -> updateReady(state) { content ->
            if (content.logOutInFlight) content
            else content.copy(logOutConfirmVisible = false, logOutInFlight = true)
        } to null

        ProfileIntent.LogOutSucceeded -> state to ProfileEffect.SignedOut

        ProfileIntent.LogOutFailed -> updateReady(state) { content ->
            content.copy(logOutInFlight = false)
        } to null

        ProfileIntent.EditNameClicked -> updateReady(state) { content ->
            if (content.editNameSaving || content.logOutInFlight) {
                content
            } else {
                content.copy(
                    editNameVisible = true,
                    editNameDraft = content.displayName,
                    editNameError = null,
                )
            }
        } to null

        ProfileIntent.EditNameDismissed -> updateReady(state) { content ->
            if (content.editNameSaving) {
                content
            } else {
                content.copy(
                    editNameVisible = false,
                    editNameDraft = "",
                    editNameError = null,
                )
            }
        } to null

        is ProfileIntent.EditNameChanged -> updateReady(state) { content ->
            if (!content.editNameVisible || content.editNameSaving) {
                content
            } else {
                content.copy(editNameDraft = intent.value, editNameError = null)
            }
        } to null

        ProfileIntent.EditNameSaveClicked -> updateReady(state) { content ->
            when {
                !content.editNameVisible || content.editNameSaving -> content
                content.editNameDraft.trim().isEmpty() -> content.copy(
                    editNameError = ProfileEditNameError.Empty,
                )
                else -> content.copy(editNameSaving = true, editNameError = null)
            }
        } to null

        is ProfileIntent.EditNameSaveSucceeded -> updateReady(state) { content ->
            content.copy(
                displayName = intent.displayName,
                editNameVisible = false,
                editNameDraft = "",
                editNameSaving = false,
                editNameError = null,
            )
        } to null

        ProfileIntent.EditNameSaveFailed -> updateReady(state) { content ->
            content.copy(
                editNameSaving = false,
                editNameError = ProfileEditNameError.SaveFailed,
            )
        } to null

    }

    private fun updateReady(
        state: ProfileState,
        transform: (ProfileReadyContent) -> ProfileReadyContent,
    ): ProfileState {
        val ready = state.status as? ProfileStatus.Ready ?: return state
        return state.copy(status = ProfileStatus.Ready(transform(ready.content)))
    }

    private fun ProfileSummary.toReadyContent(
        notificationsEnabled: Boolean,
    ): ProfileReadyContent = ProfileReadyContent(
        displayName = displayName,
        email = email,
        totalWordCount = totalWordCount,
        practiceCorrectCount = practiceCorrectCount,
        practiceWrongCount = practiceWrongCount,
        notificationsEnabled = notificationsEnabled,
    )

}