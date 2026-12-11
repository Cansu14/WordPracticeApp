package com.example.wordpracticeapp.data.editcategories

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class UserCategoryInsertDto(
    @SerialName("user_id") val userId: String,
    val name: String,
)