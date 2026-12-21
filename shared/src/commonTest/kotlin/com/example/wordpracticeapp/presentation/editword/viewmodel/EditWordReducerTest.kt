package com.example.wordpracticeapp.presentation.editword.viewmodel

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class EditWordReducerTest {
    private val reducer = EditWordReducer()

    @Test
    fun saveSucceeded_emitsCategoryAndNote() {
        val state = initialState().copy(
            status = EditWordStatus(
                selectedCategoryId = "c1",
                noteInput = "  remember  ",
                saving = true,
                categoriesState = EditWordCategoriesState.Ready(
                    listOf(EditWordCategoryChip("c1", "Time")),
                ),
            ),
        )
        val (_, effect) = reducer.reduce(state, EditWordIntent.SaveSucceeded)
        val saved = assertIs<EditWordEffect.Saved>(effect)
        assertEquals("c1", saved.categoryId)
        assertEquals("Time", saved.categoryName)
        assertEquals("remember", saved.note)
    }

    private fun initialState() = EditWordState(
        wordId = "w1",
        term = "apple",
        translation = "elma",
        status = EditWordStatus(
            selectedCategoryId = null,
            noteInput = "",
        ),
    )
}
