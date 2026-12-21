package com.example.wordpracticeapp.presentation.editcategories.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.editcategories.DeleteUserCategoryParams
import com.example.wordpracticeapp.domain.editcategories.DeleteUserCategoryUseCaseImpl
import com.example.wordpracticeapp.domain.editcategories.LoadEditCategoriesUseCaseImpl
import com.example.wordpracticeapp.domain.editcategories.UpdateCategoryNameParams
import com.example.wordpracticeapp.domain.editcategories.UpdateCategoryNameUseCaseImpl
import com.example.wordpracticeapp.domain.editcategories.toCreateCategoryError
import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError
import com.example.wordpracticeapp.domain.library.NotifyUserWordsChangedUseCaseImpl
import com.example.wordpracticeapp.domain.words.toWordsLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordActionErrorVisibleDuration
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class EditCategoriesViewModel(
    private val loadEditCategories: LoadEditCategoriesUseCaseImpl,
    private val deleteUserCategory: DeleteUserCategoryUseCaseImpl,
    private val updateCategoryName: UpdateCategoryNameUseCaseImpl,
    private val notifyUserWordsChanged: NotifyUserWordsChangedUseCaseImpl,
    reducer: EditCategoriesReducer,
) : BaseViewModel<EditCategoriesIntent, EditCategoriesState, EditCategoriesEffect>(
    initialState = EditCategoriesState(),
    reducer = reducer,
) {
    private var actionErrorDismissJob: Job? = null

    override fun sendIntent(event: EditCategoriesIntent) {
        when (event) {
            is EditCategoriesIntent.DeleteCategoryClicked -> {
                // Reducer no-ops if already deleting or edit sheet open; use before/after.
                val before = (state.value.status as? EditCategoriesStatus.Ready)?.content?.deletingCategoryIds.orEmpty()
                super.sendIntent(event)
                val after = (state.value.status as? EditCategoriesStatus.Ready)?.content?.deletingCategoryIds.orEmpty()
                if (event.categoryId in after && event.categoryId !in before) {
                    cancelActionErrorDismiss()
                    deleteCategory(event.categoryId)
                }
            }

            EditCategoriesIntent.EditCategorySaveClicked -> {
                // Reducer handles empty-draft / saving-guard as no-ops; use before/after on saving flag.
                val beforeSaving = (state.value.status as? EditCategoriesStatus.Ready)?.content?.editCategorySaving == true
                super.sendIntent(event)
                val afterContent = (state.value.status as? EditCategoriesStatus.Ready)?.content
                if (!beforeSaving && afterContent?.editCategorySaving == true) {
                    val categoryId = afterContent.editCategoryId ?: return
                    saveCategoryName(categoryId, afterContent.editCategoryDraft.trim())
                }
            }

            else -> {
                super.sendIntent(event)
                when (event) {
                    EditCategoriesIntent.Opened -> loadCategories()

                    is EditCategoriesIntent.CategoryCreatedFromSheet -> loadCategories()

                    is EditCategoriesIntent.DeleteCategoryFailed -> scheduleActionErrorDismiss()

                    else -> Unit
                }
            }
        }
    }

    private fun loadCategories() {
        viewModelScope.launch {
            runCatching { loadEditCategories(Unit).first() }
                .onSuccess { categories -> sendIntent(EditCategoriesIntent.LoadSucceeded(categories)) }
                .onFailure { throwable -> sendIntent(EditCategoriesIntent.LoadFailed(throwable.toWordsLoadError())) }
        }
    }

    private fun deleteCategory(categoryId: String) {
        viewModelScope.launch {
            runCatching {
                deleteUserCategory(DeleteUserCategoryParams(categoryId = categoryId)).first()
            }.onSuccess {
                notifyUserWordsChanged(Unit).first()
                runCatching { loadEditCategories(Unit).first() }
                    .onSuccess { categories -> sendIntent(EditCategoriesIntent.LoadSucceeded(categories)) }
                    .onFailure { sendIntent(EditCategoriesIntent.DeleteCategoryFailed(categoryId)) }
            }.onFailure {
                sendIntent(EditCategoriesIntent.DeleteCategoryFailed(categoryId))
            }
        }
    }

    private fun saveCategoryName(categoryId: String, name: String) {
        viewModelScope.launch {
            runCatching {
                updateCategoryName(
                    UpdateCategoryNameParams(categoryId = categoryId, name = name),
                ).first()
            }.onSuccess { updated ->
                notifyUserWordsChanged(Unit).first()
                sendIntent(EditCategoriesIntent.EditCategorySaveSucceeded(updated))
            }.onFailure { throwable ->
                val duplicate = throwable.toCreateCategoryError() is CreateCategoryError.DuplicateName
                sendIntent(EditCategoriesIntent.EditCategorySaveFailed(duplicate = duplicate))
            }
        }
    }

    private fun scheduleActionErrorDismiss() {
        actionErrorDismissJob?.cancel()
        actionErrorDismissJob = viewModelScope.launch {
            delay(WordActionErrorVisibleDuration)
            sendIntent(EditCategoriesIntent.ActionErrorDismissed)
        }
    }

    private fun cancelActionErrorDismiss() {
        actionErrorDismissJob?.cancel()
        actionErrorDismissJob = null
    }
}
