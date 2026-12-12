package com.example.wordpracticeapp.presentation.addword.viewmodel

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AddWordTranslationPresentationTest {
    @Test
    fun translationField_emptyTerm_defaultPlaceholder() {
        val field = translationFieldFor("", TranslationPreviewState.Idle)
        assertEquals("", field.value)
        assertEquals(TranslationFieldPlaceholder.Default, field.placeholder)
    }

    @Test
    fun translationField_resolvedMatchingTerm_showsTranslation() {
        val field = translationFieldFor(
            term = "Apple",
            preview = TranslationPreviewState.Resolved(
                forTerm = "Apple",
                translation = "Elma",
                poolWordId = "p1",
            ),
        )
        assertEquals("Elma", field.value)
        assertEquals(TranslationFieldPlaceholder.Default, field.placeholder)
    }

    @Test
    fun translationField_staleResolved_showsLoading() {
        val field = translationFieldFor(
            term = "Apples",
            preview = TranslationPreviewState.Resolved(
                forTerm = "Apple",
                translation = "Elma",
                poolWordId = "p1",
            ),
        )
        assertEquals("", field.value)
        assertEquals(TranslationFieldPlaceholder.Loading, field.placeholder)
    }

    @Test
    fun translationField_missingForTerm_notFoundPlaceholder() {
        val field = translationFieldFor(
            term = "xyz",
            preview = TranslationPreviewState.Missing(forTerm = "xyz"),
        )
        assertEquals("", field.value)
        assertEquals(TranslationFieldPlaceholder.NotFound, field.placeholder)
    }

    @Test
    fun saveEnabled_requiresTermAndNotLoading() {
        assertFalse(
            saveEnabledFor(
                term = "",
                saving = false,
                preview = TranslationPreviewState.Idle,
            ),
        )
        assertFalse(
            saveEnabledFor(
                term = "a",
                saving = false,
                preview = TranslationPreviewState.Loading,
            ),
        )
        assertFalse(
            saveEnabledFor(
                term = "a",
                saving = true,
                preview = TranslationPreviewState.Idle,
            ),
        )
        assertTrue(
            saveEnabledFor(
                term = "a",
                saving = false,
                preview = TranslationPreviewState.Missing(forTerm = "a"),
            ),
        )
    }
}