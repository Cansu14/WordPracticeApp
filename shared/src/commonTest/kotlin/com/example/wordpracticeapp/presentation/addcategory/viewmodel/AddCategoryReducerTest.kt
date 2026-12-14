package com.example.wordpracticeapp.presentation.addcategory.viewmodel

import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError
import com.example.wordpracticeapp.domain.editcategories.UserCategoryWithWordCount
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull

class AddCategoryReducerTest {
    private val reducer = AddCategoryReducer()

    @Test
    fun opened_setsLoading() {
        val (state, effect) = reducer.reduce(
            AddCategoryState(
                status = AddCategoryStatus.Form(
                    nameInput = "Old",
                    saving = true,
                    saveError = CreateCategoryError.Network,
                ),
            ),
            AddCategoryIntent.Opened,
        )
        assertEquals(AddCategoryStatus.Loading, state.status)
        assertNull(effect)
    }

    @Test
    fun ready_showsEmptyForm() {
        val (state, effect) = reducer.reduce(
            AddCategoryState(status = AddCategoryStatus.Loading),
            AddCategoryIntent.Ready,
        )
        val form = assertIs<AddCategoryStatus.Form>(state.status)
        assertEquals("", form.nameInput)
        assertEquals(false, form.saving)
        assertNull(form.saveError)
        assertNull(effect)
    }

    @Test
    fun saveClicked_emptyName_setsEmptyError() {
        val (state, _) = reducer.reduce(
            AddCategoryState(
                status = AddCategoryStatus.Form(nameInput = "", saving = false, saveError = null),
            ),
            AddCategoryIntent.SaveClicked,
        )
        val form = assertIs<AddCategoryStatus.Form>(state.status)
        assertEquals(CreateCategoryError.EmptyName, form.saveError)
        assertEquals(false, form.saving)
    }

    @Test
    fun saveClicked_validName_setsSaving() {
        val (state, _) = reducer.reduce(
            AddCategoryState(
                status = AddCategoryStatus.Form(nameInput = "Travel", saving = false, saveError = null),
            ),
            AddCategoryIntent.SaveClicked,
        )
        val form = assertIs<AddCategoryStatus.Form>(state.status)
        assertEquals(true, form.saving)
        assertNull(form.saveError)
    }

    @Test
    fun saveSucceeded_emitsCreatedEffect() {
        val category = UserCategoryWithWordCount(id = "1", name = "Travel", wordCount = 0)
        val (state, effect) = reducer.reduce(
            AddCategoryState(
                status = AddCategoryStatus.Form(nameInput = "Travel", saving = true, saveError = null),
            ),
            AddCategoryIntent.SaveSucceeded(category),
        )
        assertIs<AddCategoryEffect.Created>(effect)
        assertEquals(false, (state.status as AddCategoryStatus.Form).saving)
    }

    @Test
    fun cancelClicked_whileSaving_ignored() {
        val (state, effect) = reducer.reduce(
            AddCategoryState(
                status = AddCategoryStatus.Form(nameInput = "Travel", saving = true, saveError = null),
            ),
            AddCategoryIntent.CancelClicked,
        )
        assertEquals(true, (state.status as AddCategoryStatus.Form).saving)
        assertNull(effect)
    }

    @Test
    fun cancelClicked_emitsDismiss() {
        val (state, effect) = reducer.reduce(
            AddCategoryState(status = AddCategoryStatus.Loading),
            AddCategoryIntent.CancelClicked,
        )
        assertEquals(AddCategoryEffect.Dismiss, effect)
    }

    @Test
    fun cancelClicked_fromForm_emitsDismiss() {
        val (state, effect) = reducer.reduce(
            AddCategoryState(),
            AddCategoryIntent.Ready,
        )
        val (_, dismissEffect) = reducer.reduce(state, AddCategoryIntent.CancelClicked)
        assertEquals(AddCategoryEffect.Dismiss, dismissEffect)
    }
}