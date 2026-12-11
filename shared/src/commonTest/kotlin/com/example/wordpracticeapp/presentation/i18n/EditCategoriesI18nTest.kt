package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.domain.words.WordsLoadError
import kotlin.test.Test
import kotlin.test.assertEquals

class EditCategoriesI18nTest {
    @Test
    fun english_newCategorySaveErrors() {
        val strings = uiStrings(UiLanguage.English)
        assertEquals(
            strings.newCategorySaveErrorEmpty,
            strings.newCategorySaveErrorMessage(CreateCategoryError.EmptyName),
        )
        assertEquals(
            strings.newCategorySaveErrorDuplicate,
            strings.newCategorySaveErrorMessage(CreateCategoryError.DuplicateName),
        )
        assertEquals(
            strings.newCategorySaveErrorNetwork,
            strings.newCategorySaveErrorMessage(CreateCategoryError.Network),
        )
        assertEquals(
            strings.newCategorySaveErrorUnknown,
            strings.newCategorySaveErrorMessage(CreateCategoryError.Unknown()),
        )
    }

    @Test
    fun turkish_wordCountLabel_usesSingularAndPlural() {
        val strings = uiStrings(UiLanguage.Turkish)
        assertEquals("1 kelime", strings.editCategoriesWordCountLabel(1))
        assertEquals("3 kelime", strings.editCategoriesWordCountLabel(3))
    }

    @Test
    fun english_editCategoriesLoadErrors() {
        val strings = uiStrings(UiLanguage.English)
        assertEquals(
            strings.editCategoriesLoadErrorNetwork,
            strings.editCategoriesLoadErrorMessage(WordsLoadError.Network),
        )
        assertEquals(
            strings.editCategoriesLoadErrorUnknown,
            strings.editCategoriesLoadErrorMessage(WordsLoadError.Unknown()),
        )
    }
}