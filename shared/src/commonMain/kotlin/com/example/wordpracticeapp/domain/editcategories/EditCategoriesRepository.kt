package com.example.wordpracticeapp.domain.editcategories

interface EditCategoriesRepository {
    suspend fun listCategoriesWithWordCounts(): List<UserCategoryWithWordCount>

    suspend fun createCategory(name: String): UserCategoryWithWordCount

    suspend fun updateCategoryName(categoryId: String, name: String): UserCategoryWithWordCount

    suspend fun deleteCategory(categoryId: String)
}