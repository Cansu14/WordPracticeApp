package com.example.wordpracticeapp.presentation.editword.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.setnote.WordNoteLimits
import com.example.wordpracticeapp.domain.setnote.normalizedWordNoteOrNull

class EditWordReducer : Reducer<EditWordIntent, EditWordState, EditWordEffect> {
    override fun reduce(
        state: EditWordState,
        intent: EditWordIntent,
    ): Pair<EditWordState, EditWordEffect?> = when (intent) {
        is EditWordIntent.Opened -> {
            val ready = state.status.categoriesState as? EditWordCategoriesState.Ready
            val selected = if (ready != null) {
                resolveSelectedCategoryId(ready.categories, intent.categoryId, intent.categoryName)
            } else {
                intent.categoryId
            }
            state.copy(
                status = EditWordStatus(
                    selectedCategoryId = selected,
                    noteInput = intent.note.orEmpty(),
                    saving = false,
                    categoriesState = EditWordCategoriesState.Loading,
                    saveError = null,
                ),
            ) to null
        }

        is EditWordIntent.LoadSucceeded -> {
            val resolved = resolveSelectedCategoryId(intent.categories, intent.categoryId, intent.categoryName)
            state.copy(
                status = state.status.copy(
                    categoriesState = EditWordCategoriesState.Ready(intent.categories),
                    selectedCategoryId = resolved,
                    saving = false,
                ),
            ) to null
        }

        is EditWordIntent.LoadFailed -> state.copy(
            status = state.status.copy(
                categoriesState = EditWordCategoriesState.Error(intent.error),
            ),
        ) to null

        is EditWordIntent.CategoryToggled -> state.copy(
            status = state.status.copy(
                selectedCategoryId = if (state.status.selectedCategoryId == intent.categoryId) {
                    null
                } else {
                    intent.categoryId
                },
                saveError = null,
            ),
        ) to null

        is EditWordIntent.NoteChanged -> state.copy(
            status = state.status.copy(
                noteInput = intent.note.take(WordNoteLimits.MAX_LENGTH),
                saveError = null,
            ),
        ) to null

        EditWordIntent.SaveClicked -> state.copy(
            status = state.status.copy(saving = true, saveError = null),
        ) to null

        EditWordIntent.SaveSucceeded -> {
            val categories = (state.status.categoriesState as? EditWordCategoriesState.Ready)
                ?.categories
            val categoryName = categories
                ?.find { it.id == state.status.selectedCategoryId }
                ?.name
            val note = state.status.noteInput.normalizedWordNoteOrNull()
            state.copy(status = state.status.copy(saving = false)) to EditWordEffect.Saved(
                wordId = state.wordId,
                categoryId = state.status.selectedCategoryId,
                categoryName = categoryName,
                note = note,
            )
        }

        is EditWordIntent.SaveFailed -> state.copy(
            status = state.status.copy(
                saving = false,
                saveError = intent.error,
            ),
        ) to null

        EditWordIntent.CancelClicked -> state to EditWordEffect.Dismiss
    }
}
