package com.example.wordpracticeapp.presentation.home.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.home.DailyPracticeGoal
import com.example.wordpracticeapp.domain.home.DeleteUserWordParams
import com.example.wordpracticeapp.domain.home.DeleteUserWordUseCaseImpl
import com.example.wordpracticeapp.domain.home.EnsureDemoPreviewUseCaseImpl
import com.example.wordpracticeapp.domain.cache.CachedFetchParams
import com.example.wordpracticeapp.domain.home.GetHomeSummaryUseCaseImpl
import com.example.wordpracticeapp.domain.home.HomeSummary
import com.example.wordpracticeapp.domain.home.ToggleTodayWotdParams
import com.example.wordpracticeapp.domain.home.toHomeLoadError
import com.example.wordpracticeapp.domain.home.ToggleTodayWotdUseCaseImpl
import com.example.wordpracticeapp.domain.language.GetUiLanguageUseCaseImpl
import com.example.wordpracticeapp.domain.library.NotifyUserWordsChangedUseCaseImpl
import com.example.wordpracticeapp.domain.library.ObserveUserWordsChangesUseCaseImpl
import com.example.wordpracticeapp.domain.notifications.GetNotificationPreferencesUseCaseImpl
import com.example.wordpracticeapp.domain.notifications.SyncPracticeNotificationsParams
import com.example.wordpracticeapp.domain.notifications.SyncPracticeNotificationsUseCaseImpl
import com.example.wordpracticeapp.domain.practice.ObservePracticeStatsChangesUseCaseImpl
import com.example.wordpracticeapp.presentation.components.foundation.WordActionErrorVisibleDuration
import com.example.wordpracticeapp.presentation.i18n.practiceNotificationCopy
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import kotlin.time.Duration.Companion.seconds

class HomeViewModel(
    private val ensureDemoPreview: EnsureDemoPreviewUseCaseImpl,
    private val getHomeSummary: GetHomeSummaryUseCaseImpl,
    private val toggleTodayWotd: ToggleTodayWotdUseCaseImpl,
    private val deleteUserWord: DeleteUserWordUseCaseImpl,
    private val observeUserWordsChanges: ObserveUserWordsChangesUseCaseImpl,
    private val notifyUserWordsChanged: NotifyUserWordsChangedUseCaseImpl,
    private val observePracticeStatsChanges: ObservePracticeStatsChangesUseCaseImpl,
    private val getNotificationPreferences: GetNotificationPreferencesUseCaseImpl,
    private val syncPracticeNotifications: SyncPracticeNotificationsUseCaseImpl,
    private val getUiLanguage: GetUiLanguageUseCaseImpl,
    reducer: HomeReducer,
    initialState: HomeState = HomeState(),
) : BaseViewModel<HomeIntent, HomeState, HomeEffect>(
    initialState,
    reducer,
) {
    private var actionErrorDismissJob: Job? = null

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
    override fun sendIntent(event: HomeIntent) {
        when (event) {
            HomeIntent.WotdActionClicked -> {
                // Reducer no-ops if wotdToggleInFlight; use before/after to detect real transition.
                val beforeInFlight = (state.value.status as? HomeStatus.Ready)?.content?.wotdToggleInFlight == true
                super.sendIntent(event)
                val afterInFlight = (state.value.status as? HomeStatus.Ready)?.content?.wotdToggleInFlight == true
                if (!beforeInFlight && afterInFlight) {
                    cancelActionErrorDismiss()
                    toggleWotd()
                }
            }

            is HomeIntent.DeleteWordClicked -> {
                // Reducer no-ops if wordId already deleting; use before/after to detect real enqueue.
                val before = (state.value.status as? HomeStatus.Ready)?.content?.deletingWordIds.orEmpty()
                super.sendIntent(event)
                val after = (state.value.status as? HomeStatus.Ready)?.content?.deletingWordIds.orEmpty()
                if (event.wordId in after && event.wordId !in before) {
                    cancelActionErrorDismiss()
                    deleteWord(event.wordId)
                }
            }

            else -> {
                super.sendIntent(event)
                when (event) {
                    HomeIntent.Opened -> loadInitialSummary()
                    HomeIntent.ScreenResumed -> refreshIfStale()
                    is HomeIntent.WotdActionFailed,
                    is HomeIntent.DeleteWordFailed,
                    -> scheduleActionErrorDismiss()
                    else -> Unit
                }
            }
        }
    }

    private fun scheduleActionErrorDismiss() {
        actionErrorDismissJob?.cancel()
        actionErrorDismissJob = viewModelScope.launch {
            delay(WordActionErrorVisibleDuration)
            sendIntent(HomeIntent.ActionErrorDismissed)
        }
    }

    private fun cancelActionErrorDismiss() {
        actionErrorDismissJob?.cancel()
        actionErrorDismissJob = null
    }

    private suspend fun hydrateFromLocalCache() {
        if (state.value.status is HomeStatus.Ready) return
        runCatching {
            getHomeSummary(CachedFetchParams(forceRefresh = false)).first()
        }.onSuccess { summary ->
            if (state.value.status !is HomeStatus.Ready) {
                sendIntent(HomeIntent.LoadSucceeded(summary))
            }
        }
    }

    private fun loadInitialSummary() {
        viewModelScope.launch {
            if (state.value.status is HomeStatus.Ready) return@launch
            runCatching {
                ensureDemoPreview(Unit).first()
                getHomeSummary(CachedFetchParams(forceRefresh = false)).first()
            }
                .onSuccess { summary ->
                    sendIntent(HomeIntent.LoadSucceeded(summary))
                    syncNotifications(summary)
                }
                .onFailure { throwable -> sendIntent(HomeIntent.LoadFailed(throwable.toHomeLoadError())) }
        }
    }

    private fun loadSummary() {
        viewModelScope.launch {
            runCatching { getHomeSummary(CachedFetchParams(forceRefresh = true)).first() }
                .onSuccess { summary ->
                    sendIntent(HomeIntent.LoadSucceeded(summary))
                    syncNotifications(summary)
                }
                .onFailure { throwable -> sendIntent(HomeIntent.LoadFailed(throwable.toHomeLoadError())) }
        }
    }

    private suspend fun syncNotifications(summary: HomeSummary) {
        runCatching {
            val enabled = getNotificationPreferences(Unit).first()
            val language = getUiLanguage(Unit).first()
            syncPracticeNotifications(
                SyncPracticeNotificationsParams(
                    enabled = enabled,
                    dailyPracticeCount = summary.dailyPracticeCount,
                    dailyGoal = DailyPracticeGoal.TARGET_SESSIONS,
                    copy = uiStrings(language).practiceNotificationCopy(),
                ),
            ).first()
        }
    }

    private fun refreshIfStale() {
        when (val status = state.value.status) {
            is HomeStatus.Ready -> {
                if (status.content.wotdToggleInFlight) return
                loadSummary()
            }
            is HomeStatus.Error -> loadSummary()
            else -> Unit
        }
    }

    private fun toggleWotd() {
        val ready = state.value.status as? HomeStatus.Ready ?: return
        val addToMyWords = !ready.content.wotdInMyWords
        viewModelScope.launch {
            var libraryChanged = false
            try {
                val summary = withTimeout(25.seconds) {
                    toggleTodayWotd(ToggleTodayWotdParams(addToMyWords = addToMyWords)).first()
                    getHomeSummary(CachedFetchParams(forceRefresh = true)).first()
                }
                sendIntent(HomeIntent.LoadSucceeded(summary))
                libraryChanged = true
            } catch (_: Throwable) {
                val reloaded = runCatching {
                    getHomeSummary(CachedFetchParams(forceRefresh = true)).first()
                }.getOrNull()
                if (reloaded != null) {
                    sendIntent(HomeIntent.LoadSucceeded(reloaded))
                    libraryChanged = true
                    if (reloaded.wotdInMyWords != addToMyWords) {
                        sendIntent(HomeIntent.WotdActionFailed(wasAdding = addToMyWords))
                    }
                } else {
                    sendIntent(HomeIntent.WotdActionFailed(wasAdding = addToMyWords))
                }
            } finally {
                sendIntent(HomeIntent.WotdActionFinished)
                if (libraryChanged) {
                    notifyUserWordsChanged(Unit).first()
                }
            }
        }
    }

    private fun deleteWord(wordId: String) {
        viewModelScope.launch {
            runCatching {
                deleteUserWord(DeleteUserWordParams(wordId = wordId)).first()
            }.onSuccess {
                notifyUserWordsChanged(Unit).first()
            }.onFailure {
                sendIntent(HomeIntent.DeleteWordFailed(wordId))
            }
        }
    }

}