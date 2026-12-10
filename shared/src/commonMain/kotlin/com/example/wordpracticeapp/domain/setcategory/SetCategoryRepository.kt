package com.example.wordpracticeapp.domain.setcategory

interface SetCategoryRepository {
    suspend fun listCategories(): List<UserCategory>

    suspend fun updateWordCategory(
        wordId: String,
        categoryId: String?,
    )
}