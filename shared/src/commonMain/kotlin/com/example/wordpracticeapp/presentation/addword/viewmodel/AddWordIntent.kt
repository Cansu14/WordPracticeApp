package com.example.wordpracticeapp.presentation.addword.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.addword.CreateWordError
import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError
import com.example.wordpracticeapp.domain.setcategory.UserCategory
import com.example.wordpracticeapp.domain.words.WordsLoadError

sealed class AddWordIntent : Reducer.Intent {
    data object Opened : AddWordIntent()

    data object RetryClicked : AddWordIntent()

    data object BackClicked : AddWordIntent()

    data class TermChanged(val value: String) : AddWordIntent()

    data class TranslationPreviewLoading(val forTerm: String) : AddWordIntent()

    data class TranslationPreviewResolved(
        val forTerm: String,
        val translation: String,
        val poolWordId: String,
    ) : AddWordIntent()

    data class TranslationPreviewMissing(val forTerm: String) : AddWordIntent()

    data object TranslationPreviewIdle : AddWordIntent()

    data class CategoryToggled(val categoryId: String) : AddWordIntent()

    data object SaveClicked : AddWordIntent()

    data object SaveResolveMissing : AddWordIntent()

    data object SaveWithoutTranslationConfirmed : AddWordIntent()

    data object SaveWithoutTranslationDismissed : AddWordIntent()

    data object SaveSucceeded : AddWordIntent()

    data class SaveFailed(val error: CreateWordError) : AddWordIntent()

    data class CategoriesLoadSucceeded(val categories: List<UserCategory>) : AddWordIntent()

    data class CategoriesLoadFailed(val error: WordsLoadError) : AddWordIntent()

    data object AddCategoryClicked : AddWordIntent()

    data object AddCategorySheetDismissed : AddWordIntent()

    data class AddCategoryNameChanged(val name: String) : AddWordIntent()

    data object AddCategorySaveClicked : AddWordIntent()

    data class AddCategorySaveFailed(val error: CreateCategoryError) : AddWordIntent()

    data class AddCategorySaveSucceeded(
        val categories: List<UserCategory>,
        val newCategoryId: String,
    ) : AddWordIntent()
}