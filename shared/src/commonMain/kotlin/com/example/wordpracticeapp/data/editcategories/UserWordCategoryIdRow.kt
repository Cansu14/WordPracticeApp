package com.example.wordpracticeapp.data.editcategories

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class UserWordCategoryIdRow(
    @SerialName("category_id") val categoryId: String? = null,
)