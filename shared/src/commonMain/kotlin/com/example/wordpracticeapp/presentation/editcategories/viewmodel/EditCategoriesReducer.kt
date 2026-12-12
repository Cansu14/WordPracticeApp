package com.example.wordpracticeapp.presentation.editcategories.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError
import com.example.wordpracticeapp.domain.editcategories.UserCategoryWithWordCount
import com.example.wordpracticeapp.presentation.addcategory.AddCategorySheetState
import com.example.wordpracticeapp.presentation.components.foundation.WordActionError

class EditCategoriesReducer : Reducer<EditCategoriesIntent, EditCategoriesState, EditCategoriesEffect> {
    override fun reduce(
        state: EditCategoriesState,
        intent: EditCategoriesIntent,
    ): Pair<EditCategoriesState, EditCategoriesEffect?> = when (intent) {
        EditCategoriesIntent.Opened -> state.copy(status = EditCategoriesStatus.Loading) to null

        is EditCategoriesIntent.LoadSucceeded -> {
            val previous = state.status as? EditCategoriesStatus.Ready
            val content = intent.categories.toReadyContent(
                preserveDeleting = previous?.content?.deletingCategoryIds.orEmpty(),
                preserveActionError = previous?.content?.actionError,
            )
            state.copy(status = EditCategoriesStatus.Ready(content)) to null
        }

        is EditCategoriesIntent.LoadFailed -> state.copy(
            status = EditCategoriesStatus.Error(intent.error),
        ) to null

        EditCategoriesIntent.BackClicked -> state to EditCategoriesEffect.NavigateBack

        EditCategoriesIntent.AddCategoryClicked -> updateReady(state) { content ->
            content.copy(addCategorySheet = AddCategorySheetState.Visible(nameInput = ""))
        } to null

        EditCategoriesIntent.AddCategorySheetDismissed -> updateReady(state) { content ->
            val sheet = content.addCategorySheet as? AddCategorySheetState.Visible ?: return@updateReady content
            if (sheet.saving) content else content.copy(addCategorySheet = AddCategorySheetState.Hidden)
        } to null

        is EditCategoriesIntent.AddCategoryNameChanged -> updateReady(state) { content ->
            val sheet = content.addCategorySheet as? AddCategorySheetState.Visible ?: return@updateReady content
            content.copy(
                addCategorySheet = sheet.copy(
                    nameInput = intent.name,
                    saveError = null,
                ),
            )
        } to null

        EditCategoriesIntent.AddCategorySaveClicked -> updateReady(state) { content ->
            val sheet = content.addCategorySheet as? AddCategorySheetState.Visible ?: return@updateReady content
            if (sheet.saving) return@updateReady content
            val trimmed = sheet.nameInput.trim()
            if (trimmed.isEmpty()) {
                return@updateReady content.copy(
                    addCategorySheet = sheet.copy(
                        saving = false,
                        saveError = CreateCategoryError.EmptyName,
                    ),
                )
            }
            content.copy(
                addCategorySheet = sheet.copy(saving = true, saveError = null),
            )
        } to null

        is EditCategoriesIntent.AddCategorySaveFailed -> updateReady(state) { content ->
            val sheet = content.addCategorySheet as? AddCategorySheetState.Visible ?: return@updateReady content
            content.copy(
                addCategorySheet = sheet.copy(saving = false, saveError = intent.error),
            )
        } to null

        is EditCategoriesIntent.DeleteCategoryClicked -> updateReady(state) { content ->
            content.copy(
                deletingCategoryIds = content.deletingCategoryIds + intent.categoryId,
                actionError = null,
            )
        } to null

        is EditCategoriesIntent.DeleteCategoryFailed -> updateReady(state) { content ->
            content.copy(
                deletingCategoryIds = content.deletingCategoryIds - intent.categoryId,
                actionError = WordActionError.DeleteCategoryFailed(intent.categoryId),
            )
        } to null

        EditCategoriesIntent.ActionErrorDismissed -> updateReady(state) { content ->
            content.copy(actionError = null)
        } to null
    }

    private fun updateReady(
        state: EditCategoriesState,
        transform: (EditCategoriesReadyContent) -> EditCategoriesReadyContent,
    ): EditCategoriesState {
        val ready = state.status as? EditCategoriesStatus.Ready ?: return state
        return state.copy(status = EditCategoriesStatus.Ready(transform(ready.content)))
    }

    private fun List<UserCategoryWithWordCount>.toReadyContent(
        preserveDeleting: Set<String>,
        preserveActionError: WordActionError?,
    ): EditCategoriesReadyContent = EditCategoriesReadyContent(
        categories = map { category ->
            EditCategoryRow(
                id = category.id,
                name = category.name,
                wordCount = category.wordCount,
            )
        },
        deletingCategoryIds = preserveDeleting.filter { id ->
            any { row -> row.id == id }
        }.toSet(),
        addCategorySheet = AddCategorySheetState.Hidden,
        actionError = preserveActionError,
    )
}