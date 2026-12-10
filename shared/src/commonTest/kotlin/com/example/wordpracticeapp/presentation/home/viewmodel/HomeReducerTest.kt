package com.example.wordpracticeapp.presentation.home.viewmodel

import com.example.wordpracticeapp.domain.home.HomeLoadError
import com.example.wordpracticeapp.domain.home.HomeSummary
import com.example.wordpracticeapp.domain.home.UserWordCard
import com.example.wordpracticeapp.domain.home.WordOfTheDay
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

class HomeReducerTest {
    private val reducer = HomeReducer()

    @Test
    fun opened_setsLoading() {
        val (next, effect) = reducer.reduce(HomeState(), HomeIntent.Opened)
        assertEquals(HomeStatus.Loading, next.status)
        assertEquals(null, effect)
    }

    @Test
    fun loadSucceeded_populatesReady() {
        val summary = HomeSummary(
            practiceDate = "2026-03-20",
            dailyPracticeCount = 2,
            wordOfTheDay = WordOfTheDay("pool", "hello", "merhaba"),
            wotdInMyWords = false,
            recentlyAddedWords = listOf(
                UserWordCard("w1", "a", "b", categoryName = null),
            ),
        )
        val (next, effect) = reducer.reduce(
            HomeState(status = HomeStatus.Loading),
            HomeIntent.LoadSucceeded(summary),
        )
        val ready = next.status as HomeStatus.Ready
        assertEquals(2, ready.content.dailyPracticeCount)
        assertEquals("hello", ready.content.wordOfTheDayTerm)
        assertEquals(1, ready.content.recentWords.size)
        assertEquals(null, effect)
    }

    @Test
    fun loadFailed_setsError() {
        val (next, _) = reducer.reduce(
            HomeState(status = HomeStatus.Loading),
            HomeIntent.LoadFailed(HomeLoadError.Network),
        )
        assertIs<HomeStatus.Error>(next.status)
    }

    @Test
    fun practiceSummary_emitsNavigateEffect() {
        val (next, effect) = reducer.reduce(
            HomeState(status = HomeStatus.Ready(previewReady())),
            HomeIntent.PracticeSummaryClicked,
        )
        assertIs<HomeStatus.Ready>(next.status)
        assertIs<HomeEffect.NavigateToPractice>(effect)
    }

    @Test
    fun bottomTabWords_emitsNavigateEffect() {
        val (_, effect) = reducer.reduce(
            HomeState(status = HomeStatus.Ready(previewReady())),
            HomeIntent.BottomTabSelected(WordPracticeMainTab.Words),
        )
        assertIs<HomeEffect.NavigateToWords>(effect)
    }

    @Test
    fun deleteWordSucceeded_removesCard() {
        val (next, _) = reducer.reduce(
            HomeState(
                status = HomeStatus.Ready(
                    previewReady().copy(
                        recentWords = listOf(
                            HomeRecentWord("keep", "a", "b", null),
                            HomeRecentWord("drop", "c", "d", null),
                        ),
                        deletingWordIds = setOf("drop"),
                    ),
                ),
            ),
            HomeIntent.DeleteWordSucceeded("drop"),
        )
        val ready = next.status as HomeStatus.Ready
        assertEquals(1, ready.content.recentWords.size)
        assertEquals("keep", ready.content.recentWords.single().id)
        assertTrue(ready.content.deletingWordIds.isEmpty())
    }

    @Test
    fun wordCardClicked_opensSetCategorySheet() {
        val (next, _) = reducer.reduce(
            HomeState(
                status = HomeStatus.Ready(
                    previewReady().copy(
                        recentWords = listOf(
                            HomeRecentWord(
                                id = "w1",
                                term = "hello",
                                translation = "merhaba",
                                categoryName = "Time",
                                categoryId = "cat-time",
                                sourcePoolWordId = null,
                            ),
                        ),
                    ),
                ),
            ),
            HomeIntent.WordCardClicked("w1"),
        )
        val ready = next.status as HomeStatus.Ready
        val launch = ready.content.setCategoryLaunch
        assertEquals("w1", launch?.wordId)
        assertEquals("cat-time", launch?.categoryId)
    }

    @Test
    fun deleteWordSucceeded_clearsWotdInMyWords_whenDeletedWordWasTodayWotd() {
        val (next, _) = reducer.reduce(
            HomeState(
                status = HomeStatus.Ready(
                    previewReady().copy(
                        wordOfTheDayPoolWordId = "pool-wotd",
                        wotdInMyWords = true,
                        recentWords = listOf(
                            HomeRecentWord(
                                id = "wotd-copy",
                                term = "hello",
                                translation = "merhaba",
                                categoryName = null,
                                sourcePoolWordId = "pool-wotd",
                            ),
                        ),
                        deletingWordIds = setOf("wotd-copy"),
                    ),
                ),
            ),
            HomeIntent.DeleteWordSucceeded("wotd-copy"),
        )
        val ready = next.status as HomeStatus.Ready
        assertEquals(false, ready.content.wotdInMyWords)
        assertTrue(ready.content.recentWords.isEmpty())
    }

    private fun previewReady() = HomeReadyContent(
        dailyPracticeCount = 0,
        wordOfTheDayPoolWordId = "pool",
        wordOfTheDayTerm = "term",
        wordOfTheDayTranslation = "translation",
        wotdInMyWords = false,
        recentWords = emptyList(),
    )
}