package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.setcategory.SetCategoryLoadError

fun UiStrings.setCategoryLoadErrorMessage(error: SetCategoryLoadError): String = when (error) {
    SetCategoryLoadError.Network -> setCategoryLoadErrorNetwork
    is SetCategoryLoadError.Unknown -> setCategoryLoadErrorUnknown
}

fun UiStrings.setCategorySaveErrorMessage(error: SetCategoryLoadError): String = when (error) {
    SetCategoryLoadError.Network -> setCategorySaveErrorNetwork
    is SetCategoryLoadError.Unknown -> setCategorySaveErrorUnknown
}