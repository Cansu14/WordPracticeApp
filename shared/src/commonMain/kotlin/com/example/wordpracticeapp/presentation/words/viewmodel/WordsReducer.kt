package com.example.wordpracticeapp.presentation.words.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.words.WordsLibrary
import com.example.wordpracticeapp.presentation.components.foundation.WordActionError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryLaunch

class WordsReducer : Reducer<WordsIntent, WordsState, WordsEffect> {
    override fun reduce(
        state: WordsState,
        intent: WordsIntent,
    ): Pair<WordsState, WordsEffect?> = when (intent) {
        WordsIntent.Opened -> state.copy(status = WordsStatus.Loading) to null

        WordsIntent.ScreenResumed -> state to null

        is WordsIntent.LoadSucceeded -> {
            val previous = state.status as? WordsStatus.Ready
            val content = intent.library.toReadyContent(
                preserveFrom = previous?.content,
            )
            state.copy(status = WordsStatus.Ready(content)) to null
        }

        is WordsIntent.LoadFailed -> state.copy(
            status = WordsStatus.Error(intent.error),
        ) to null

        is WordsIntent.SearchQueryChanged -> updateReady(state) { content ->
            content.withSearchQuery(intent.query)
        } to null

        is WordsIntent.CategoryChipClicked -> updateReady(state) { content ->
            content.withCategoryChipToggled(intent.categoryId)
        } to null

        is WordsIntent.DeleteWordClicked -> updateReady(state) { content ->
            content.copy(
                deletingWordIds = content.deletingWordIds + intent.wordId,
                actionError = null,
            )
        } to null

        is WordsIntent.DeleteWordFailed -> updateReady(state) { content ->
            content.copy(
                deletingWordIds = content.deletingWordIds - intent.wordId,
                actionError = WordActionError.DeleteFailed(intent.wordId),
            )
        } to null

        WordsIntent.ActionErrorDismissed -> updateReady(state) { content ->
            content.copy(actionError = null)
        } to null

        WordsIntent.AddWordClicked -> state to WordsEffect.NavigateToAddWord

        WordsIntent.EditCategoriesClicked -> state to WordsEffect.NavigateToEditCategories

        is WordsIntent.WordCardClicked -> updateReady(state) { content ->
            val word = content.allWords.find { it.id == intent.wordId } ?: return@updateReady content
            content.copy(
                setCategoryLaunch = SetCategoryLaunch(
                    wordId = word.id,
                    term = word.term,
                    translation = word.translation,
                    categoryId = word.categoryId,
                    categoryName = word.categoryName,
                ),
            )
        } to null

        WordsIntent.SetCategoryDismissed -> updateReady(state) { content ->
            content.copy(setCategoryLaunch = null)
        } to null

        is WordsIntent.BottomTabSelected -> state to intent.tab.toEffect()
    }

    private fun updateReady(
        state: WordsState,
        transform: (WordsReadyContent) -> WordsReadyContent,
    ): WordsState {
        val ready = state.status as? WordsStatus.Ready ?: return state
        return state.copy(status = WordsStatus.Ready(transform(ready.content)))
    }

    private fun WordsLibrary.toReadyContent(
        preserveFrom: WordsReadyContent? = null,
    ): WordsReadyContent {
        val listWords = words.map { it.toListWord() }
        val categoryOptions = categories.map { WordsCategoryOption(id = it.id, name = it.name) }
        val base = WordsReadyContent(
            allWords = listWords,
            categories = categoryOptions,
            searchQuery = preserveFrom?.searchQuery ?: "",
            categoryFilter = preserveFrom?.categoryFilter ?: WordsCategoryFilter.All,
            visibleWords = emptyList(),
            deletingWordIds = emptySet(),
            setCategoryLaunch = null,
            actionError = preserveFrom?.actionError,
        )
        return base.rebuild()
    }

    private fun WordsReadyContent.withSearchQuery(query: String): WordsReadyContent =
        rebuild(searchQuery = query)

    private fun WordsReadyContent.withCategoryChipToggled(categoryId: String): WordsReadyContent {
        val nextFilter = when {
            categoryId == WORDS_FILTER_ALL_ID -> WordsCategoryFilter.All
            categoryFilter is WordsCategoryFilter.All -> WordsCategoryFilter.Categories(setOf(categoryId))
            categoryFilter is WordsCategoryFilter.Categories -> {
                val toggled = if (categoryId in categoryFilter.ids) {
                    categoryFilter.ids - categoryId
                } else {
                    categoryFilter.ids + categoryId
                }
                if (toggled.isEmpty()) WordsCategoryFilter.All else WordsCategoryFilter.Categories(toggled)
            }
            else -> categoryFilter
        }
        return rebuild(categoryFilter = nextFilter)
    }

    private fun WordsReadyContent.rebuild(
        allWords: List<WordsListWord> = this.allWords,
        categories: List<WordsCategoryOption> = this.categories,
        searchQuery: String = this.searchQuery,
        categoryFilter: WordsCategoryFilter = this.categoryFilter,
        deletingWordIds: Set<String> = this.deletingWordIds,
        setCategoryLaunch: SetCategoryLaunch? = this.setCategoryLaunch,
        actionError: WordActionError? = this.actionError,
    ): WordsReadyContent = copy(
        allWords = allWords,
        categories = categories,
        searchQuery = searchQuery,
        categoryFilter = categoryFilter,
        visibleWords = filterLibraryWords(allWords, searchQuery, categoryFilter),
        deletingWordIds = deletingWordIds,
        setCategoryLaunch = setCategoryLaunch,
        actionError = actionError,
    )

    private fun WordPracticeMainTab.toEffect(): WordsEffect? = when (this) {
        WordPracticeMainTab.Home -> WordsEffect.NavigateToHome
        WordPracticeMainTab.Words -> null
        WordPracticeMainTab.Practice -> WordsEffect.NavigateToPractice
        WordPracticeMainTab.Profile -> WordsEffect.NavigateToProfile
    }
}