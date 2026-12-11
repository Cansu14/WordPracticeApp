package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError
import com.example.wordpracticeapp.domain.words.WordsLoadError

fun UiStrings.editCategoriesWordCountLabel(count: Int): String {
    val pattern = if (count == 1) wordsSingleWordLabel else wordsMultipleWordsLabel
    return pattern.replace("%d", count.toString())
}

fun UiStrings.editCategoriesLoadErrorMessage(error: WordsLoadError): String = when (error) {
    WordsLoadError.Network -> editCategoriesLoadErrorNetwork
    is WordsLoadError.Unknown -> editCategoriesLoadErrorUnknown
}

fun UiStrings.newCategorySaveErrorMessage(error: CreateCategoryError): String = when (error) {
    CreateCategoryError.EmptyName -> newCategorySaveErrorEmpty
    CreateCategoryError.DuplicateName -> newCategorySaveErrorDuplicate
    CreateCategoryError.Network -> newCategorySaveErrorNetwork
    is CreateCategoryError.Unknown -> newCategorySaveErrorUnknown
}