package com.example.wordpracticeapp.presentation.setcategory.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.setcategory.ListUserCategoriesUseCaseImpl
import com.example.wordpracticeapp.domain.setcategory.UpdateWordCategoryParams
import com.example.wordpracticeapp.domain.setcategory.UpdateWordCategoryUseCaseImpl
import com.example.wordpracticeapp.domain.setcategory.toSetCategoryLoadError
import com.example.wordpracticeapp.domain.library.NotifyUserWordsChangedUseCaseImpl
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class SetCategoryViewModel(
    launch: SetCategoryLaunch,
    private val listCategories: ListUserCategoriesUseCaseImpl,
    private val updateWordCategory: UpdateWordCategoryUseCaseImpl,
    private val notifyUserWordsChanged: NotifyUserWordsChangedUseCaseImpl,
    reducer: SetCategoryReducer,
) : BaseViewModel<SetCategoryIntent, SetCategoryState, SetCategoryEffect>(
    initialState = SetCategoryState(
        wordId = launch.wordId,
        term = launch.term,
        translation = launch.translation,
        status = SetCategoryStatus(
            selectedCategoryId = launch.categoryId,
            saving = false,
            categoriesState = SetCategoryCategoriesState.Loading,
        ),
    ),
    reducer = reducer,
) {
    override fun sendIntent(event: SetCategoryIntent) {
        super.sendIntent(event)
        when (event) {
            is SetCategoryIntent.Opened -> load(event.categoryId, event.categoryName)
            SetCategoryIntent.SaveClicked -> save()
            else -> Unit
        }
    }

    private fun load(categoryId: String?, categoryName: String?) {
        viewModelScope.launch {
            runCatching { listCategories(Unit).first() }
                .onSuccess { categories ->
                    val chips = categories.map { SetCategoryChipModel(it.id, it.name) }
                    sendIntent(
                        SetCategoryIntent.LoadSucceeded(
                            categories = chips,
                            selectedCategoryId = resolveSelectedCategoryId(
                                categories = chips,
                                categoryId = categoryId,
                                categoryName = categoryName,
                            ),
                        ),
                    )
                }
                .onFailure { throwable ->
                    sendIntent(SetCategoryIntent.LoadFailed(throwable.toSetCategoryLoadError()))
                }
        }
    }

    private fun save() {
        viewModelScope.launch {
            runCatching {
                updateWordCategory(
                    UpdateWordCategoryParams(
                        wordId = state.value.wordId,
                        categoryId = state.value.status.selectedCategoryId,
                    ),
                ).first()
            }.onSuccess {
                notifyUserWordsChanged(Unit).first()
                sendIntent(SetCategoryIntent.SaveSucceeded)
            }.onFailure { throwable ->
                sendIntent(SetCategoryIntent.SaveFailed(throwable.toSetCategoryLoadError()))
            }
        }
    }
}