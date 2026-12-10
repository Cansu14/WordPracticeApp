package com.example.wordpracticeapp.data.words

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class UserWordLibraryRowDto(
    val id: String,
    val term: String,
    val translation: String,
    @SerialName("category_id") val categoryId: String? = null,
    @SerialName("created_at") val createdAt: String? = null,
)