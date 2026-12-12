package com.example.wordpracticeapp.presentation.addword.viewmodel

import com.example.wordpracticeapp.domain.addword.CreateWordError
import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError
import com.example.wordpracticeapp.domain.setcategory.UserCategory
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.addcategory.AddCategorySheetState
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull

class AddWordReducerTest {
    private val reducer = AddWordReducer()

    private val categories = listOf(
        UserCategory(id = "c1", name = "Time"),
        UserCategory(id = "c2", name = "Nature"),
    )

    private fun readyState(
        term: String = "",
        selectedCategoryId: String? = null,
        saving: Boolean = false,
        saveError: CreateWordError? = null,
        sheet: AddCategorySheetState = AddCategorySheetState.Hidden,
        prompt: MissingTranslationPromptState = MissingTranslationPromptState.Hidden,
        preview: TranslationPreviewState = TranslationPreviewState.Idle,
    ) = AddWordState(
        status = AddWordStatus.Ready(
            AddWordReadyContent(
                term = term,
                categories = categories.map { AddWordCategoryOption(it.id, it.name) },
                selectedCategoryId = selectedCategoryId,
                translationPreview = preview,
                saving = saving,
                saveError = saveError,
                addCategorySheet = sheet,
                missingTranslationPrompt = prompt,
            ),
        ),
    )

    @Test
    fun termChanged_nonEmpty_setsPreviewLoading() {
        val (next, _) = reducer.reduce(readyState(), AddWordIntent.TermChanged("hello"))
        val ready = assertIs<AddWordStatus.Ready>(next.status)
        assertEquals("hello", ready.content.term)
        assertEquals(TranslationPreviewState.Loading, ready.content.translationPreview)
    }

    @Test
    fun translationPreviewResolved_updatesField() {
        val state = readyState(term = "hello", preview = TranslationPreviewState.Loading)
        val (next, _) = reducer.reduce(
            state,
            AddWordIntent.TranslationPreviewResolved("hello", "merhaba", "pool-1"),
        )
        val ready = assertIs<AddWordStatus.Ready>(next.status)
        val resolved = assertIs<TranslationPreviewState.Resolved>(ready.content.translationPreview)
        assertEquals("merhaba", resolved.translation)
        assertEquals("pool-1", resolved.poolWordId)
    }

    @Test
    fun saveClicked_withResolvedPreview_setsPendingSave() {
        val state = readyState(
            term = "hello",
            preview = TranslationPreviewState.Resolved(
                forTerm = "hello",
                translation = "merhaba",
                poolWordId = "pool-1",
            ),
        )
        val (next, _) = reducer.reduce(state, AddWordIntent.SaveClicked)
        val ready = assertIs<AddWordStatus.Ready>(next.status)
        assertEquals(true, ready.content.saving)
        val pending = assertIs<PendingSave.WithTranslation>(ready.content.pendingSave)
        assertEquals("pool-1", pending.poolWordId)
    }

    @Test
    fun saveClicked_emptyTerm_setsSaveError() {
        val (next, _) = reducer.reduce(readyState(), AddWordIntent.SaveClicked)
        val ready = assertIs<AddWordStatus.Ready>(next.status)
        assertEquals(CreateWordError.EmptyTerm, ready.content.saveError)
        assertEquals(false, ready.content.saving)
    }

    @Test
    fun saveClicked_missingPreview_showsPrompt() {
        val state = readyState(
            term = "xyz",
            preview = TranslationPreviewState.Missing(forTerm = "xyz"),
        )
        val (next, _) = reducer.reduce(state, AddWordIntent.SaveClicked)
        val ready = assertIs<AddWordStatus.Ready>(next.status)
        assertEquals(MissingTranslationPromptState.Visible, ready.content.missingTranslationPrompt)
        assertEquals(false, ready.content.saving)
    }

    @Test
    fun saveResolveMissing_showsPrompt() {
        val state = readyState(term = "Apple", saving = true)
        val (next, _) = reducer.reduce(state, AddWordIntent.SaveResolveMissing)
        val ready = assertIs<AddWordStatus.Ready>(next.status)
        assertEquals(MissingTranslationPromptState.Visible, ready.content.missingTranslationPrompt)
        assertNull(ready.content.pendingSave)
    }

    @Test
    fun saveSucceeded_navigatesBack() {
        val (_, effect) = reducer.reduce(readyState(), AddWordIntent.SaveSucceeded)
        assertEquals(AddWordEffect.NavigateBack, effect)
    }

    @Test
    fun saveFailed_setsAlreadyInLibraryError() {
        val state = readyState(term = "hello", saving = true)
        val (next, _) = reducer.reduce(state, AddWordIntent.SaveFailed(CreateWordError.AlreadyInLibrary))
        val ready = assertIs<AddWordStatus.Ready>(next.status)
        assertEquals(CreateWordError.AlreadyInLibrary, ready.content.saveError)
        assertEquals(false, ready.content.saving)
    }

    @Test
    fun categoriesLoadFailed_setsError() {
        val error = WordsLoadError.Network
        val (next, _) = reducer.reduce(AddWordState(), AddWordIntent.CategoriesLoadFailed(error))
        assertEquals(error, (next.status as AddWordStatus.Error).error)
    }

    @Test
    fun addCategorySaveFailed_showsSheetError() {
        val state = readyState(
            sheet = AddCategorySheetState.Visible(nameInput = "", saving = true),
        )
        val err = CreateCategoryError.EmptyName
        val (next, _) = reducer.reduce(state, AddWordIntent.AddCategorySaveFailed(err))
        val ready = assertIs<AddWordStatus.Ready>(next.status)
        val sheet = assertIs<AddCategorySheetState.Visible>(ready.content.addCategorySheet)
        assertEquals(err, sheet.saveError)
    }
}