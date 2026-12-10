package com.example.wordpracticeapp.presentation.home.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.home.HomeSummary
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryLaunch

class HomeReducer : Reducer<HomeIntent, HomeState, HomeEffect> {
    override fun reduce(
        state: HomeState,
        intent: HomeIntent,
    ): Pair<HomeState, HomeEffect?> = when (intent) {
        HomeIntent.Opened,
        HomeIntent.RetryClicked,
        -> state.copy(status = HomeStatus.Loading) to null

        HomeIntent.ScreenResumed -> state to null

        is HomeIntent.LoadSucceeded -> {
            val content = intent.summary.toReadyContent().copy(
                wotdToggleInFlight = false,
                deletingWordIds = emptySet(),
                setCategoryLaunch = null,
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

        is HomeIntent.DeleteWordFailed -> updateReady(state) { content ->
            content.copy(deletingWordIds = content.deletingWordIds - intent.wordId)
        } to null

        is HomeIntent.BottomTabSelected -> state to intent.tab.toEffect()

        HomeIntent.PracticeSummaryClicked -> state to HomeEffect.NavigateToPractice

        is HomeIntent.WordCardClicked -> updateReady(state) { content ->
            val word = content.recentWords.find { it.id == intent.wordId } ?: return@updateReady content
            content.copy(
                setCategoryLaunch = SetCategoryLaunch(
                    wordId = word.id,
                    term = word.term,
                    translation = word.translation,
                    categoryId = word.categoryId,
                    categoryName = word.categoryName,
                ),
            )
        } to null

        HomeIntent.SetCategoryDismissed -> updateReady(state) { content ->
            content.copy(setCategoryLaunch = null)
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