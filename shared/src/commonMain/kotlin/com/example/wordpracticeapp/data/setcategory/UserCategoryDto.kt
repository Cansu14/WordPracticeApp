package com.example.wordpracticeapp.data.setcategory

import com.example.wordpracticeapp.domain.setcategory.UserCategory
import kotlinx.serialization.Serializable

@Serializable
internal data class UserCategoryDto(
    val id: String,
    val name: String,
)

internal fun UserCategoryDto.toDomain() = UserCategory(
    id = id,
    name = name,
)