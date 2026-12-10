package com.example.wordpracticeapp.presentation.setcategory.viewmodel

import com.example.wordpracticeapp.common.base.Reducer

class SetCategoryReducer : Reducer<SetCategoryIntent, SetCategoryState, SetCategoryEffect> {
    override fun reduce(
        state: SetCategoryState,
        intent: SetCategoryIntent,
    ): Pair<SetCategoryState, SetCategoryEffect?> = when (intent) {
        is SetCategoryIntent.Opened -> {
            val categories = (state.status.categoriesState as? SetCategoryCategoriesState.Ready)?.categories
            val selected = if (categories != null) {
                resolveSelectedCategoryId(categories, intent.categoryId, intent.categoryName)
            } else {
                intent.categoryId
            }
            state.copy(
                status = state.status.copy(
                    categoriesState = SetCategoryCategoriesState.Loading,
                    selectedCategoryId = selected,
                    saveError = null,
                ),
            ) to null
        }

        is SetCategoryIntent.LoadSucceeded -> state.copy(
            status = state.status.copy(
                categoriesState = SetCategoryCategoriesState.Ready(intent.categories),
                selectedCategoryId = intent.selectedCategoryId,
                saving = false,
            ),
        ) to null

        is SetCategoryIntent.LoadFailed -> state.copy(
            status = state.status.copy(
                categoriesState = SetCategoryCategoriesState.Error(intent.error),
            ),
        ) to null

        is SetCategoryIntent.CategoryToggled -> state.copy(
            status = state.status.copy(
                selectedCategoryId = if (state.status.selectedCategoryId == intent.categoryId) {
                    null
                } else {
                    intent.categoryId
                },
                saveError = null,
            ),
        ) to null

        SetCategoryIntent.SaveClicked -> state.copy(
            status = state.status.copy(saving = true, saveError = null),
        ) to null

        SetCategoryIntent.SaveSucceeded -> {
            val categories = (state.status.categoriesState as? SetCategoryCategoriesState.Ready)
                ?.categories
            val categoryName = categories
                ?.find { it.id == state.status.selectedCategoryId }
                ?.name
            state.copy(status = state.status.copy(saving = false)) to SetCategoryEffect.Saved(
                wordId = state.wordId,
                categoryId = state.status.selectedCategoryId,
                categoryName = categoryName,
            )
        }

        is SetCategoryIntent.SaveFailed -> state.copy(
            status = state.status.copy(
                saving = false,
                saveError = intent.error,
            ),
        ) to null

        SetCategoryIntent.CancelClicked -> state to SetCategoryEffect.Dismiss
    }
}