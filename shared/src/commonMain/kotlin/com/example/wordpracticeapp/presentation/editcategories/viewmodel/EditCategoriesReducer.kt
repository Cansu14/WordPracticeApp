package com.example.wordpracticeapp.presentation.editcategories.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.editcategories.UserCategoryWithWordCount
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
                preserveEdit = previous?.content,
            )
            state.copy(status = EditCategoriesStatus.Ready(content)) to null
        }

        is EditCategoriesIntent.LoadFailed -> state.copy(
            status = EditCategoriesStatus.Error(intent.error),
        ) to null

        EditCategoriesIntent.BackClicked -> state to EditCategoriesEffect.NavigateBack

        EditCategoriesIntent.AddCategoryClicked -> updateReady(state) { content ->
            if (content.editCategoryVisible || content.editCategorySaving) content
            else content.copy(addCategorySheetOpen = true)
        } to null

        EditCategoriesIntent.AddCategorySheetDismissed -> updateReady(state) { content ->
            content.copy(addCategorySheetOpen = false)
        } to null

        is EditCategoriesIntent.CategoryCreatedFromSheet -> updateReady(state) { content ->
            content.copy(addCategorySheetOpen = false)
        } to null

        is EditCategoriesIntent.CategoryClicked -> updateReady(state) { content ->
            if (content.editCategorySaving ||
                content.addCategorySheetOpen ||
                intent.categoryId in content.deletingCategoryIds
            ) {
                content
            } else {
                val category = content.categories.find { it.id == intent.categoryId } ?: return@updateReady content
                content.copy(
                    editCategoryVisible = true,
                    editCategoryId = category.id,
                    editCategoryDraft = category.name,
                    editCategorySaving = false,
                    editCategoryError = null,
                )
            }
        } to null

        EditCategoriesIntent.EditCategoryDismissed -> updateReady(state) { content ->
            if (content.editCategorySaving) content
            else content.clearEditCategory()
        } to null

        is EditCategoriesIntent.EditCategoryChanged -> updateReady(state) { content ->
            if (!content.editCategoryVisible || content.editCategorySaving) content
            else content.copy(editCategoryDraft = intent.value, editCategoryError = null)
        } to null

        EditCategoriesIntent.EditCategorySaveClicked -> updateReady(state) { content ->
            when {
                !content.editCategoryVisible || content.editCategorySaving -> content
                content.editCategoryDraft.trim().isEmpty() -> content.copy(
                    editCategoryError = EditCategoryNameError.Empty,
                )
                else -> content.copy(editCategorySaving = true, editCategoryError = null)
            }
        } to null

        is EditCategoriesIntent.EditCategorySaveSucceeded -> updateReady(state) { content ->
            content.copy(
                categories = content.categories.map { row ->
                    if (row.id == intent.category.id) {
                        row.copy(name = intent.category.name)
                    } else {
                        row
                    }
                },
            ).clearEditCategory()
        } to null

        is EditCategoriesIntent.EditCategorySaveFailed -> updateReady(state) { content ->
            content.copy(
                editCategorySaving = false,
                editCategoryError = if (intent.duplicate) {
                    EditCategoryNameError.Duplicate
                } else {
                    EditCategoryNameError.SaveFailed
                },
            )
        } to null

        is EditCategoriesIntent.DeleteCategoryClicked -> updateReady(state) { content ->
            if (intent.categoryId in content.deletingCategoryIds || content.editCategoryVisible) content
            else content.copy(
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
        preserveEdit: EditCategoriesReadyContent?,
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
        addCategorySheetOpen = false,
        editCategoryVisible = preserveEdit?.editCategoryVisible == true &&
            preserveEdit.editCategoryId != null &&
            any { it.id == preserveEdit.editCategoryId },
        editCategoryId = preserveEdit?.editCategoryId?.takeIf { id -> any { it.id == id } },
        editCategoryDraft = preserveEdit?.editCategoryDraft.orEmpty(),
        editCategorySaving = preserveEdit?.editCategorySaving == true,
        editCategoryError = preserveEdit?.editCategoryError,
        actionError = preserveActionError,
    )

    private fun EditCategoriesReadyContent.clearEditCategory() = copy(
        editCategoryVisible = false,
        editCategoryId = null,
        editCategoryDraft = "",
        editCategorySaving = false,
        editCategoryError = null,
    )
}
