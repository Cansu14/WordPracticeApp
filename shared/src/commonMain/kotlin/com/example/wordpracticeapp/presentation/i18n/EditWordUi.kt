package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.setcategory.SetCategoryLoadError
import com.example.wordpracticeapp.domain.setnote.SetNoteError
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordSaveError

fun UiStrings.editWordLoadErrorMessage(error: SetCategoryLoadError): String = when (error) {
    SetCategoryLoadError.Network -> editWordLoadErrorNetwork
    is SetCategoryLoadError.Unknown -> editWordLoadErrorUnknown
}

fun UiStrings.editWordSaveErrorMessage(error: EditWordSaveError): String = when (error) {
    is EditWordSaveError.Categories -> when (error.error) {
        SetCategoryLoadError.Network -> editWordSaveErrorNetwork
        is SetCategoryLoadError.Unknown -> editWordSaveErrorUnknown
    }
    is EditWordSaveError.Note -> when (error.error) {
        SetNoteError.TooLong -> setNoteErrorTooLong
        SetNoteError.Network -> editWordSaveErrorNetwork
        is SetNoteError.Unknown -> editWordSaveErrorUnknown
    }
}
