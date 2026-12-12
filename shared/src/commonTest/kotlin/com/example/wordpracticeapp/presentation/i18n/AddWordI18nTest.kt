package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.addword.CreateWordError
import com.example.wordpracticeapp.domain.language.UiLanguage
import kotlin.test.Test
import kotlin.test.assertEquals

class AddWordI18nTest {
    private val en = uiStrings(UiLanguage.English)
    private val tr = uiStrings(UiLanguage.Turkish)

    @Test
    fun addWordSaveErrorMessages_en() {
        assertEquals(en.addWordSaveErrorEmptyTerm, en.addWordSaveErrorMessage(CreateWordError.EmptyTerm))
        assertEquals(en.addWordSaveErrorResolveFailed, en.addWordSaveErrorMessage(CreateWordError.ResolveFailed))
        assertEquals(en.addWordSaveErrorAlreadyInLibrary, en.addWordSaveErrorMessage(CreateWordError.AlreadyInLibrary))
    }

    @Test
    fun wordTranslationDisplay_emptyUsesPending() {
        assertEquals(en.wordsTranslationPending, en.wordTranslationDisplay(""))
        assertEquals(tr.wordsTranslationPending, tr.wordTranslationDisplay("  "))
        assertEquals("merhaba", en.wordTranslationDisplay("merhaba"))
    }
}