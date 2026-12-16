package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.presentation.components.foundation.WordActionError

fun UiStrings.wordActionErrorTitle(error: WordActionError): String = when (error) {
    WordActionError.AddFailed -> wordActionErrorAddTitle
    WordActionError.RemoveFailed -> wordActionErrorRemoveTitle
    is WordActionError.DeleteFailed -> wordActionErrorDeleteTitle
    is WordActionError.DeleteCategoryFailed -> wordActionErrorDeleteCategoryTitle
    WordActionError.StartPracticeFailed -> wordActionErrorStartPracticeTitle
}

fun UiStrings.wordActionErrorMessage(error: WordActionError): String = when (error) {
    WordActionError.AddFailed -> wordActionErrorAddMessage
    WordActionError.RemoveFailed -> wordActionErrorRemoveMessage
    is WordActionError.DeleteFailed -> wordActionErrorDeleteMessage
    is WordActionError.DeleteCategoryFailed -> wordActionErrorDeleteCategoryMessage
    WordActionError.StartPracticeFailed -> wordActionErrorStartPracticeMessage
}
