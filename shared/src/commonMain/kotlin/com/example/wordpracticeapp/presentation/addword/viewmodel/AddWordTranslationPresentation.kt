package com.example.wordpracticeapp.presentation.addword.viewmodel

fun translationFieldFor(
    term: String,
    preview: TranslationPreviewState,
): TranslationFieldModel {
    val trimmed = term.trim()
    if (trimmed.isEmpty()) {
        return TranslationFieldModel(value = "", placeholder = TranslationFieldPlaceholder.Default)
    }
    return when (preview) {
        TranslationPreviewState.Idle,
        TranslationPreviewState.Loading,
        -> TranslationFieldModel(value = "", placeholder = TranslationFieldPlaceholder.Loading)

        is TranslationPreviewState.Resolved -> {
            if (preview.forTerm.equals(trimmed, ignoreCase = true)) {
                TranslationFieldModel(
                    value = preview.translation,
                    placeholder = TranslationFieldPlaceholder.Default,
                )
            } else {
                TranslationFieldModel(value = "", placeholder = TranslationFieldPlaceholder.Loading)
            }
        }

        is TranslationPreviewState.Missing -> {
            if (preview.forTerm.equals(trimmed, ignoreCase = true)) {
                TranslationFieldModel(value = "", placeholder = TranslationFieldPlaceholder.NotFound)
            } else {
                TranslationFieldModel(value = "", placeholder = TranslationFieldPlaceholder.Loading)
            }
        }
    }
}

fun saveEnabledFor(
    term: String,
    saving: Boolean,
    preview: TranslationPreviewState,
): Boolean = term.trim().isNotEmpty() && !saving && preview !is TranslationPreviewState.Loading