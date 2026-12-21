package com.example.wordpracticeapp.presentation.words.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.words.LibraryCategoryFilter
import com.example.wordpracticeapp.domain.words.WordsLibrary
import com.example.wordpracticeapp.domain.words.prunedTo
import com.example.wordpracticeapp.domain.words.toggled
import com.example.wordpracticeapp.presentation.components.foundation.WordActionError
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordLaunch

class WordsReducer : Reducer<WordsIntent, WordsState, WordsEffect> {
    override fun reduce(
        state: WordsState,
        intent: WordsIntent,
    ): Pair<WordsState, WordsEffect?> = when (intent) {
        WordsIntent.Opened -> when (state.status) {
            is WordsStatus.Ready,
            is WordsStatus.Error,
            -> state to null
            else -> state.copy(status = WordsStatus.Loading) to null
        }

        WordsIntent.ScreenResumed -> state to null

        is WordsIntent.LoadSucceeded -> {
            val previous = state.status as? WordsStatus.Ready
            val content = intent.library.toReadyContent(
                preserveFrom = previous?.content,
                retainedCategoryFilter = state.retainedCategoryFilter,
                retainedSearchQuery = state.retainedSearchQuery,
            )
            state.copy(
                status = WordsStatus.Ready(content),
                retainedCategoryFilter = content.categoryFilter,
                retainedSearchQuery = content.searchQuery,
            ) to null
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

        is WordsIntent.DeleteWordClicked -> {
            val ready = state.status as? WordsStatus.Ready ?: return state to null
            if (intent.wordId in ready.content.deletingWordIds) return state to null
            updateReady(state) { content ->
                content.copy(
                    deletingWordIds = content.deletingWordIds + intent.wordId,
                    actionError = null,
                )
            } to null
        }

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
                editWordLaunch = EditWordLaunch(
                    wordId = word.id,
                    term = word.term,
                    translation = word.translation,
                    categoryId = word.categoryId,
                    categoryName = word.categoryName,
                    note = word.note,
                ),
            )
        } to null

        WordsIntent.EditWordDismissed -> updateReady(state) { content ->
            content.copy(editWordLaunch = null)
        } to null
    }

    private fun updateReady(
        state: WordsState,
        transform: (WordsReadyContent) -> WordsReadyContent,
    ): WordsState {
        val ready = state.status as? WordsStatus.Ready ?: return state
        val nextContent = transform(ready.content)
        return state.copy(
            status = WordsStatus.Ready(nextContent),
            retainedCategoryFilter = nextContent.categoryFilter,
            retainedSearchQuery = nextContent.searchQuery,
        )
    }

    private fun WordsLibrary.toReadyContent(
        preserveFrom: WordsReadyContent? = null,
        retainedCategoryFilter: LibraryCategoryFilter = LibraryCategoryFilter.All,
        retainedSearchQuery: String = "",
    ): WordsReadyContent {
        val listWords = words.map { it.toListWord() }
        val categoryOptions = categories.map { WordsCategoryOption(id = it.id, name = it.name) }
        val availableIds = categoryOptions.map { it.id }.toSet()
        val categoryFilter = (preserveFrom?.categoryFilter ?: retainedCategoryFilter)
            .prunedTo(availableIds)
        val base = WordsReadyContent(
            allWords = listWords,
            categories = categoryOptions,
            searchQuery = preserveFrom?.searchQuery ?: retainedSearchQuery,
            categoryFilter = categoryFilter,
            visibleWords = emptyList(),
            deletingWordIds = emptySet(),
            editWordLaunch = null,
            actionError = preserveFrom?.actionError,
        )
        return base.rebuild()
    }

    private fun WordsReadyContent.withSearchQuery(query: String): WordsReadyContent =
        rebuild(searchQuery = query)

    private fun WordsReadyContent.withCategoryChipToggled(categoryId: String): WordsReadyContent =
        rebuild(categoryFilter = categoryFilter.toggled(categoryId))

    private fun WordsReadyContent.rebuild(
        allWords: List<WordsListWord> = this.allWords,
        categories: List<WordsCategoryOption> = this.categories,
        searchQuery: String = this.searchQuery,
        categoryFilter: LibraryCategoryFilter = this.categoryFilter,
        deletingWordIds: Set<String> = this.deletingWordIds,
        editWordLaunch: EditWordLaunch? = this.editWordLaunch,
        actionError: WordActionError? = this.actionError,
    ): WordsReadyContent = copy(
        allWords = allWords,
        categories = categories,
        searchQuery = searchQuery,
        categoryFilter = categoryFilter,
        visibleWords = filterLibraryWords(allWords, searchQuery, categoryFilter),
        deletingWordIds = deletingWordIds,
        editWordLaunch = editWordLaunch,
        actionError = actionError,
    )
}
