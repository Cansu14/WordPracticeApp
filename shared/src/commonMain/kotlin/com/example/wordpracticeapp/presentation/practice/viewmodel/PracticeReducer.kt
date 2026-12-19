package com.example.wordpracticeapp.presentation.practice.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeSessionConfig
import com.example.wordpracticeapp.presentation.components.foundation.WordActionError
import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.LibraryCategoryFilter
import com.example.wordpracticeapp.domain.words.toggled

class PracticeReducer : Reducer<PracticeIntent, PracticeState, PracticeEffect> {
    override fun reduce(
        state: PracticeState,
        intent: PracticeIntent,
    ): Pair<PracticeState, PracticeEffect?> = when (intent) {
        PracticeIntent.Opened -> when (state.status) {
            is PracticeStatus.Ready,
            is PracticeStatus.Error,
            -> state to null
            else -> state.copy(status = PracticeStatus.Loading) to null
        }

        PracticeIntent.ScreenResumed -> state to null

        is PracticeIntent.LoadSucceeded -> {
            val previous = state.status as? PracticeStatus.Ready
            val content = intent.categories.toReadyContent(
                preserveFilter = previous?.content?.categoryFilter,
                preserveSessionConfig = previous?.content?.sessionConfig,
            )
            state.copy(status = PracticeStatus.Ready(content)) to null
        }

        is PracticeIntent.LoadFailed -> state.copy(
            status = PracticeStatus.Error(intent.error),
        ) to null

        is PracticeIntent.CategoryChipClicked -> updateReady(state) { content ->
            content.copy(
                categoryFilter = content.categoryFilter.toggled(intent.categoryId),
                actionError = null,
            )
        } to null

        PracticeIntent.FilterCardsClicked -> updateReady(state) { content ->
            content.copy(actionError = null)
        } to PracticeEffect.NavigateToFilterCards

        PracticeIntent.StartPracticeClicked -> state to null

        is PracticeIntent.StartPracticePersistSucceeded ->
            state to PracticeEffect.NavigateToPracticeSession(intent.launch)

        PracticeIntent.StartPracticePersistFailed -> updateReady(state) { content ->
            content.copy(actionError = WordActionError.StartPracticeFailed)
        } to null

        is PracticeIntent.SessionConfigLoaded -> updateReady(state) { content ->
            content.copy(sessionConfig = intent.config)
        } to null
    }

    private fun updateReady(
        state: PracticeState,
        transform: (PracticeReadyContent) -> PracticeReadyContent,
    ): PracticeState {
        val ready = state.status as? PracticeStatus.Ready ?: return state
        return state.copy(status = PracticeStatus.Ready(transform(ready.content)))
    }

    private fun List<LibraryCategory>.toReadyContent(
        preserveFilter: LibraryCategoryFilter? = null,
        preserveSessionConfig: PracticeSessionConfig? = null,
    ): PracticeReadyContent = PracticeReadyContent(
        categories = this,
        categoryFilter = preserveFilter ?: LibraryCategoryFilter.All,
        sessionConfig = preserveSessionConfig ?: PracticeSessionConfig.Default,
    )
}