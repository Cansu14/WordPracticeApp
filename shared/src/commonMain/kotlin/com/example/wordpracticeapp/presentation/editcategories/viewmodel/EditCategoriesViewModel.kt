package com.example.wordpracticeapp.presentation.editcategories.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.editcategories.DeleteUserCategoryParams
import com.example.wordpracticeapp.domain.editcategories.DeleteUserCategoryUseCaseImpl
import com.example.wordpracticeapp.domain.editcategories.LoadEditCategoriesUseCaseImpl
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
                val ready = state.value.status as? EditCategoriesStatus.Ready ?: return
                if (ready.content.deletingCategoryIds.contains(event.categoryId)) return
                cancelActionErrorDismiss()
                super.sendIntent(event)
                deleteCategory(event.categoryId)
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
