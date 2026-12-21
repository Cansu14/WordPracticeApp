package com.example.wordpracticeapp.presentation.words.viewmodel

import com.example.wordpracticeapp.domain.words.LIBRARY_CATEGORY_FILTER_ALL_ID
import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.LibraryCategoryFilter
import com.example.wordpracticeapp.domain.words.LibraryWord
import com.example.wordpracticeapp.domain.words.WordsLibrary
import com.example.wordpracticeapp.presentation.components.foundation.WordActionError
import kotlin.test.Test
import kotlin.test.assertNotNull
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class WordsReducerTest {
    private val reducer = WordsReducer()

    private val library = WordsLibrary(
        words = listOf(
            LibraryWord("w1", "world", "dünya", "c1", "Time"),
            LibraryWord("w2", "practice", "pratik", "c2", "Work"),
        ),
        categories = listOf(
            LibraryCategory("c1", "Time"),
            LibraryCategory("c2", "Work"),
        ),
    )

    @Test
    fun loadSucceeded_defaultsToAllFilter() {
        val (next, _) = reducer.reduce(WordsState(), WordsIntent.LoadSucceeded(library))
        val ready = next.status as WordsStatus.Ready
        assertTrue(ready.content.categoryFilter is LibraryCategoryFilter.All)
        assertEquals(2, ready.content.visibleWords.size)
        assertEquals(listOf("practice", "world"), ready.content.visibleWords.map { it.term })
    }

    @Test
    fun loadSucceeded_preservesCategoryFilter() {
        val loaded = reducer.reduce(WordsState(), WordsIntent.LoadSucceeded(library)).first
        val filtered = reducer.reduce(loaded, WordsIntent.CategoryChipClicked("c1")).first
        val (next, _) = reducer.reduce(filtered, WordsIntent.LoadSucceeded(library))
        val ready = next.status as WordsStatus.Ready
        assertEquals(LibraryCategoryFilter.Categories(setOf("c1")), ready.content.categoryFilter)
        assertEquals(1, ready.content.visibleWords.size)
        assertEquals("w1", ready.content.visibleWords.single().id)
    }

    @Test
    fun loadSucceeded_usesRetainedFilterWhenNotReady() {
        val state = WordsState(
            status = WordsStatus.Loading,
            retainedCategoryFilter = LibraryCategoryFilter.Categories(setOf("c1")),
            retainedSearchQuery = "wor",
        )
        val (next, _) = reducer.reduce(state, WordsIntent.LoadSucceeded(library))
        val ready = next.status as WordsStatus.Ready
        assertEquals(LibraryCategoryFilter.Categories(setOf("c1")), ready.content.categoryFilter)
        assertEquals("wor", ready.content.searchQuery)
        assertEquals(1, ready.content.visibleWords.size)
        assertEquals("w1", ready.content.visibleWords.single().id)
        assertEquals(LibraryCategoryFilter.Categories(setOf("c1")), next.retainedCategoryFilter)
    }

    @Test
    fun searchQuery_filtersByTermOrTranslation() {
        val loaded = reducer.reduce(WordsState(), WordsIntent.LoadSucceeded(library)).first
        val (next, _) = reducer.reduce(
            loaded,
            WordsIntent.SearchQueryChanged("pratik"),
        )
        val ready = next.status as WordsStatus.Ready
        assertEquals(1, ready.content.visibleWords.size)
        assertEquals("w2", ready.content.visibleWords.single().id)
    }

    @Test
    fun categoryChip_multiSelectWhenAllOff() {
        val loaded = reducer.reduce(WordsState(), WordsIntent.LoadSucceeded(library)).first
        val afterCat = reducer.reduce(loaded, WordsIntent.CategoryChipClicked("c1")).first
        val readyCat = afterCat.status as WordsStatus.Ready
        assertEquals(LibraryCategoryFilter.Categories(setOf("c1")), readyCat.content.categoryFilter)
        assertEquals(1, readyCat.content.visibleWords.size)

        val afterSecond = reducer.reduce(afterCat, WordsIntent.CategoryChipClicked("c2")).first
        val multi = afterSecond.status as WordsStatus.Ready
        assertEquals(LibraryCategoryFilter.Categories(setOf("c1", "c2")), multi.content.categoryFilter)
        assertEquals(2, multi.content.visibleWords.size)
        assertEquals(listOf("practice", "world"), multi.content.visibleWords.map { it.term })
    }

    @Test
    fun wordCardClicked_opensEditWordSheet() {
        val loaded = reducer.reduce(WordsState(), WordsIntent.LoadSucceeded(library)).first
        val (next, _) = reducer.reduce(loaded, WordsIntent.WordCardClicked("w1"))
        val ready = next.status as WordsStatus.Ready
        val launch = ready.content.editWordLaunch
        assertNotNull(launch)
        assertEquals("w1", launch.wordId)
        assertEquals("c1", launch.categoryId)
    }

    @Test
    fun loadSucceeded_clearsDeletingWordIds() {
        val withDeleting = reducer.reduce(
            WordsState(
                status = WordsStatus.Ready(
                    WordsReadyContent(
                        allWords = emptyList(),
                        categories = emptyList(),
                        searchQuery = "",
                        categoryFilter = LibraryCategoryFilter.All,
                        visibleWords = emptyList(),
                        deletingWordIds = setOf("w1"),
                    ),
                ),
            ),
            WordsIntent.LoadSucceeded(library),
        ).first
        val ready = withDeleting.status as WordsStatus.Ready
        assertTrue(ready.content.deletingWordIds.isEmpty())
    }

    @Test
    fun deleteWordFailed_setsActionError() {
        val loaded = reducer.reduce(WordsState(), WordsIntent.LoadSucceeded(library)).first
        val deleting = reducer.reduce(loaded, WordsIntent.DeleteWordClicked("w1")).first
        val (next, _) = reducer.reduce(deleting, WordsIntent.DeleteWordFailed("w1"))
        val ready = next.status as WordsStatus.Ready
        assertTrue(ready.content.deletingWordIds.isEmpty())
        assertEquals(WordActionError.DeleteFailed("w1"), ready.content.actionError)
    }

    @Test
    fun loadSucceeded_preservesActionError() {
        val withError = reducer.reduce(
            WordsState(
                status = WordsStatus.Ready(
                    WordsReadyContent(
                        allWords = emptyList(),
                        categories = emptyList(),
                        searchQuery = "",
                        categoryFilter = LibraryCategoryFilter.All,
                        visibleWords = emptyList(),
                        actionError = WordActionError.DeleteFailed("w1"),
                    ),
                ),
            ),
            WordsIntent.LoadSucceeded(library),
        ).first
        val ready = withError.status as WordsStatus.Ready
        assertEquals(WordActionError.DeleteFailed("w1"), ready.content.actionError)
    }

    @Test
    fun editCategoriesClicked_navigatesToEditCategories() {
        val loaded = reducer.reduce(WordsState(), WordsIntent.LoadSucceeded(library)).first
        val (_, effect) = reducer.reduce(loaded, WordsIntent.EditCategoriesClicked)
        assertEquals(WordsEffect.NavigateToEditCategories, effect)
    }

    @Test
    fun categoryChip_allResetsSelection() {
        val loaded = reducer.reduce(WordsState(), WordsIntent.LoadSucceeded(library)).first
        val filtered = reducer.reduce(loaded, WordsIntent.CategoryChipClicked("c1")).first
        val (next, _) = reducer.reduce(filtered, WordsIntent.CategoryChipClicked(LIBRARY_CATEGORY_FILTER_ALL_ID))
        val ready = next.status as WordsStatus.Ready
        assertTrue(ready.content.categoryFilter is LibraryCategoryFilter.All)
        assertEquals(2, ready.content.visibleWords.size)
    }
}