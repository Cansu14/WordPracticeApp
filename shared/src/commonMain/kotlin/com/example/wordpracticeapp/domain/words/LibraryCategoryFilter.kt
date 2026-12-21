package com.example.wordpracticeapp.domain.words

/** Sentinel id for the synthetic “All” filter chip (not a server category). */
const val LIBRARY_CATEGORY_FILTER_ALL_ID = "__all__"

/** Sentinel id for words with no category (not a server category). */
const val LIBRARY_CATEGORY_FILTER_UNCATEGORIZED_ID = "__uncategorized__"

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

/** Drop category ids that no longer exist after a library refresh; keep uncategorized sentinel. */
fun LibraryCategoryFilter.prunedTo(availableCategoryIds: Set<String>): LibraryCategoryFilter = when (this) {
    LibraryCategoryFilter.All -> LibraryCategoryFilter.All
    is LibraryCategoryFilter.Categories -> {
        val kept = ids.filter { id ->
            id == LIBRARY_CATEGORY_FILTER_UNCATEGORIZED_ID || id in availableCategoryIds
        }.toSet()
        if (kept.isEmpty()) LibraryCategoryFilter.All else LibraryCategoryFilter.Categories(kept)
    }
}

fun LibraryCategoryFilter.matchesWordCategory(categoryId: String?): Boolean = when (this) {
    LibraryCategoryFilter.All -> true
    is LibraryCategoryFilter.Categories -> {
        val matchesAssigned = categoryId != null && categoryId in ids
        val matchesUncategorized =
            LIBRARY_CATEGORY_FILTER_UNCATEGORIZED_ID in ids && categoryId == null
        matchesAssigned || matchesUncategorized
    }
}
