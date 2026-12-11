package com.example.wordpracticeapp.domain.editcategories

sealed interface CreateCategoryError {
    data object EmptyName : CreateCategoryError

    data object DuplicateName : CreateCategoryError

    data object Network : CreateCategoryError

    data class Unknown(val cause: Throwable? = null) : CreateCategoryError
}