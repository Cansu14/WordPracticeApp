package com.example.wordpracticeapp.presentation.editword.viewmodel

internal fun resolveSelectedCategoryId(
    categories: List<EditWordCategoryChip>,
    categoryId: String?,
    categoryName: String?,
): String? {
    if (!categoryId.isNullOrBlank()) {
        categories.find { it.id.equals(categoryId, ignoreCase = true) }?.let { return it.id }
    }
    if (!categoryName.isNullOrBlank()) {
        categories.find { it.name.equals(categoryName, ignoreCase = true) }?.let { return it.id }
    }
    return categoryId?.takeIf { it.isNotBlank() }
}
