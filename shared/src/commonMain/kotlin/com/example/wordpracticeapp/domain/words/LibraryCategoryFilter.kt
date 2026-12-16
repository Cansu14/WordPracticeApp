package com.example.wordpracticeapp.domain.words

/** Sentinel id for the synthetic “All” filter chip (not a server category). */
const val LIBRARY_CATEGORY_FILTER_ALL_ID = "__all__"

sealed interface LibraryCategoryFilter {
    data object All : LibraryCategoryFilter

    data class Categories(val ids: Set<String>) : LibraryCategoryFilter
}

fun LibraryCategoryFilter.toggled(categoryId: String): LibraryCategoryFilter {
    if (categoryId == LIBRARY_CATEGORY_FILTER_ALL_ID) return LibraryCategoryFilter.All
    return when (this) {
        LibraryCategoryFilter.All -> LibraryCategoryFilter.Categories(setOf(categoryId))
        is LibraryCategoryFilter.Categories -> {
            val toggled = if (categoryId in ids) ids - categoryId else ids + categoryId
            if (toggled.isEmpty()) LibraryCategoryFilter.All else LibraryCategoryFilter.Categories(toggled)
        }
    }
}