package com.example.wordpracticeapp.domain.setcategory

sealed class SetCategoryLoadError {
    data object Network : SetCategoryLoadError()

    data class Unknown(val cause: Throwable? = null) : SetCategoryLoadError()
}