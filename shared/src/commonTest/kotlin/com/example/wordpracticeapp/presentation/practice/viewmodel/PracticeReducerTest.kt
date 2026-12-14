package com.example.wordpracticeapp.presentation.practice.viewmodel

import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.WordsLibrary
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
            PracticeCategoryFilter.Categories(setOf("cat-1")),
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
            PracticeCategoryFilter.Categories(setOf("cat-1", "cat-2")),
            readyMulti.content.categoryFilter,
        )
        val afterDeselect = reducer.reduce(afterSecond, PracticeIntent.CategoryChipClicked("cat-1")).first
        val afterDeselect2 = reducer.reduce(afterDeselect, PracticeIntent.CategoryChipClicked("cat-2")).first
        val backToAll = afterDeselect2.status as PracticeStatus.Ready
        assertEquals(PracticeCategoryFilter.All, backToAll.content.categoryFilter)
    }

    @Test
    fun categoryChipClicked_allChip_resetsSelection() {
        val loaded = loadReady()
        val filtered = reducer.reduce(loaded, PracticeIntent.CategoryChipClicked("cat-1")).first
        val (next, _) = reducer.reduce(filtered, PracticeIntent.CategoryChipClicked(PRACTICE_FILTER_ALL_ID))
        val ready = next.status as PracticeStatus.Ready
        assertEquals(PracticeCategoryFilter.All, ready.content.categoryFilter)
    }

    private fun loadReady(): PracticeState {
        val library = WordsLibrary(
            words = emptyList(),
            categories = listOf(
                LibraryCategory(id = "cat-1", name = "Time"),
                LibraryCategory(id = "cat-2", name = "Travel"),
            ),
        )
        val (state, _) = reducer.reduce(PracticeState(), PracticeIntent.LoadSucceeded(library))
        assertIs<PracticeStatus.Ready>(state.status)
        return state
    }
}