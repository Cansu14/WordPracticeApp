package com.example.wordpracticeapp.presentation.profile.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.auth.SignOutUseCaseImpl
import com.example.wordpracticeapp.domain.home.DailyPracticeGoal
import com.example.wordpracticeapp.domain.cache.CachedFetchParams
import com.example.wordpracticeapp.domain.home.GetHomeSummaryUseCaseImpl
import com.example.wordpracticeapp.domain.language.GetUiLanguageUseCaseImpl
import com.example.wordpracticeapp.domain.library.ObserveUserWordsChangesUseCaseImpl
import com.example.wordpracticeapp.domain.notifications.GetNotificationPreferencesUseCaseImpl
import com.example.wordpracticeapp.domain.notifications.SetNotificationPreferencesUseCaseImpl
import com.example.wordpracticeapp.domain.notifications.SyncPracticeNotificationsParams
import com.example.wordpracticeapp.domain.notifications.SyncPracticeNotificationsUseCaseImpl
import com.example.wordpracticeapp.domain.practice.ObservePracticeStatsChangesUseCaseImpl
import com.example.wordpracticeapp.domain.profile.GetProfileSummaryUseCaseImpl
import com.example.wordpracticeapp.domain.profile.UpdateDisplayNameUseCaseImpl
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
    private val updateDisplayName: UpdateDisplayNameUseCaseImpl,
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
        viewModelScope.launch {
            hydrateFromLocalCache()
        }
    }

    override fun sendIntent(event: ProfileIntent) {
        when (event) {
            ProfileIntent.LogOutClicked -> {
                // Reducer already no-ops if logOutInFlight; just route through.
                super.sendIntent(event)
            }

            ProfileIntent.LogOutConfirmed -> {
                // Reducer no-ops if logOutInFlight; use before/after to detect real confirmation.
                val beforeInFlight = (state.value.status as? ProfileStatus.Ready)?.content?.logOutInFlight == true
                super.sendIntent(event)
                val afterInFlight = (state.value.status as? ProfileStatus.Ready)?.content?.logOutInFlight == true
                if (!beforeInFlight && afterInFlight) performSignOut()
            }

            ProfileIntent.EditNameSaveClicked -> {
                // Reducer handles empty-draft validation and saving guard as no-ops.
                val beforeSaving = (state.value.status as? ProfileStatus.Ready)?.content?.editNameSaving == true
                super.sendIntent(event)
                val afterContent = (state.value.status as? ProfileStatus.Ready)?.content
                if (!beforeSaving && afterContent?.editNameSaving == true) {
                    saveDisplayName(afterContent.editNameDraft.trim())
                }
            }

            ProfileIntent.EditNameDismissed -> {
                // Reducer already no-ops if editNameSaving; just route through.
                super.sendIntent(event)
            }

            is ProfileIntent.NotificationsToggled -> {
                super.sendIntent(event)
                persistAndSyncNotifications(event.enabled)
            }

            else -> {
                super.sendIntent(event)
                when (event) {
                    ProfileIntent.Opened -> loadProfile(forceRefresh = false)
                    ProfileIntent.RetryClicked -> loadProfile(forceRefresh = true)
                    ProfileIntent.ScreenResumed -> refreshIfStale()
                    else -> Unit
                }
            }
        }
    }

    private suspend fun hydrateFromLocalCache() {
        if (state.value.status is ProfileStatus.Ready) return
        val notificationsEnabled = runCatching { getNotificationPreferences(Unit).first() }.getOrNull()
            ?: return
        runCatching {
            getProfileSummary(CachedFetchParams(forceRefresh = false)).first()
        }.onSuccess { summary ->
            if (state.value.status !is ProfileStatus.Ready) {
                sendIntent(
                    ProfileIntent.LoadSucceeded(
                        summary = summary,
                        notificationsEnabled = notificationsEnabled,
                    ),
                )
            }
        }
    }

    private fun loadProfile(forceRefresh: Boolean) {
        viewModelScope.launch {
            if (!forceRefresh && state.value.status is ProfileStatus.Ready) return@launch
            runCatching {
                val summary = getProfileSummary(CachedFetchParams(forceRefresh = forceRefresh)).first()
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
                            dailyPracticeCount = 0,
                            dailyGoal = DailyPracticeGoal.TARGET_SESSIONS,
                            copy = copy,
                        ),
                    ).first()
                    return@runCatching
                }
                val home = runCatching {
                    getHomeSummary(CachedFetchParams(forceRefresh = false)).first()
                }.getOrNull()
                syncPracticeNotifications(
                    SyncPracticeNotificationsParams(
                        enabled = true,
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
            -> loadProfile(forceRefresh = true)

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

    private fun saveDisplayName(displayName: String) {
        viewModelScope.launch {
            runCatching { updateDisplayName(displayName).first() }
                .onSuccess { sendIntent(ProfileIntent.EditNameSaveSucceeded(displayName)) }
                .onFailure { sendIntent(ProfileIntent.EditNameSaveFailed) }
        }
    }
}
