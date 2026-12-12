package com.example.wordpracticeapp.presentation.editcategories.viewmodel

import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError
import com.example.wordpracticeapp.presentation.addcategory.AddCategorySheetState
import com.example.wordpracticeapp.domain.editcategories.UserCategoryWithWordCount
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordActionError
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull

class EditCategoriesReducerTest {
    private val reducer = EditCategoriesReducer()

    @Test
    fun opened_setsLoading() {
        val (state, effect) = reducer.reduce(EditCategoriesState(), EditCategoriesIntent.Opened)
        assertIs<EditCategoriesStatus.Loading>(state.status)
        assertNull(effect)
    }

    @Test
    fun loadSucceeded_mapsRows() {
        val (state, _) = reducer.reduce(
            EditCategoriesState(),
            EditCategoriesIntent.LoadSucceeded(
                listOf(UserCategoryWithWordCount("c1", "Time", 1)),
            ),
        )
        val ready = assertIs<EditCategoriesStatus.Ready>(state.status)
        assertEquals(1, ready.content.categories.size)
        assertEquals("Time", ready.content.categories.first().name)
        assertEquals(1, ready.content.categories.first().wordCount)
    }

    @Test
    fun deleteClicked_addsDeletingId() {
        val readyState = EditCategoriesState(
            status = EditCategoriesStatus.Ready(
                EditCategoriesReadyContent(
                    categories = listOf(EditCategoryRow("c1", "Time", 1)),
                ),
            ),
        )
        val (state, _) = reducer.reduce(readyState, EditCategoriesIntent.DeleteCategoryClicked("c1"))
        val ready = assertIs<EditCategoriesStatus.Ready>(state.status)
        assertEquals(setOf("c1"), ready.content.deletingCategoryIds)
    }

    @Test
    fun backClicked_emitsNavigateBack() {
        val (_, effect) = reducer.reduce(EditCategoriesState(), EditCategoriesIntent.BackClicked)
        assertEquals(EditCategoriesEffect.NavigateBack, effect)
    }

    @Test
    fun addCategoryClicked_opensSheet() {
        val readyState = EditCategoriesState(
            status = EditCategoriesStatus.Ready(
                EditCategoriesReadyContent(
                    categories = listOf(EditCategoryRow("c1", "Time", 1)),
                ),
            ),
        )
        val (state, _) = reducer.reduce(readyState, EditCategoriesIntent.AddCategoryClicked)
        val ready = assertIs<EditCategoriesStatus.Ready>(state.status)
        val sheet = assertIs<AddCategorySheetState.Visible>(ready.content.addCategorySheet)
        assertEquals("", sheet.nameInput)
    }

    @Test
    fun addCategorySaveFailed_showsError() {
        val readyState = EditCategoriesState(
            status = EditCategoriesStatus.Ready(
                EditCategoriesReadyContent(
                    categories = emptyList(),
                    addCategorySheet = AddCategorySheetState.Visible(nameInput = "Travel", saving = true),
                ),
            ),
        )
        val (state, _) = reducer.reduce(
            readyState,
            EditCategoriesIntent.AddCategorySaveFailed(CreateCategoryError.DuplicateName),
        )
        val ready = assertIs<EditCategoriesStatus.Ready>(state.status)
        val sheet = assertIs<AddCategorySheetState.Visible>(ready.content.addCategorySheet)
        assertEquals(CreateCategoryError.DuplicateName, sheet.saveError)
        assertEquals(false, sheet.saving)
    }

    @Test
    fun loadFailed_setsError() {
        val (state, _) = reducer.reduce(
            EditCategoriesState(),
            EditCategoriesIntent.LoadFailed(WordsLoadError.Network),
        )
        assertIs<EditCategoriesStatus.Error>(state.status)
    }

    @Test
    fun addCategorySheetDismissed_closesSheet() {
        val readyState = readyWithSheet(AddCategorySheetState.Visible(nameInput = "Travel"))
        val (state, _) = reducer.reduce(readyState, EditCategoriesIntent.AddCategorySheetDismissed)
        val ready = assertIs<EditCategoriesStatus.Ready>(state.status)
        assertEquals(AddCategorySheetState.Hidden, ready.content.addCategorySheet)
    }

    @Test
    fun addCategorySheetDismissed_ignoredWhileSaving() {
        val readyState = readyWithSheet(
            AddCategorySheetState.Visible(nameInput = "Travel", saving = true),
        )
        val (state, _) = reducer.reduce(readyState, EditCategoriesIntent.AddCategorySheetDismissed)
        val ready = assertIs<EditCategoriesStatus.Ready>(state.status)
        assertIs<AddCategorySheetState.Visible>(ready.content.addCategorySheet)
    }

    @Test
    fun addCategoryNameChanged_updatesInputAndClearsError() {
        val readyState = readyWithSheet(
            AddCategorySheetState.Visible(
                nameInput = "",
                saveError = CreateCategoryError.EmptyName,
            ),
        )
        val (state, _) = reducer.reduce(
            readyState,
            EditCategoriesIntent.AddCategoryNameChanged("Nature"),
        )
        val ready = assertIs<EditCategoriesStatus.Ready>(state.status)
        val sheet = assertIs<AddCategorySheetState.Visible>(ready.content.addCategorySheet)
        assertEquals("Nature", sheet.nameInput)
        assertNull(sheet.saveError)
    }

    @Test
    fun addCategorySaveClicked_setsSavingAndClearsError() {
        val readyState = readyWithSheet(
            AddCategorySheetState.Visible(
                nameInput = "Travel",
                saveError = CreateCategoryError.DuplicateName,
            ),
        )
        val (state, _) = reducer.reduce(readyState, EditCategoriesIntent.AddCategorySaveClicked)
        val ready = assertIs<EditCategoriesStatus.Ready>(state.status)
        val sheet = assertIs<AddCategorySheetState.Visible>(ready.content.addCategorySheet)
        assertEquals(true, sheet.saving)
        assertNull(sheet.saveError)
    }

    @Test
    fun loadSucceeded_closesAddCategorySheet() {
        val readyState = EditCategoriesState(
            status = EditCategoriesStatus.Ready(
                EditCategoriesReadyContent(
                    categories = listOf(EditCategoryRow("c1", "Time", 1)),
                    addCategorySheet = AddCategorySheetState.Visible(nameInput = "Travel", saving = true),
                ),
            ),
        )
        val (state, _) = reducer.reduce(
            readyState,
            EditCategoriesIntent.LoadSucceeded(
                listOf(
                    UserCategoryWithWordCount("c1", "Time", 1),
                    UserCategoryWithWordCount("c2", "Travel", 0),
                ),
            ),
        )
        val ready = assertIs<EditCategoriesStatus.Ready>(state.status)
        assertEquals(AddCategorySheetState.Hidden, ready.content.addCategorySheet)
        assertEquals(2, ready.content.categories.size)
    }

    @Test
    fun loadSucceeded_preservesDeletingIdsForStillPresentCategories() {
        val readyState = EditCategoriesState(
            status = EditCategoriesStatus.Ready(
                EditCategoriesReadyContent(
                    categories = listOf(EditCategoryRow("c1", "Time", 1)),
                    deletingCategoryIds = setOf("c1", "gone"),
                ),
            ),
        )
        val (state, _) = reducer.reduce(
            readyState,
            EditCategoriesIntent.LoadSucceeded(listOf(UserCategoryWithWordCount("c1", "Time", 1))),
        )
        val ready = assertIs<EditCategoriesStatus.Ready>(state.status)
        assertEquals(setOf("c1"), ready.content.deletingCategoryIds)
    }

    @Test
    fun deleteCategoryFailed_removesDeletingIdAndSetsActionError() {
        val readyState = EditCategoriesState(
            status = EditCategoriesStatus.Ready(
                EditCategoriesReadyContent(
                    categories = listOf(EditCategoryRow("c1", "Time", 1)),
                    deletingCategoryIds = setOf("c1"),
                ),
            ),
        )
        val (state, _) = reducer.reduce(readyState, EditCategoriesIntent.DeleteCategoryFailed("c1"))
        val ready = assertIs<EditCategoriesStatus.Ready>(state.status)
        assertEquals(emptySet(), ready.content.deletingCategoryIds)
        assertEquals(WordActionError.DeleteCategoryFailed("c1"), ready.content.actionError)
    }

    @Test
    fun actionErrorDismissed_clearsBanner() {
        val readyState = EditCategoriesState(
            status = EditCategoriesStatus.Ready(
                EditCategoriesReadyContent(
                    categories = listOf(EditCategoryRow("c1", "Time", 1)),
                    actionError = WordActionError.DeleteCategoryFailed("c1"),
                ),
            ),
        )
        val (state, _) = reducer.reduce(readyState, EditCategoriesIntent.ActionErrorDismissed)
        val ready = assertIs<EditCategoriesStatus.Ready>(state.status)
        assertNull(ready.content.actionError)
    }

    @Test
    fun addCategoryClicked_ignoredWhenNotReady() {
        val loading = EditCategoriesState(status = EditCategoriesStatus.Loading)
        val (state, _) = reducer.reduce(loading, EditCategoriesIntent.AddCategoryClicked)
        assertIs<EditCategoriesStatus.Loading>(state.status)
    }

    private fun readyWithSheet(sheet: AddCategorySheetState.Visible): EditCategoriesState =
        EditCategoriesState(
            status = EditCategoriesStatus.Ready(
                EditCategoriesReadyContent(
                    categories = listOf(EditCategoryRow("c1", "Time", 1)),
                    addCategorySheet = sheet,
                ),
            ),
        )
}