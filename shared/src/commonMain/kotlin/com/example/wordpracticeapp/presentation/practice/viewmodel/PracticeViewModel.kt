package com.example.wordpracticeapp.presentation.practice.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.home.EnsureDemoPreviewUseCaseImpl
import com.example.wordpracticeapp.domain.library.ObserveUserWordsChangesUseCaseImpl
import com.example.wordpracticeapp.domain.words.GetWordsLibraryUseCaseImpl
import com.example.wordpracticeapp.domain.words.toWordsLoadError
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class PracticeViewModel(
    private val ensureDemoPreview: EnsureDemoPreviewUseCaseImpl,
    private val getWordsLibrary: GetWordsLibraryUseCaseImpl,
    private val observeUserWordsChanges: ObserveUserWordsChangesUseCaseImpl,
    reducer: PracticeReducer,
) : BaseViewModel<PracticeIntent, PracticeState, PracticeEffect>(
    initialState = PracticeState(),
    reducer = reducer,
) {
    init {
        viewModelScope.launch {
            observeUserWordsChanges(Unit).collect {
                refreshIfStale()
            }
        }
    }

    override fun sendIntent(event: PracticeIntent) {
        super.sendIntent(event)
        when (event) {
            PracticeIntent.Opened -> loadInitial()
            PracticeIntent.ScreenResumed -> refreshIfStale()
            else -> Unit
        }
    }

    private fun loadInitial() {
        viewModelScope.launch {
            runCatching {
                ensureDemoPreview(Unit).first()
                getWordsLibrary(Unit).first()
            }.onSuccess { library ->
                sendIntent(PracticeIntent.LoadSucceeded(library))
            }.onFailure { throwable ->
                sendIntent(PracticeIntent.LoadFailed(throwable.toWordsLoadError()))
            }
        }
    }

    private fun refreshIfStale() {
        val status = state.value.status
        if (status !is PracticeStatus.Ready && status !is PracticeStatus.Error) return
        viewModelScope.launch {
            runCatching { getWordsLibrary(Unit).first() }
                .onSuccess { library ->
                    sendIntent(PracticeIntent.LoadSucceeded(library))
                }.onFailure { throwable ->
                    if (status is PracticeStatus.Ready) {
                        sendIntent(PracticeIntent.LoadFailed(throwable.toWordsLoadError()))
                    }
                }
        }
    }
}