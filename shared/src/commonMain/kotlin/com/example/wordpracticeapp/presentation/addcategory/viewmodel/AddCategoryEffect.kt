package com.example.wordpracticeapp.presentation.addcategory.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.editcategories.UserCategoryWithWordCount

sealed class AddCategoryEffect : Reducer.Effect {
    data object Dismiss : AddCategoryEffect()

    data class Created(val category: UserCategoryWithWordCount) : AddCategoryEffect()
}