package com.example.wordpracticeapp.domain.editcategories

import com.example.wordpracticeapp.common.network.isLikelyNetworkError

fun Throwable.toCreateCategoryError(): CreateCategoryError {
    if (isLikelyNetworkError()) return CreateCategoryError.Network
    val message = message?.lowercase().orEmpty()
    if (
        message.contains("duplicate") ||
        message.contains("unique constraint") ||
        message.contains("user_categories_user_name_unique")
    ) {
        return CreateCategoryError.DuplicateName
    }
    return CreateCategoryError.Unknown(this)
}