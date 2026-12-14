package com.example.wordpracticeapp.presentation.addcategory.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError
import com.example.wordpracticeapp.domain.editcategories.UserCategoryWithWordCount

sealed class AddCategoryIntent : Reducer.Intent {
    data object Opened : AddCategoryIntent()

    data object Ready : AddCategoryIntent()

    data class NameChanged(val name: String) : AddCategoryIntent()

    data object SaveClicked : AddCategoryIntent()

    data class SaveSucceeded(val category: UserCategoryWithWordCount) : AddCategoryIntent()

    data class SaveFailed(val error: CreateCategoryError) : AddCategoryIntent()

    data object CancelClicked : AddCategoryIntent()
}