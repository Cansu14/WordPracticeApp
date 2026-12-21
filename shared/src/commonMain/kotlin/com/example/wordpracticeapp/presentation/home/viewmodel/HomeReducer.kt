package com.example.wordpracticeapp.presentation.home.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.home.HomeSummary
import com.example.wordpracticeapp.presentation.components.foundation.WordActionError
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordLaunch

class HomeReducer : Reducer<HomeIntent, HomeState, HomeEffect> {
    override fun reduce(
        state: HomeState,
        intent: HomeIntent,
    ): Pair<HomeState, HomeEffect?> = when (intent) {
        HomeIntent.Opened -> when (state.status) {
            is HomeStatus.Ready,
            is HomeStatus.Error,
            -> state to null
            else -> state.copy(status = HomeStatus.Loading) to null
        }

        HomeIntent.ScreenResumed -> state to null

        is HomeIntent.LoadSucceeded -> {
            val previous = state.status as? HomeStatus.Ready
            val content = intent.summary.toReadyContent().copy(
                wotdToggleInFlight = false,
                deletingWordIds = emptySet(),
                editWordLaunch = null,
                actionError = previous?.content?.actionError,
            )
            state.copy(status = HomeStatus.Ready(content)) to null
        }

        is HomeIntent.LoadFailed -> state.copy(
            status = HomeStatus.Error(intent.error),
        ) to null

        HomeIntent.WotdActionClicked -> updateReady(state) { content ->
            if (content.wotdToggleInFlight) content
            else content.copy(wotdToggleInFlight = true, actionError = null)
        } to null

        HomeIntent.WotdActionFinished -> updateReady(state) { content ->
            content.copy(wotdToggleInFlight = false)
        } to null

        is HomeIntent.WotdActionFailed -> updateReady(state) { content ->
            content.copy(
                actionError = if (intent.wasAdding) {
                    WordActionError.AddFailed
                } else {
                    WordActionError.RemoveFailed
                },
            )
        } to null

        is HomeIntent.DeleteWordClicked -> updateReady(state) { content ->
            if (intent.wordId in content.deletingWordIds) content
            else content.copy(
                deletingWordIds = content.deletingWordIds + intent.wordId,
                actionError = null,
            )
        } to null

        is HomeIntent.DeleteWordFailed -> updateReady(state) { content ->
            content.copy(
                deletingWordIds = content.deletingWordIds - intent.wordId,
                actionError = WordActionError.DeleteFailed(intent.wordId),
            )
        } to null

        HomeIntent.ActionErrorDismissed -> updateReady(state) { content ->
            content.copy(actionError = null)
        } to null

        is HomeIntent.WordCardClicked -> updateReady(state) { content ->
            val word = content.recentWords.find { it.id == intent.wordId } ?: return@updateReady content
            content.copy(
                editWordLaunch = EditWordLaunch(
                    wordId = word.id,
                    term = word.term,
                    translation = word.translation,
                    categoryId = word.categoryId,
                    categoryName = word.categoryName,
                    note = word.note,
                ),
            )
        } to null

        HomeIntent.EditWordDismissed -> updateReady(state) { content ->
            content.copy(editWordLaunch = null)
        } to null
    }

    private fun updateReady(
        state: HomeState,
        transform: (HomeReadyContent) -> HomeReadyContent,
    ): HomeState {
        val ready = state.status as? HomeStatus.Ready ?: return state
        return state.copy(status = HomeStatus.Ready(transform(ready.content)))
    }

    private fun HomeSummary.toReadyContent() = HomeReadyContent(
        dailyPracticeCount = dailyPracticeCount,
        wordOfTheDayPoolWordId = wordOfTheDay.poolWordId,
        wordOfTheDayTerm = wordOfTheDay.term,
        wordOfTheDayTranslation = wordOfTheDay.translation,
        wotdInMyWords = wotdInMyWords,
        recentWords = recentlyAddedWords.map { word ->
            HomeRecentWord(
                id = word.id,
                term = word.term,
                translation = word.translation,
                categoryName = word.categoryName,
                categoryId = word.categoryId,
                note = word.note,
                masteryScore = word.masteryScore,
                sourcePoolWordId = word.sourcePoolWordId,
            )
        },
    )
}
