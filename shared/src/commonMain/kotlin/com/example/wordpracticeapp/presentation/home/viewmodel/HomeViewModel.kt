package com.example.wordpracticeapp.presentation.home.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.data.home.isLikelyNetworkError
import com.example.wordpracticeapp.domain.home.DeleteUserWordParams
import com.example.wordpracticeapp.domain.home.DeleteUserWordUseCaseImpl
import com.example.wordpracticeapp.domain.home.GetHomeSummaryUseCaseImpl
import com.example.wordpracticeapp.domain.home.HomeLoadError
import com.example.wordpracticeapp.domain.home.ToggleTodayWotdParams
import com.example.wordpracticeapp.domain.home.ToggleTodayWotdUseCaseImpl
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import kotlin.time.Duration.Companion.seconds

class HomeViewModel(
    private val getHomeSummary: GetHomeSummaryUseCaseImpl,
    private val toggleTodayWotd: ToggleTodayWotdUseCaseImpl,
    private val deleteUserWord: DeleteUserWordUseCaseImpl,
    reducer: HomeReducer,
    initialState: HomeState = HomeState(),
) : BaseViewModel<HomeIntent, HomeState, HomeEffect>(
    initialState,
    reducer,
) {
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
                    HomeIntent.Opened,
                    HomeIntent.RetryClicked,
                    -> loadSummary()
                    else -> Unit
                }
            }
        }
    }

    private fun loadSummary() {
        viewModelScope.launch {
            runCatching { getHomeSummary(Unit).first() }
                .onSuccess { summary -> sendIntent(HomeIntent.LoadSucceeded(summary)) }
                .onFailure { throwable -> sendIntent(HomeIntent.LoadFailed(throwable.toHomeLoadError())) }
        }
    }

    private fun toggleWotd() {
        val ready = state.value.status as? HomeStatus.Ready ?: return
        val addToMyWords = !ready.content.wotdInMyWords
        viewModelScope.launch {
            try {
                val summary = withTimeout(25.seconds) {
                    toggleTodayWotd(ToggleTodayWotdParams(addToMyWords = addToMyWords)).first()
                    getHomeSummary(Unit).first()
                }
                sendIntent(HomeIntent.LoadSucceeded(summary))
            } catch (_: Throwable) {
                runCatching { getHomeSummary(Unit).first() }
                    .onSuccess { summary -> sendIntent(HomeIntent.LoadSucceeded(summary)) }
            } finally {
                sendIntent(HomeIntent.WotdActionFinished)
            }
        }
    }

    private fun deleteWord(wordId: String) {
        viewModelScope.launch {
            runCatching {
                deleteUserWord(DeleteUserWordParams(wordId = wordId)).first()
            }.onSuccess {
                sendIntent(HomeIntent.DeleteWordSucceeded(wordId))
            }.onFailure {
                sendIntent(HomeIntent.DeleteWordFailed(wordId))
            }
        }
    }

    private fun Throwable.toHomeLoadError(): HomeLoadError =
        if (isLikelyNetworkError()) HomeLoadError.Network else HomeLoadError.Unknown(this)
}