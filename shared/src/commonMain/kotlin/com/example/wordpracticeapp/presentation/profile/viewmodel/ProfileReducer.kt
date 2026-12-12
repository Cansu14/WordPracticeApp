package com.example.wordpracticeapp.presentation.profile.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.profile.ProfileSummary
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab

class ProfileReducer : Reducer<ProfileIntent, ProfileState, ProfileEffect> {
    override fun reduce(
        state: ProfileState,
        intent: ProfileIntent,
    ): Pair<ProfileState, ProfileEffect?> = when (intent) {
        ProfileIntent.Opened,
        ProfileIntent.RetryClicked,
        -> state.copy(status = ProfileStatus.Loading) to null

        ProfileIntent.ScreenResumed -> state to null

        is ProfileIntent.LoadSucceeded -> {
            val previous = state.status as? ProfileStatus.Ready
            val content = intent.summary.toReadyContent(
                notificationsEnabled = previous?.content?.notificationsEnabled ?: true,
            )
            state.copy(status = ProfileStatus.Ready(content)) to null
        }

        is ProfileIntent.LoadFailed -> state.copy(
            status = ProfileStatus.Error(intent.error),
        ) to null

        is ProfileIntent.UiLanguageOptionSelected -> state to ProfileEffect.UiLanguageChanged(intent.language)

        // TODO(profile-notifications-persist): persist + wire reminders when Practice ships.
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
            content.copy(logOutConfirmVisible = false, logOutInFlight = true)
        } to null

        ProfileIntent.LogOutSucceeded -> state to ProfileEffect.SignedOut

        ProfileIntent.LogOutFailed -> updateReady(state) { content ->
            content.copy(logOutInFlight = false)
        } to null

        is ProfileIntent.BottomTabSelected -> {
            val effect = intent.tab.toEffect()
            state to effect
        }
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

    private fun WordPracticeMainTab.toEffect(): ProfileEffect? = when (this) {
        WordPracticeMainTab.Home -> ProfileEffect.NavigateToHome
        WordPracticeMainTab.Words -> ProfileEffect.NavigateToWords
        WordPracticeMainTab.Practice -> ProfileEffect.NavigateToPractice
        WordPracticeMainTab.Profile -> null
    }
}