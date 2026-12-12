package com.example.wordpracticeapp.presentation.addword.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.addword.CreateWordError

@Immutable
sealed interface PendingSave {
    data class WithTranslation(
        val term: String,
        val translation: String,
        val poolWordId: String?,
        val categoryId: String?,
    ) : PendingSave

    data class ResolveFirst(
        val term: String,
        val categoryId: String?,
    ) : PendingSave

    data class WithoutTranslation(
        val term: String,
        val categoryId: String?,
    ) : PendingSave
}

sealed interface SaveClickOutcome {
    data object NoOp : SaveClickOutcome

    data class ValidationError(val error: CreateWordError) : SaveClickOutcome

    data object ShowMissingTranslationPrompt : SaveClickOutcome

    data class StartSave(val pending: PendingSave) : SaveClickOutcome
}

fun outcomeForSaveClicked(content: AddWordReadyContent): SaveClickOutcome {
    if (content.saving) return SaveClickOutcome.NoOp

    val term = content.term.trim()
    val categoryId = content.selectedCategoryId

    if (term.isEmpty()) {
        return SaveClickOutcome.ValidationError(CreateWordError.EmptyTerm)
    }

    when (val preview = content.translationPreview) {
        TranslationPreviewState.Loading -> return SaveClickOutcome.NoOp

        is TranslationPreviewState.Resolved -> {
            if (preview.forTerm.equals(term, ignoreCase = true)) {
                return SaveClickOutcome.StartSave(
                    PendingSave.WithTranslation(
                        term = term,
                        translation = preview.translation,
                        poolWordId = preview.poolWordId,
                        categoryId = categoryId,
                    ),
                )
            }
        }

        is TranslationPreviewState.Missing -> {
            if (preview.forTerm.equals(term, ignoreCase = true)) {
                return SaveClickOutcome.ShowMissingTranslationPrompt
            }
        }

        TranslationPreviewState.Idle -> Unit
    }

    return SaveClickOutcome.StartSave(
        PendingSave.ResolveFirst(term = term, categoryId = categoryId),
    )
}

fun outcomeForSaveWithoutTranslation(content: AddWordReadyContent): SaveClickOutcome {
    if (content.saving) return SaveClickOutcome.NoOp
    val term = content.term.trim()
    if (term.isEmpty()) return SaveClickOutcome.NoOp
    return SaveClickOutcome.StartSave(
        PendingSave.WithoutTranslation(term = term, categoryId = content.selectedCategoryId),
    )
}