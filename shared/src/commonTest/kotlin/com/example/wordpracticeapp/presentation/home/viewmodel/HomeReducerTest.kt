package com.example.wordpracticeapp.presentation.home.viewmodel

import com.example.wordpracticeapp.domain.home.HomeLoadError
import com.example.wordpracticeapp.domain.home.HomeSummary
import com.example.wordpracticeapp.domain.home.UserWordCard
import com.example.wordpracticeapp.domain.home.WordOfTheDay
import com.example.wordpracticeapp.presentation.components.foundation.WordActionError
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

class HomeReducerTest {
    private val reducer = HomeReducer()

    @Test
    fun opened_setsLoadingWhenNotReady() {
        val (next, effect) = reducer.reduce(HomeState(), HomeIntent.Opened)
        assertEquals(HomeStatus.Loading, next.status)
        assertEquals(null, effect)
    }

    @Test
    fun opened_preservesReady() {
        val ready = HomeState(status = HomeStatus.Ready(previewReady()))
        val (next, effect) = reducer.reduce(ready, HomeIntent.Opened)
        assertEquals(ready, next)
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
    fun loadSucceeded_clearsDeletingWordIds() {
        val summary = HomeSummary(
            practiceDate = "2026-03-20",
            dailyPracticeCount = 0,
            wordOfTheDay = WordOfTheDay("pool", "hello", "merhaba"),
            wotdInMyWords = false,
            recentlyAddedWords = emptyList(),
        )
        val (next, _) = reducer.reduce(
            HomeState(
                status = HomeStatus.Ready(
                    previewReady().copy(deletingWordIds = setOf("drop")),
                ),
            ),
            HomeIntent.LoadSucceeded(summary),
        )
        val ready = next.status as HomeStatus.Ready
        assertTrue(ready.content.deletingWordIds.isEmpty())
    }

    @Test
    fun deleteWordFailed_setsActionError() {
        val (next, _) = reducer.reduce(
            HomeState(
                status = HomeStatus.Ready(
                    previewReady().copy(deletingWordIds = setOf("w1")),
                ),
            ),
            HomeIntent.DeleteWordFailed("w1"),
        )
        val ready = next.status as HomeStatus.Ready
        assertTrue(ready.content.deletingWordIds.isEmpty())
        assertEquals(WordActionError.DeleteFailed("w1"), ready.content.actionError)
    }

    @Test
    fun wotdActionFailed_setsAddError() {
        val (next, _) = reducer.reduce(
            HomeState(status = HomeStatus.Ready(previewReady())),
            HomeIntent.WotdActionFailed(wasAdding = true),
        )
        val ready = next.status as HomeStatus.Ready
        assertEquals(WordActionError.AddFailed, ready.content.actionError)
    }

    @Test
    fun actionErrorDismissed_clearsBanner() {
        val (next, _) = reducer.reduce(
            HomeState(
                status = HomeStatus.Ready(
                    previewReady().copy(actionError = WordActionError.AddFailed),
                ),
            ),
            HomeIntent.ActionErrorDismissed,
        )
        val ready = next.status as HomeStatus.Ready
        assertEquals(null, ready.content.actionError)
    }

    @Test
    fun loadSucceeded_preservesActionError() {
        val summary = HomeSummary(
            practiceDate = "2026-03-20",
            dailyPracticeCount = 0,
            wordOfTheDay = WordOfTheDay("pool", "hello", "merhaba"),
            wotdInMyWords = false,
            recentlyAddedWords = emptyList(),
        )
        val (next, _) = reducer.reduce(
            HomeState(
                status = HomeStatus.Ready(
                    previewReady().copy(actionError = WordActionError.RemoveFailed),
                ),
            ),
            HomeIntent.LoadSucceeded(summary),
        )
        val ready = next.status as HomeStatus.Ready
        assertEquals(WordActionError.RemoveFailed, ready.content.actionError)
    }

    @Test
    fun wordCardClicked_opensEditWordSheet() {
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
                                note = "say often",
                                sourcePoolWordId = null,
                            ),
                        ),
                    ),
                ),
            ),
            HomeIntent.WordCardClicked("w1"),
        )
        val ready = next.status as HomeStatus.Ready
        val launch = ready.content.editWordLaunch
        assertEquals("w1", launch?.wordId)
        assertEquals("cat-time", launch?.categoryId)
        assertEquals("say often", launch?.note)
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