package com.example.wordpracticeapp.presentation.addcategory.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.editcategories.CreateUserCategoryParams
import com.example.wordpracticeapp.domain.editcategories.CreateUserCategoryUseCaseImpl
import com.example.wordpracticeapp.domain.editcategories.toCreateCategoryError
import com.example.wordpracticeapp.domain.library.NotifyUserWordsChangedUseCaseImpl
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class AddCategoryViewModel(
    private val createUserCategory: CreateUserCategoryUseCaseImpl,
    private val notifyUserWordsChanged: NotifyUserWordsChangedUseCaseImpl,
    reducer: AddCategoryReducer,
) : BaseViewModel<AddCategoryIntent, AddCategoryState, AddCategoryEffect>(
    initialState = AddCategoryState(),
    reducer = reducer,
) {
    override fun sendIntent(event: AddCategoryIntent) {
        super.sendIntent(event)
        when (event) {
            AddCategoryIntent.Opened -> sendIntent(AddCategoryIntent.Ready)
            AddCategoryIntent.SaveClicked -> saveIfSubmitting()
            else -> Unit
        }
    }

    private fun saveIfSubmitting() {
        val form = state.value.status as? AddCategoryStatus.Form ?: return
        if (!form.saving) return
        val name = form.nameInput.trim()
        viewModelScope.launch {
            runCatching {
                createUserCategory(CreateUserCategoryParams(name = name)).first()
            }.onSuccess { category ->
                notifyUserWordsChanged(Unit).first()
                sendIntent(AddCategoryIntent.SaveSucceeded(category))
            }.onFailure { throwable ->
                sendIntent(AddCategoryIntent.SaveFailed(throwable.toCreateCategoryError()))
            }
        }
    }
}