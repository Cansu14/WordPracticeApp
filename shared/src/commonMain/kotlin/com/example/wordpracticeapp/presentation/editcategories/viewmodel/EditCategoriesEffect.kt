package com.example.wordpracticeapp.presentation.editcategories.viewmodel

import com.example.wordpracticeapp.common.base.Reducer

sealed class EditCategoriesEffect : Reducer.Effect {
    data object NavigateBack : EditCategoriesEffect()
}