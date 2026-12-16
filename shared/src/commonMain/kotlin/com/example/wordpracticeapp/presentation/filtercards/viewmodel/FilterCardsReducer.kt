package com.example.wordpracticeapp.presentation.filtercards.viewmodel

import com.example.wordpracticeapp.common.base.Reducer

class FilterCardsReducer : Reducer<FilterCardsIntent, FilterCardsState, FilterCardsEffect> {
    override fun reduce(
        state: FilterCardsState,
        intent: FilterCardsIntent,
    ): Pair<FilterCardsState, FilterCardsEffect?> = when (intent) {
        FilterCardsIntent.Opened -> state.copy(status = FilterCardsStatus.Loading) to null

        is FilterCardsIntent.SessionConfigLoadSucceeded -> state.copy(
            status = FilterCardsStatus.Ready(
                content = FilterCardsReadyContent(sessionConfig = intent.config),
            ),
        ) to null

        FilterCardsIntent.SessionConfigLoadFailed -> state.copy(
            status = FilterCardsStatus.Error(FilterCardsError.LoadConfig),
        ) to null

        FilterCardsIntent.BackClicked -> state to FilterCardsEffect.NavigateBack

        is FilterCardsIntent.LanguageDirectionSelected -> updateReady(state) { content ->
            content.copy(
                sessionConfig = content.sessionConfig.copy(languageDirection = intent.direction),
                actionError = null,
            )
        } to null

        is FilterCardsIntent.ChallengeModeSelected -> updateReady(state) { content ->
            content.copy(
                sessionConfig = content.sessionConfig.copy(challengeMode = intent.mode),
                actionError = null,
            )
        } to null

        is FilterCardsIntent.CardCountSelected -> updateReady(state) { content ->
            content.copy(
                sessionConfig = content.sessionConfig.copy(cardCount = intent.count),
                actionError = null,
            )
        } to null

        FilterCardsIntent.ApplyFiltersClicked -> state to null

        FilterCardsIntent.ApplyFiltersSaveSucceeded ->
            state to FilterCardsEffect.NavigateBack

        FilterCardsIntent.ApplyFiltersSaveFailed -> updateReady(state) { content ->
            content.copy(actionError = FilterCardsError.SaveConfig)
        } to null
    }

    private fun updateReady(
        state: FilterCardsState,
        transform: (FilterCardsReadyContent) -> FilterCardsReadyContent,
    ): FilterCardsState {
        val ready = state.status as? FilterCardsStatus.Ready ?: return state
        return state.copy(status = FilterCardsStatus.Ready(transform(ready.content)))
    }
}