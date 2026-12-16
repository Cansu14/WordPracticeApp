package com.example.wordpracticeapp.presentation.filtercards.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.practice.GetPracticeSessionConfigUseCaseImpl
import com.example.wordpracticeapp.domain.practice.SavePracticeSessionConfigUseCaseImpl
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class FilterCardsViewModel(
    private val getPracticeSessionConfig: GetPracticeSessionConfigUseCaseImpl,
    private val savePracticeSessionConfig: SavePracticeSessionConfigUseCaseImpl,
    reducer: FilterCardsReducer,
) : BaseViewModel<FilterCardsIntent, FilterCardsState, FilterCardsEffect>(
    initialState = FilterCardsState(),
    reducer = reducer,
) {
    override fun sendIntent(event: FilterCardsIntent) {
        when (event) {
            FilterCardsIntent.Opened -> {
                super.sendIntent(event)
                loadSessionConfig()
            }

            FilterCardsIntent.ApplyFiltersClicked -> saveSessionConfig()

            else -> super.sendIntent(event)
        }
    }

    private fun loadSessionConfig() {
        viewModelScope.launch {
            runCatching { getPracticeSessionConfig(Unit).first() }
                .onSuccess { config ->
                    sendIntent(FilterCardsIntent.SessionConfigLoadSucceeded(config))
                }
                .onFailure {
                    sendIntent(FilterCardsIntent.SessionConfigLoadFailed)
                }
        }
    }

    private fun saveSessionConfig() {
        val ready = state.value.status as? FilterCardsStatus.Ready ?: return
        viewModelScope.launch {
            runCatching { savePracticeSessionConfig(ready.content.sessionConfig).first() }
                .onSuccess { sendIntent(FilterCardsIntent.ApplyFiltersSaveSucceeded) }
                .onFailure { sendIntent(FilterCardsIntent.ApplyFiltersSaveFailed) }
        }
    }
}