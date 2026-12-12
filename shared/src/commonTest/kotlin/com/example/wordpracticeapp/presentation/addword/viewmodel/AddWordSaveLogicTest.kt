package com.example.wordpracticeapp.presentation.addword.viewmodel

import com.example.wordpracticeapp.domain.addword.CreateWordError
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

class AddWordSaveLogicTest {
    private fun ready(
        term: String = "",
        preview: TranslationPreviewState = TranslationPreviewState.Idle,
        saving: Boolean = false,
        categoryId: String? = null,
    ) = AddWordReadyContent(
        term = term,
        selectedCategoryId = categoryId,
        translationPreview = preview,
        saving = saving,
    )

    @Test
    fun saveClicked_emptyTerm_validationError() {
        val outcome = outcomeForSaveClicked(ready())
        assertEquals(SaveClickOutcome.ValidationError(CreateWordError.EmptyTerm), outcome)
    }

    @Test
    fun saveClicked_resolvedPreview_startsWithTranslation() {
        val outcome = outcomeForSaveClicked(
            ready(
                term = "Apple",
                preview = TranslationPreviewState.Resolved(
                    forTerm = "Apple",
                    translation = "Elma",
                    poolWordId = "p1",
                ),
            ),
        )
        val start = assertIs<SaveClickOutcome.StartSave>(outcome)
        val pending = assertIs<PendingSave.WithTranslation>(start.pending)
        assertEquals("Apple", pending.term)
        assertEquals("Elma", pending.translation)
        assertEquals("p1", pending.poolWordId)
    }

    @Test
    fun saveClicked_missingPreview_showsDialog() {
        val outcome = outcomeForSaveClicked(
            ready(
                term = "xyz",
                preview = TranslationPreviewState.Missing(forTerm = "xyz"),
            ),
        )
        assertEquals(SaveClickOutcome.ShowMissingTranslationPrompt, outcome)
    }

    @Test
    fun saveClicked_idle_startsResolveFirst() {
        val outcome = outcomeForSaveClicked(ready(term = "wander"))
        val start = assertIs<SaveClickOutcome.StartSave>(outcome)
        assertIs<PendingSave.ResolveFirst>(start.pending)
    }

    @Test
    fun saveClicked_whileLoading_noOp() {
        val outcome = outcomeForSaveClicked(
            ready(term = "a", preview = TranslationPreviewState.Loading, saving = false),
        )
        assertEquals(SaveClickOutcome.NoOp, outcome)
    }

    @Test
    fun saveWithoutTranslation_startsPending() {
        val outcome = outcomeForSaveWithoutTranslation(ready(term = "abc"))
        val start = assertIs<SaveClickOutcome.StartSave>(outcome)
        assertTrue(start.pending is PendingSave.WithoutTranslation)
    }
}