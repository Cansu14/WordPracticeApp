package com.example.wordpracticeapp.presentation.words.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.home.DeleteUserWordParams
import com.example.wordpracticeapp.domain.home.DeleteUserWordUseCaseImpl
import com.example.wordpracticeapp.domain.home.EnsureDemoPreviewUseCaseImpl
import com.example.wordpracticeapp.domain.words.GetWordsLibraryUseCaseImpl
import com.example.wordpracticeapp.domain.words.toWordsLoadError
import com.example.wordpracticeapp.domain.library.NotifyUserWordsChangedUseCaseImpl
import com.example.wordpracticeapp.domain.library.ObserveUserWordsChangesUseCaseImpl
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
    init {
        viewModelScope.launch {
            observeUserWordsChanges(Unit).collect {
                refreshIfStale()
            }
        }
    }
    override fun sendIntent(event: WordsIntent) {
        when (event) {
            is WordsIntent.DeleteWordClicked -> {
                val ready = state.value.status as? WordsStatus.Ready ?: return
                if (ready.content.deletingWordIds.contains(event.wordId)) return
                super.sendIntent(event)
                deleteWord(event.wordId)
            }

            else -> {
                super.sendIntent(event)
                when (event) {
                    WordsIntent.Opened -> loadInitialLibrary()
                    WordsIntent.RetryClicked -> loadLibrary()
                    WordsIntent.ScreenResumed -> refreshIfStale()
                    else -> Unit
                }
            }
        }
    }

    private fun loadInitialLibrary() {
        viewModelScope.launch {
            runCatching {
                ensureDemoPreview(Unit).first()
                getWordsLibrary(Unit).first()
            }
                .onSuccess { library -> sendIntent(WordsIntent.LoadSucceeded(library)) }
                .onFailure { throwable -> sendIntent(WordsIntent.LoadFailed(throwable.toWordsLoadError())) }
        }
    }

    private fun loadLibrary() {
        viewModelScope.launch {
            runCatching { getWordsLibrary(Unit).first() }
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