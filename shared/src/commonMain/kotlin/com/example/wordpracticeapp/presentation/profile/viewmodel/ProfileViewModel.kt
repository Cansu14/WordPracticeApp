package com.example.wordpracticeapp.presentation.profile.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.auth.SignOutUseCaseImpl
import com.example.wordpracticeapp.domain.home.DailyPracticeGoal
import com.example.wordpracticeapp.domain.home.GetHomeSummaryUseCaseImpl
import com.example.wordpracticeapp.domain.language.GetUiLanguageUseCaseImpl
import com.example.wordpracticeapp.domain.library.ObserveUserWordsChangesUseCaseImpl
import com.example.wordpracticeapp.domain.notifications.GetNotificationPreferencesUseCaseImpl
import com.example.wordpracticeapp.domain.notifications.SetNotificationPreferencesUseCaseImpl
import com.example.wordpracticeapp.domain.notifications.SyncPracticeNotificationsParams
import com.example.wordpracticeapp.domain.notifications.SyncPracticeNotificationsUseCaseImpl
import com.example.wordpracticeapp.domain.practice.ObservePracticeStatsChangesUseCaseImpl
import com.example.wordpracticeapp.domain.profile.GetProfileSummaryUseCaseImpl
import com.example.wordpracticeapp.domain.words.toWordsLoadError
import com.example.wordpracticeapp.presentation.i18n.practiceNotificationCopy
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val getProfileSummary: GetProfileSummaryUseCaseImpl,
    private val signOut: SignOutUseCaseImpl,
    private val observeUserWordsChanges: ObserveUserWordsChangesUseCaseImpl,
    private val observePracticeStatsChanges: ObservePracticeStatsChangesUseCaseImpl,
    private val getNotificationPreferences: GetNotificationPreferencesUseCaseImpl,
    private val setNotificationPreferences: SetNotificationPreferencesUseCaseImpl,
    private val syncPracticeNotifications: SyncPracticeNotificationsUseCaseImpl,
    private val getHomeSummary: GetHomeSummaryUseCaseImpl,
    private val getUiLanguage: GetUiLanguageUseCaseImpl,
    reducer: ProfileReducer,
    initialState: ProfileState = ProfileState(),
) : BaseViewModel<ProfileIntent, ProfileState, ProfileEffect>(
    initialState,
    reducer,
) {
    init {
        viewModelScope.launch {
            observeUserWordsChanges(Unit).collect {
                refreshIfStale()
            }
        }
        viewModelScope.launch {
            observePracticeStatsChanges(Unit).collect {
                refreshIfStale()
            }
        }
    }

    override fun sendIntent(event: ProfileIntent) {
        when (event) {
            ProfileIntent.LogOutClicked -> {
                val ready = state.value.status as? ProfileStatus.Ready ?: return
                if (ready.content.logOutInFlight) return
                super.sendIntent(event)
            }

            ProfileIntent.LogOutConfirmed -> {
                val ready = state.value.status as? ProfileStatus.Ready ?: return
                if (ready.content.logOutInFlight) return
                super.sendIntent(event)
                performSignOut()
            }

            is ProfileIntent.NotificationsToggled -> {
                super.sendIntent(event)
                persistAndSyncNotifications(event.enabled)
            }

            else -> {
                super.sendIntent(event)
                when (event) {
                    ProfileIntent.Opened -> loadProfile()
                    ProfileIntent.RetryClicked -> loadProfile()
                    ProfileIntent.ScreenResumed -> refreshIfStale()
                    else -> Unit
                }
            }
        }
    }

    private fun loadProfile() {
        viewModelScope.launch {
            runCatching {
                val summary = getProfileSummary(Unit).first()
                val notificationsEnabled = getNotificationPreferences(Unit).first()
                summary to notificationsEnabled
            }
                .onSuccess { (summary, notificationsEnabled) ->
                    sendIntent(
                        ProfileIntent.LoadSucceeded(
                            summary = summary,
                            notificationsEnabled = notificationsEnabled,
                        ),
                    )
                }.onFailure { throwable ->
                    sendIntent(ProfileIntent.LoadFailed(throwable.toWordsLoadError()))
                }
        }
    }

    private fun persistAndSyncNotifications(enabled: Boolean) {
        viewModelScope.launch {
            runCatching {
                setNotificationPreferences(enabled).first()
                val language = getUiLanguage(Unit).first()
                val copy = uiStrings(language).practiceNotificationCopy()
                if (!enabled) {
                    syncPracticeNotifications(
                        SyncPracticeNotificationsParams(
                            enabled = false,
                            wotdTerm = null,
                            dailyPracticeCount = 0,
                            dailyGoal = DailyPracticeGoal.TARGET_SESSIONS,
                            copy = copy,
                        ),
                    ).first()
                    return@runCatching
                }
                val home = runCatching { getHomeSummary(Unit).first() }.getOrNull()
                syncPracticeNotifications(
                    SyncPracticeNotificationsParams(
                        enabled = true,
                        wotdTerm = home?.wordOfTheDay?.term,
                        dailyPracticeCount = home?.dailyPracticeCount ?: 0,
                        dailyGoal = DailyPracticeGoal.TARGET_SESSIONS,
                        copy = copy,
                    ),
                ).first()
            }
        }
    }

    private fun refreshIfStale() {
        when (state.value.status) {
            is ProfileStatus.Ready,
            is ProfileStatus.Error,
            -> loadProfile()

            else -> Unit
        }
    }

    private fun performSignOut() {
        viewModelScope.launch {
            runCatching { signOut(Unit).first() }
                .onSuccess { sendIntent(ProfileIntent.LogOutSucceeded) }
                .onFailure { sendIntent(ProfileIntent.LogOutFailed) }
        }
    }
}
