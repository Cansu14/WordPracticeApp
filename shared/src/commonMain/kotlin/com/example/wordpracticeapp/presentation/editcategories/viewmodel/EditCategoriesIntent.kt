package com.example.wordpracticeapp.presentation.editcategories.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.editcategories.UserCategoryWithWordCount
import com.example.wordpracticeapp.domain.words.WordsLoadError

sealed class EditCategoriesIntent : Reducer.Intent {
    data object Opened : EditCategoriesIntent()

    data class LoadSucceeded(val categories: List<UserCategoryWithWordCount>) : EditCategoriesIntent()

    data class LoadFailed(val error: WordsLoadError) : EditCategoriesIntent()

    data object BackClicked : EditCategoriesIntent()

    data object AddCategoryClicked : EditCategoriesIntent()

    data object AddCategorySheetDismissed : EditCategoriesIntent()

    data class CategoryCreatedFromSheet(val category: UserCategoryWithWordCount) : EditCategoriesIntent()

    data class CategoryClicked(val categoryId: String) : EditCategoriesIntent()

    data object EditCategoryDismissed : EditCategoriesIntent()

    data class EditCategoryChanged(val value: String) : EditCategoriesIntent()

    data object EditCategorySaveClicked : EditCategoriesIntent()

    data class EditCategorySaveSucceeded(val category: UserCategoryWithWordCount) : EditCategoriesIntent()

    data class EditCategorySaveFailed(val duplicate: Boolean) : EditCategoriesIntent()

    data class DeleteCategoryClicked(val categoryId: String) : EditCategoriesIntent()

    data class DeleteCategoryFailed(val categoryId: String) : EditCategoriesIntent()

    data object ActionErrorDismissed : EditCategoriesIntent()
}
