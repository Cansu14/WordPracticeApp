package com.example.wordpracticeapp.presentation.setcategory.viewmodel

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SetCategorySelectionTest {
  private val categories = listOf(
    SetCategoryChipModel(id = "550E8400-E29B-41D4-A716-446655440000", name = "Time"),
    SetCategoryChipModel(id = "cat-2", name = "Travel"),
  )

  @Test
  fun resolveSelectedCategoryId_matchesIdIgnoreCase() {
    val selected = resolveSelectedCategoryId(
      categories = categories,
      categoryId = "550e8400-e29b-41d4-a716-446655440000",
      categoryName = null,
    )
    assertEquals(categories.first().id, selected)
  }

  @Test
  fun resolveSelectedCategoryId_fallsBackToCategoryName() {
    val selected = resolveSelectedCategoryId(
      categories = categories,
      categoryId = null,
      categoryName = "time",
    )
    assertEquals(categories.first().id, selected)
  }

  @Test
  fun resolveSelectedCategoryId_returnsNullWhenUnknown() {
    assertNull(
      resolveSelectedCategoryId(
        categories = categories,
        categoryId = null,
        categoryName = "Missing",
      ),
    )
  }
}