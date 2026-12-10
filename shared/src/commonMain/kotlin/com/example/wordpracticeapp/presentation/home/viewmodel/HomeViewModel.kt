package com.example.wordpracticeapp.presentation.home.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.home.DeleteUserWordParams
import com.example.wordpracticeapp.domain.home.DeleteUserWordUseCaseImpl
import com.example.wordpracticeapp.domain.home.EnsureDemoPreviewUseCaseImpl
import com.example.wordpracticeapp.domain.home.GetHomeSummaryUseCaseImpl
import com.example.wordpracticeapp.domain.home.ToggleTodayWotdParams
import com.example.wordpracticeapp.domain.home.toHomeLoadError
import com.example.wordpracticeapp.domain.home.ToggleTodayWotdUseCaseImpl
import com.example.wordpracticeapp.domain.library.NotifyUserWordsChangedUseCaseImpl
import com.example.wordpracticeapp.domain.library.ObserveUserWordsChangesUseCaseImpl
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
    reducer: HomeReducer,
    initialState: HomeState = HomeState(),
) : BaseViewModel<HomeIntent, HomeState, HomeEffect>(
    initialState,
    reducer,
) {
    init {
        viewModelScope.launch {
            observeUserWordsChanges(Unit).collect {
                refreshIfStale()
            }
        }
    }
    override fun sendIntent(event: HomeIntent) {
        when (event) {
            HomeIntent.WotdActionClicked -> {
                val ready = state.value.status as? HomeStatus.Ready ?: return
                if (ready.content.wotdToggleInFlight) return
                super.sendIntent(event)
                toggleWotd()
            }

            is HomeIntent.DeleteWordClicked -> {
                val ready = state.value.status as? HomeStatus.Ready ?: return
                if (ready.content.deletingWordIds.contains(event.wordId)) return
                super.sendIntent(event)
                deleteWord(event.wordId)
            }

            else -> {
                super.sendIntent(event)
                when (event) {
                    HomeIntent.Opened -> loadInitialSummary()
                    HomeIntent.RetryClicked -> loadSummary()
                    HomeIntent.ScreenResumed -> refreshIfStale()
                    else -> Unit
                }
            }
        }
    }

    private fun loadInitialSummary() {
        viewModelScope.launch {
            runCatching {
                ensureDemoPreview(Unit).first()
                getHomeSummary(Unit).first()
            }
                .onSuccess { summary -> sendIntent(HomeIntent.LoadSucceeded(summary)) }
                .onFailure { throwable -> sendIntent(HomeIntent.LoadFailed(throwable.toHomeLoadError())) }
        }
    }

    private fun loadSummary() {
        viewModelScope.launch {
            runCatching { getHomeSummary(Unit).first() }
                .onSuccess { summary -> sendIntent(HomeIntent.LoadSucceeded(summary)) }
                .onFailure { throwable -> sendIntent(HomeIntent.LoadFailed(throwable.toHomeLoadError())) }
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
                    getHomeSummary(Unit).first()
                }
                sendIntent(HomeIntent.LoadSucceeded(summary))
                libraryChanged = true
            } catch (_: Throwable) {
                runCatching { getHomeSummary(Unit).first() }
                    .onSuccess { summary ->
                        sendIntent(HomeIntent.LoadSucceeded(summary))
                        libraryChanged = true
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