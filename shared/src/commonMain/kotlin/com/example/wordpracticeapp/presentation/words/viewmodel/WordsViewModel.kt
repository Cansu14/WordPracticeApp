package com.example.wordpracticeapp.presentation.words.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.home.DeleteUserWordParams
import com.example.wordpracticeapp.domain.home.DeleteUserWordUseCaseImpl
import com.example.wordpracticeapp.domain.home.EnsureDemoPreviewUseCaseImpl
import com.example.wordpracticeapp.domain.cache.CachedFetchParams
import com.example.wordpracticeapp.domain.words.GetWordsLibraryUseCaseImpl
import com.example.wordpracticeapp.domain.words.toWordsLoadError
import com.example.wordpracticeapp.domain.library.NotifyUserWordsChangedUseCaseImpl
import com.example.wordpracticeapp.domain.library.ObserveUserWordsChangesUseCaseImpl
import com.example.wordpracticeapp.presentation.components.foundation.WordActionErrorVisibleDuration
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class WordsViewModel(
    private val ensureDemoPreview: EnsureDemoPreviewUseCaseImpl,
    private val getWordsLibrary: GetWordsLibraryUseCaseImpl,
    private val deleteUserWord: DeleteUserWordUseCaseImpl,
    private val observeUserWordsChanges: ObserveUserWordsChangesUseCaseImpl,
    private val notifyUserWordsChanged: NotifyUserWordsChangedUseCaseImpl,
    reducer: WordsReducer,
) : BaseViewModel<WordsIntent, WordsState, WordsEffect>(
    initialState = WordsState(),
    reducer = reducer,
) {
    private var actionErrorDismissJob: Job? = null

    init {
        viewModelScope.launch {
            observeUserWordsChanges(Unit).collect {
                refreshIfStale()
            }
        }
        viewModelScope.launch {
            hydrateFromLocalCache()
        }
    }

    override fun sendIntent(event: WordsIntent) {
        val deletingBefore = (state.value.status as? WordsStatus.Ready)
            ?.content
            ?.deletingWordIds
            .orEmpty()
        super.sendIntent(event)
        when (event) {
            is WordsIntent.DeleteWordClicked -> {
                val deletingAfter = (state.value.status as? WordsStatus.Ready)
                    ?.content
                    ?.deletingWordIds
                    .orEmpty()
                if (event.wordId in deletingAfter && event.wordId !in deletingBefore) {
                    cancelActionErrorDismiss()
                    deleteWord(event.wordId)
                }
            }

            WordsIntent.Opened -> loadInitialLibrary()
            WordsIntent.ScreenResumed -> refreshIfStale()
            is WordsIntent.DeleteWordFailed -> scheduleActionErrorDismiss()
            else -> Unit
        }
    }

    private fun scheduleActionErrorDismiss() {
        actionErrorDismissJob?.cancel()
        actionErrorDismissJob = viewModelScope.launch {
            delay(WordActionErrorVisibleDuration)
            sendIntent(WordsIntent.ActionErrorDismissed)
        }
    }

    private fun cancelActionErrorDismiss() {
        actionErrorDismissJob?.cancel()
        actionErrorDismissJob = null
    }

    private suspend fun hydrateFromLocalCache() {
        if (state.value.status is WordsStatus.Ready) return
        runCatching {
            getWordsLibrary(CachedFetchParams(forceRefresh = false)).first()
        }.onSuccess { library ->
            if (state.value.status !is WordsStatus.Ready) {
                sendIntent(WordsIntent.LoadSucceeded(library))
            }
        }
    }

    private fun loadInitialLibrary() {
        viewModelScope.launch {
            if (state.value.status is WordsStatus.Ready) return@launch
            runCatching {
                ensureDemoPreview(Unit).first()
                getWordsLibrary(CachedFetchParams(forceRefresh = false)).first()
            }
                .onSuccess { library -> sendIntent(WordsIntent.LoadSucceeded(library)) }
                .onFailure { throwable -> sendIntent(WordsIntent.LoadFailed(throwable.toWordsLoadError())) }
        }
    }

    private fun loadLibrary() {
        viewModelScope.launch {
            runCatching { getWordsLibrary(CachedFetchParams(forceRefresh = true)).first() }
                .onSuccess { library -> sendIntent(WordsIntent.LoadSucceeded(library)) }
                .onFailure { throwable -> sendIntent(WordsIntent.LoadFailed(throwable.toWordsLoadError())) }
        }
    }

    private fun refreshIfStale() {
        when (state.value.status) {
            is WordsStatus.Ready,
            is WordsStatus.Error,
            -> loadLibrary()
            else -> Unit
        }
    }

    private fun deleteWord(wordId: String) {
        viewModelScope.launch {
            runCatching {
                deleteUserWord(DeleteUserWordParams(wordId = wordId)).first()
            }.onSuccess {
                notifyUserWordsChanged(Unit).first()
            }.onFailure {
                sendIntent(WordsIntent.DeleteWordFailed(wordId))
            }
        }
    }
}
