package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.addword.CreateWordError
import com.example.wordpracticeapp.presentation.addword.viewmodel.TranslationFieldPlaceholder

fun UiStrings.addWordTranslationFieldPlaceholder(
    placeholder: TranslationFieldPlaceholder,
): String = when (placeholder) {
    TranslationFieldPlaceholder.Default -> addWordTranslationPlaceholder
    TranslationFieldPlaceholder.Loading -> addWordTranslationLoadingPlaceholder
    TranslationFieldPlaceholder.NotFound -> addWordTranslationNotFoundPlaceholder
}

fun UiStrings.addWordSaveErrorMessage(error: CreateWordError): String = when (error) {
    CreateWordError.EmptyTerm -> addWordSaveErrorEmptyTerm
    CreateWordError.Network -> addWordSaveErrorNetwork
    CreateWordError.ResolveFailed -> addWordSaveErrorResolveFailed
    CreateWordError.AlreadyInLibrary -> addWordSaveErrorAlreadyInLibrary
    is CreateWordError.Unknown -> addWordSaveErrorUnknown
}