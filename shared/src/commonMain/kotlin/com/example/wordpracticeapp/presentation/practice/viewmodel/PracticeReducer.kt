package com.example.wordpracticeapp.presentation.practice.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.words.WordsLibrary
class PracticeReducer : Reducer<PracticeIntent, PracticeState, PracticeEffect> {
    override fun reduce(
        state: PracticeState,
        intent: PracticeIntent,
    ): Pair<PracticeState, PracticeEffect?> = when (intent) {
        PracticeIntent.Opened -> state.copy(status = PracticeStatus.Loading) to null

        PracticeIntent.ScreenResumed -> state to null

        is PracticeIntent.LoadSucceeded -> {
            val previous = state.status as? PracticeStatus.Ready
            val content = intent.library.toReadyContent(
                preserveFilter = previous?.content?.categoryFilter,
            )
            state.copy(status = PracticeStatus.Ready(content)) to null
        }

        is PracticeIntent.LoadFailed -> state.copy(
            status = PracticeStatus.Error(intent.error),
        ) to null

        is PracticeIntent.CategoryChipClicked -> updateReady(state) { content ->
            content.withCategoryChipToggled(intent.categoryId)
        } to null

        PracticeIntent.FilterCardsClicked,
        PracticeIntent.StartPracticeClicked,
        -> state to null
    }

    private fun updateReady(
        state: PracticeState,
        transform: (PracticeReadyContent) -> PracticeReadyContent,
    ): PracticeState {
        val ready = state.status as? PracticeStatus.Ready ?: return state
        return state.copy(status = PracticeStatus.Ready(transform(ready.content)))
    }

    private fun WordsLibrary.toReadyContent(
        preserveFilter: PracticeCategoryFilter? = null,
    ): PracticeReadyContent = PracticeReadyContent(
        categories = categories.map { PracticeCategoryOption(id = it.id, name = it.name) },
        categoryFilter = preserveFilter ?: PracticeCategoryFilter.All,
    )

    private fun PracticeReadyContent.withCategoryChipToggled(categoryId: String): PracticeReadyContent {
        val nextFilter = when {
            categoryId == PRACTICE_FILTER_ALL_ID -> PracticeCategoryFilter.All
            categoryFilter is PracticeCategoryFilter.All -> PracticeCategoryFilter.Categories(setOf(categoryId))
            categoryFilter is PracticeCategoryFilter.Categories -> {
                val toggled = if (categoryId in categoryFilter.ids) {
                    categoryFilter.ids - categoryId
                } else {
                    categoryFilter.ids + categoryId
                }
                if (toggled.isEmpty()) {
                    PracticeCategoryFilter.All
                } else {
                    PracticeCategoryFilter.Categories(toggled)
                }
            }
            else -> categoryFilter
        }
        return copy(categoryFilter = nextFilter)
    }

}