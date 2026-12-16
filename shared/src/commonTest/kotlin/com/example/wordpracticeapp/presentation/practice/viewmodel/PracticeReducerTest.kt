package com.example.wordpracticeapp.presentation.practice.viewmodel

import com.example.wordpracticeapp.domain.practice.PracticeCardCount
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.domain.practice.PracticeSessionConfig
import com.example.wordpracticeapp.domain.words.LIBRARY_CATEGORY_FILTER_ALL_ID
import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.LibraryCategoryFilter
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull

class PracticeReducerTest {
    private val reducer = PracticeReducer()

    @Test
    fun categoryChipClicked_fromAll_selectsSingleCategory() {
        val loaded = loadReady()
        val (next, effect) = reducer.reduce(
            loaded,
            PracticeIntent.CategoryChipClicked("cat-1"),
        )
        assertNull(effect)
        val ready = next.status as PracticeStatus.Ready
        assertEquals(
            LibraryCategoryFilter.Categories(setOf("cat-1")),
            ready.content.categoryFilter,
        )
    }

    @Test
    fun categoryChipClicked_multiSelect_togglesOffBackToAll() {
        val loaded = loadReady()
        val afterCat = reducer.reduce(loaded, PracticeIntent.CategoryChipClicked("cat-1")).first
        val afterSecond = reducer.reduce(afterCat, PracticeIntent.CategoryChipClicked("cat-2")).first
        val readyMulti = afterSecond.status as PracticeStatus.Ready
        assertEquals(
            LibraryCategoryFilter.Categories(setOf("cat-1", "cat-2")),
            readyMulti.content.categoryFilter,
        )
        val afterDeselect = reducer.reduce(afterSecond, PracticeIntent.CategoryChipClicked("cat-1")).first
        val afterDeselect2 = reducer.reduce(afterDeselect, PracticeIntent.CategoryChipClicked("cat-2")).first
        val backToAll = afterDeselect2.status as PracticeStatus.Ready
        assertEquals(LibraryCategoryFilter.All, backToAll.content.categoryFilter)
    }

    @Test
    fun sessionConfigLoaded_updatesSessionConfig() {
        val loaded = loadReady()
        val config = PracticeSessionConfig(
            languageDirection = PracticeLanguageDirection.TranslationToWord,
            challengeMode = PracticeChallengeMode.Writing,
            cardCount = PracticeCardCount.Fifty,
        )
        val (next, effect) = reducer.reduce(loaded, PracticeIntent.SessionConfigLoaded(config))
        assertNull(effect)
        val ready = next.status as PracticeStatus.Ready
        assertEquals(config, ready.content.sessionConfig)
    }

    @Test
    fun startPracticePersistSucceeded_emitsNavigateWithLaunch() {
        val loaded = loadReady()
        val launch = com.example.wordpracticeapp.domain.practice.PracticeSessionLaunch(
            sessionConfig = PracticeSessionConfig.Default,
            categoryFilter = LibraryCategoryFilter.All,
            categoryCatalog = emptyList(),
        )
        val (next, effect) = reducer.reduce(
            loaded,
            PracticeIntent.StartPracticePersistSucceeded(launch),
        )
        assertIs<PracticeEffect.NavigateToPracticeSession>(effect)
        assertEquals(loaded, next)
        assertEquals(launch, effect.launch)
    }

    @Test
    fun startPracticePersistFailed_setsActionError() {
        val loaded = loadReady()
        val (next, effect) = reducer.reduce(loaded, PracticeIntent.StartPracticePersistFailed)
        assertNull(effect)
        val ready = next.status as PracticeStatus.Ready
        assertEquals(
            com.example.wordpracticeapp.presentation.components.foundation.WordActionError.StartPracticeFailed,
            ready.content.actionError,
        )
    }

    @Test
    fun filterCardsClicked_emitsNavigateToFilterCards() {
        val loaded = loadReady()
        val (next, effect) = reducer.reduce(loaded, PracticeIntent.FilterCardsClicked)
        assertEquals(loaded, next)
        assertEquals(PracticeEffect.NavigateToFilterCards, effect)
    }

    @Test
    fun categoryChipClicked_allChip_resetsSelection() {
        val loaded = loadReady()
        val filtered = reducer.reduce(loaded, PracticeIntent.CategoryChipClicked("cat-1")).first
        val (next, _) = reducer.reduce(filtered, PracticeIntent.CategoryChipClicked(LIBRARY_CATEGORY_FILTER_ALL_ID))
        val ready = next.status as PracticeStatus.Ready
        assertEquals(LibraryCategoryFilter.All, ready.content.categoryFilter)
    }

    private fun loadReady(): PracticeState {
        val categories = listOf(
            LibraryCategory(id = "cat-1", name = "Time"),
            LibraryCategory(id = "cat-2", name = "Travel"),
        )
        val (state, _) = reducer.reduce(PracticeState(), PracticeIntent.LoadSucceeded(categories))
        assertIs<PracticeStatus.Ready>(state.status)
        return state
    }
}