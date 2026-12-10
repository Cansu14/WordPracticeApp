package com.example.wordpracticeapp.presentation.setcategory.viewmodel

import com.example.wordpracticeapp.domain.setcategory.SetCategoryLoadError
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SetCategoryReducerTest {
    private val reducer = SetCategoryReducer()
    private val chips = listOf(
        SetCategoryChipModel("cat-1", "Time"),
        SetCategoryChipModel("cat-2", "Travel"),
    )

    private fun readyState() = SetCategoryState(
        wordId = "w1",
        term = "hello",
        translation = "merhaba",
        status = SetCategoryStatus(
            selectedCategoryId = "cat-1",
            saving = false,
            categoriesState = SetCategoryCategoriesState.Ready(chips),
        ),
    )

    @Test
    fun saveClicked_clearsSaveError_andSetsSaving() {
        val state = readyState().copy(
            status = readyState().status.copy(
                saveError = SetCategoryLoadError.Network,
            ),
        )
        val (next, effect) = reducer.reduce(state, SetCategoryIntent.SaveClicked)
        assertNull(effect)
        assertEquals(true, next.status.saving)
        assertNull(next.status.saveError)
    }

    @Test
    fun saveFailed_restoresSaveButton_andSetsError() {
        val state = readyState().copy(
            status = readyState().status.copy(saving = true),
        )
        val error = SetCategoryLoadError.Unknown()
        val (next, effect) = reducer.reduce(state, SetCategoryIntent.SaveFailed(error))
        assertNull(effect)
        assertEquals(false, next.status.saving)
        assertEquals(error, next.status.saveError)
    }

    @Test
    fun opened_clearsSaveError_andShowsLoading() {
        val state = readyState().copy(
            status = readyState().status.copy(
                saveError = SetCategoryLoadError.Network,
            ),
        )
        val (next, _) = reducer.reduce(
            state,
            SetCategoryIntent.Opened(categoryId = "cat-1", categoryName = "Time"),
        )
        assertEquals(SetCategoryCategoriesState.Loading, next.status.categoriesState)
        assertNull(next.status.saveError)
        assertEquals("cat-1", next.status.selectedCategoryId)
    }
}