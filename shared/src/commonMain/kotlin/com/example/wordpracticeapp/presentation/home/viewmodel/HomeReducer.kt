package com.example.wordpracticeapp.presentation.home.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.home.HomeSummary
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab

class HomeReducer : Reducer<HomeIntent, HomeState, HomeEffect> {
    override fun reduce(
        state: HomeState,
        intent: HomeIntent,
    ): Pair<HomeState, HomeEffect?> = when (intent) {
        HomeIntent.Opened,
        HomeIntent.RetryClicked,
        -> state.copy(status = HomeStatus.Loading) to null

        is HomeIntent.LoadSucceeded -> {
            val previousReady = state.status as? HomeStatus.Ready
            val content = intent.summary.toReadyContent().copy(
                wotdToggleInFlight = false,
                deletingWordIds = previousReady?.content?.deletingWordIds ?: emptySet(),
            )
            state.copy(status = HomeStatus.Ready(content)) to null
        }

        is HomeIntent.LoadFailed -> state.copy(
            status = HomeStatus.Error(intent.error),
        ) to null

        HomeIntent.WotdActionClicked -> updateReady(state) { content ->
            content.copy(wotdToggleInFlight = true)
        } to null

        HomeIntent.WotdActionFinished -> updateReady(state) { content ->
            content.copy(wotdToggleInFlight = false)
        } to null

        is HomeIntent.DeleteWordClicked -> updateReady(state) { content ->
            content.copy(deletingWordIds = content.deletingWordIds + intent.wordId)
        } to null

        is HomeIntent.DeleteWordSucceeded -> updateReady(state) { content ->
            val removed = content.recentWords.find { it.id == intent.wordId }
            val removedTodayWotd = removed?.sourcePoolWordId != null &&
                removed.sourcePoolWordId == content.wordOfTheDayPoolWordId
            content.copy(
                deletingWordIds = content.deletingWordIds - intent.wordId,
                recentWords = content.recentWords.filterNot { it.id == intent.wordId },
                wotdInMyWords = if (removedTodayWotd) false else content.wotdInMyWords,
            )
        } to null

        is HomeIntent.DeleteWordFailed -> updateReady(state) { content ->
            content.copy(deletingWordIds = content.deletingWordIds - intent.wordId)
        } to null

        is HomeIntent.BottomTabSelected -> state to intent.tab.toEffect()

        HomeIntent.PracticeSummaryClicked -> state to HomeEffect.NavigateToPractice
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
                sourcePoolWordId = word.sourcePoolWordId,
            )
        },
    )

    private fun WordPracticeMainTab.toEffect(): HomeEffect? = when (this) {
        WordPracticeMainTab.Home -> null
        WordPracticeMainTab.Words -> HomeEffect.NavigateToWords
        WordPracticeMainTab.Practice -> HomeEffect.NavigateToPractice
        WordPracticeMainTab.Profile -> HomeEffect.NavigateToProfile
    }
}