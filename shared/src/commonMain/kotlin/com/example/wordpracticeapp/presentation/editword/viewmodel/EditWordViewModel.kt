package com.example.wordpracticeapp.presentation.editword.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.domain.library.NotifyUserWordsChangedUseCaseImpl
import com.example.wordpracticeapp.domain.setcategory.ListUserCategoriesUseCaseImpl
import com.example.wordpracticeapp.domain.setcategory.UpdateWordCategoryParams
import com.example.wordpracticeapp.domain.setcategory.UpdateWordCategoryUseCaseImpl
import com.example.wordpracticeapp.domain.setcategory.toSetCategoryLoadError
import com.example.wordpracticeapp.domain.setnote.SetNoteError
import com.example.wordpracticeapp.domain.setnote.SetNoteTooLongException
import com.example.wordpracticeapp.domain.setnote.UpdateWordNoteParams
import com.example.wordpracticeapp.domain.setnote.UpdateWordNoteUseCaseImpl
import com.example.wordpracticeapp.domain.setnote.toSetNoteError
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class EditWordViewModel(
    launch: EditWordLaunch,
    private val listCategories: ListUserCategoriesUseCaseImpl,
    private val updateWordCategory: UpdateWordCategoryUseCaseImpl,
    private val updateWordNote: UpdateWordNoteUseCaseImpl,
    private val notifyUserWordsChanged: NotifyUserWordsChangedUseCaseImpl,
    reducer: EditWordReducer,
) : BaseViewModel<EditWordIntent, EditWordState, EditWordEffect>(
    initialState = EditWordState(
        wordId = launch.wordId,
        term = launch.term,
        translation = launch.translation,
        status = EditWordStatus(
            selectedCategoryId = launch.categoryId,
            noteInput = launch.note.orEmpty(),
        ),
    ),
    reducer = reducer,
) {
    override fun sendIntent(event: EditWordIntent) {
        super.sendIntent(event)
        when (event) {
            is EditWordIntent.Opened -> load(event.categoryId, event.categoryName)
            EditWordIntent.SaveClicked -> save()
            else -> Unit
        }
    }

    private fun load(categoryId: String?, categoryName: String?) {
        viewModelScope.launch {
            runCatching { listCategories(Unit).first() }
                .onSuccess { categories ->
                    // Pass raw categoryId / categoryName — the reducer resolves the selection.
                    sendIntent(
                        EditWordIntent.LoadSucceeded(
                            categories = categories.map { EditWordCategoryChip(it.id, it.name) },
                            categoryId = categoryId,
                            categoryName = categoryName,
                        ),
                    )
                }
                .onFailure { throwable ->
                    sendIntent(EditWordIntent.LoadFailed(throwable.toSetCategoryLoadError()))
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
                updateWordNote(
                    UpdateWordNoteParams(
                        wordId = state.value.wordId,
                        note = state.value.status.noteInput,
                    ),
                ).first()
                notifyUserWordsChanged(Unit).first()
            }.onSuccess {
                sendIntent(EditWordIntent.SaveSucceeded)
            }.onFailure { throwable ->
                val error = when (throwable) {
                    is SetNoteTooLongException -> EditWordSaveError.Note(SetNoteError.TooLong)
                    else -> {
                        val noteError = throwable.toSetNoteError()
                        if (noteError is SetNoteError.Network || noteError is SetNoteError.Unknown) {
                            // Prefer category mapping for generic failures from either call.
                            EditWordSaveError.Categories(throwable.toSetCategoryLoadError())
                        } else {
                            EditWordSaveError.Note(noteError)
                        }
                    }
                }
                sendIntent(EditWordIntent.SaveFailed(error))
            }
        }
    }
}
