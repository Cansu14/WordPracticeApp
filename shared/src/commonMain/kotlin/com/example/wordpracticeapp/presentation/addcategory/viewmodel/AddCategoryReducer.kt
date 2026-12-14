package com.example.wordpracticeapp.presentation.addcategory.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError

class AddCategoryReducer : Reducer<AddCategoryIntent, AddCategoryState, AddCategoryEffect> {
    override fun reduce(
        state: AddCategoryState,
        intent: AddCategoryIntent,
    ): Pair<AddCategoryState, AddCategoryEffect?> = when (intent) {
        AddCategoryIntent.Opened -> state.copy(status = AddCategoryStatus.Loading) to null

        AddCategoryIntent.Ready -> state.copy(
            status = AddCategoryStatus.Form(
                nameInput = "",
                saving = false,
                saveError = null,
            ),
        ) to null

        is AddCategoryIntent.NameChanged -> updateForm(state) { form ->
            form.copy(nameInput = intent.name, saveError = null)
        } to null

        AddCategoryIntent.SaveClicked -> {
            val form = state.status as? AddCategoryStatus.Form ?: return state to null
            if (form.saving) return state to null
            val trimmed = form.nameInput.trim()
            if (trimmed.isEmpty()) {
                return state.copy(
                    status = form.copy(saving = false, saveError = CreateCategoryError.EmptyName),
                ) to null
            }
            state.copy(status = form.copy(saving = true, saveError = null)) to null
        }

        is AddCategoryIntent.SaveSucceeded -> {
            val form = state.status as? AddCategoryStatus.Form ?: return state to null
            state.copy(status = form.copy(saving = false)) to AddCategoryEffect.Created(intent.category)
        }

        is AddCategoryIntent.SaveFailed -> updateForm(state) { form ->
            form.copy(saving = false, saveError = intent.error)
        } to null

        AddCategoryIntent.CancelClicked -> when (state.status) {
            AddCategoryStatus.Loading -> state to AddCategoryEffect.Dismiss
            is AddCategoryStatus.Form -> {
                if (state.status.saving) return state to null
                state to AddCategoryEffect.Dismiss
            }
        }
    }

    private fun updateForm(
        state: AddCategoryState,
        transform: (AddCategoryStatus.Form) -> AddCategoryStatus.Form,
    ): AddCategoryState {
        val form = state.status as? AddCategoryStatus.Form ?: return state
        return state.copy(status = transform(form))
    }
}