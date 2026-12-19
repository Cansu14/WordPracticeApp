package com.example.wordpracticeapp.presentation.practice.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.home.EnsureDemoPreviewUseCaseImpl
import com.example.wordpracticeapp.domain.library.ObserveUserWordsChangesUseCaseImpl
import com.example.wordpracticeapp.domain.practice.GetPracticeSessionConfigUseCaseImpl
import com.example.wordpracticeapp.domain.practice.PracticeSessionLaunch
import com.example.wordpracticeapp.domain.practice.SavePendingPracticeSessionLaunchUseCaseImpl
import com.example.wordpracticeapp.domain.cache.CachedFetchParams
import com.example.wordpracticeapp.domain.words.GetLibraryCategoriesUseCaseImpl
import com.example.wordpracticeapp.domain.words.toWordsLoadError
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class PracticeViewModel(
    private val ensureDemoPreview: EnsureDemoPreviewUseCaseImpl,
    private val getLibraryCategories: GetLibraryCategoriesUseCaseImpl,
    private val observeUserWordsChanges: ObserveUserWordsChangesUseCaseImpl,
    private val getPracticeSessionConfig: GetPracticeSessionConfigUseCaseImpl,
    private val savePendingPracticeSessionLaunch: SavePendingPracticeSessionLaunchUseCaseImpl,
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
        viewModelScope.launch {
            hydrateFromLocalCache()
        }
    }

    override fun sendIntent(event: PracticeIntent) {
        when (event) {
            PracticeIntent.Opened -> {
                super.sendIntent(event)
                loadCategories()
            }

            PracticeIntent.StartPracticeClicked -> persistAndStartPractice()

            else -> {
                super.sendIntent(event)
                if (event == PracticeIntent.ScreenResumed) {
                    refreshSessionConfig()
                }
            }
        }
    }

    private suspend fun hydrateFromLocalCache() {
        if (state.value.status is PracticeStatus.Ready) return
        runCatching {
            getLibraryCategories(CachedFetchParams(forceRefresh = false)).first()
        }.onSuccess { categories ->
            if (state.value.status !is PracticeStatus.Ready) {
                sendIntent(PracticeIntent.LoadSucceeded(categories))
                refreshSessionConfig()
            }
        }
    }

    private fun loadCategories() {
        viewModelScope.launch {
            if (state.value.status is PracticeStatus.Ready) return@launch
            runCatching {
                ensureDemoPreview(Unit).first()
                getLibraryCategories(CachedFetchParams(forceRefresh = false)).first()
            }.onSuccess { categories ->
                sendIntent(PracticeIntent.LoadSucceeded(categories))
                refreshSessionConfig()
            }.onFailure { throwable ->
                sendIntent(PracticeIntent.LoadFailed(throwable.toWordsLoadError()))
            }
        }
    }

    private fun refreshIfStale() {
        val status = state.value.status
        if (status !is PracticeStatus.Ready && status !is PracticeStatus.Error) return
        viewModelScope.launch {
            runCatching { getLibraryCategories(CachedFetchParams(forceRefresh = true)).first() }
                .onSuccess { categories ->
                    sendIntent(PracticeIntent.LoadSucceeded(categories))
                    refreshSessionConfig()
                }.onFailure { throwable ->
                    if (status is PracticeStatus.Ready) {
                        sendIntent(PracticeIntent.LoadFailed(throwable.toWordsLoadError()))
                    }
                }
        }
    }

    private fun refreshSessionConfig() {
        viewModelScope.launch {
            runCatching { getPracticeSessionConfig(Unit).first() }
                .onSuccess { config ->
                    sendIntent(PracticeIntent.SessionConfigLoaded(config))
                }
        }
    }

    private fun persistAndStartPractice() {
        viewModelScope.launch {
            val ready = state.value.status as? PracticeStatus.Ready ?: return@launch
            val launch = PracticeSessionLaunch(
                sessionConfig = ready.content.sessionConfig,
                categoryFilter = ready.content.categoryFilter,
                categoryCatalog = ready.content.categories,
            )
            runCatching { savePendingPracticeSessionLaunch(launch).first() }
                .onSuccess {
                    sendIntent(PracticeIntent.StartPracticePersistSucceeded(launch))
                }
                .onFailure {
                    sendIntent(PracticeIntent.StartPracticePersistFailed)
                }
        }
    }
}