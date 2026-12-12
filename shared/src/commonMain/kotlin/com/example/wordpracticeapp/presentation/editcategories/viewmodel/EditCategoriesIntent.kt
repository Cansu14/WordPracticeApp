package com.example.wordpracticeapp.presentation.editcategories.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError
import com.example.wordpracticeapp.domain.editcategories.UserCategoryWithWordCount
import com.example.wordpracticeapp.domain.words.WordsLoadError

sealed class EditCategoriesIntent : Reducer.Intent {
    data object Opened : EditCategoriesIntent()

    data class LoadSucceeded(val categories: List<UserCategoryWithWordCount>) : EditCategoriesIntent()

    data class LoadFailed(val error: WordsLoadError) : EditCategoriesIntent()

    data object BackClicked : EditCategoriesIntent()

    data object AddCategoryClicked : EditCategoriesIntent()

    data object AddCategorySheetDismissed : EditCategoriesIntent()

    data class AddCategoryNameChanged(val name: String) : EditCategoriesIntent()

    data object AddCategorySaveClicked : EditCategoriesIntent()

    data class AddCategorySaveFailed(val error: CreateCategoryError) : EditCategoriesIntent()

    data class DeleteCategoryClicked(val categoryId: String) : EditCategoriesIntent()

    data class DeleteCategoryFailed(val categoryId: String) : EditCategoriesIntent()

    data object ActionErrorDismissed : EditCategoriesIntent()
}