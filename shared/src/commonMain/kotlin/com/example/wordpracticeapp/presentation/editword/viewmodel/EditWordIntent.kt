package com.example.wordpracticeapp.presentation.editword.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.setcategory.SetCategoryLoadError
import com.example.wordpracticeapp.domain.setnote.SetNoteError

@Immutable
sealed class EditWordIntent : Reducer.Intent {
    data class Opened(
        val categoryId: String?,
        val categoryName: String?,
        val note: String?,
    ) : EditWordIntent()

    data class CategoryToggled(val categoryId: String) : EditWordIntent()

    data class NoteChanged(val note: String) : EditWordIntent()

    data object SaveClicked : EditWordIntent()

    data object CancelClicked : EditWordIntent()

    data class LoadSucceeded(
        val categories: List<EditWordCategoryChip>,
        // Raw launch values forwarded from load(); resolution is performed in the reducer.
        val categoryId: String?,
        val categoryName: String?,
    ) : EditWordIntent()

    data class LoadFailed(val error: SetCategoryLoadError) : EditWordIntent()

    data object SaveSucceeded : EditWordIntent()

    data class SaveFailed(val error: EditWordSaveError) : EditWordIntent()
}

@Immutable
sealed interface EditWordSaveError {
    data class Categories(val error: SetCategoryLoadError) : EditWordSaveError

    data class Note(val error: SetNoteError) : EditWordSaveError
}
