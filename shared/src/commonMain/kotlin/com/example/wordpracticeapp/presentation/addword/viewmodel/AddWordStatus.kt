package com.example.wordpracticeapp.presentation.addword.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.domain.addword.CreateWordError
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.presentation.addcategory.AddCategorySheetState

@Immutable
data class AddWordState(
    val status: AddWordStatus = AddWordStatus.Loading,
) : Reducer.State

@Immutable
sealed interface AddWordStatus {
    data object Loading : AddWordStatus

    data class Ready(val content: AddWordReadyContent) : AddWordStatus

    data class Error(val error: WordsLoadError) : AddWordStatus
}

@Immutable
sealed interface MissingTranslationPromptState {
    data object Hidden : MissingTranslationPromptState

    data object Visible : MissingTranslationPromptState
}

@Immutable
sealed interface TranslationPreviewState {
    data object Idle : TranslationPreviewState

    data object Loading : TranslationPreviewState

    data class Resolved(
        val forTerm: String,
        val translation: String,
        val poolWordId: String?,
    ) : TranslationPreviewState

    data class Missing(val forTerm: String) : TranslationPreviewState
}

@Immutable
enum class TranslationFieldPlaceholder {
    Default,
    Loading,
    NotFound,
}

@Immutable
data class TranslationFieldModel(
    val value: String,
    val placeholder: TranslationFieldPlaceholder,
)

@Immutable
data class AddWordReadyContent(
    val term: String = "",
    val categories: List<AddWordCategoryOption> = emptyList(),
    val selectedCategoryId: String? = null,
    val translationPreview: TranslationPreviewState = TranslationPreviewState.Idle,
    val saving: Boolean = false,
    val pendingSave: PendingSave? = null,
    val saveError: CreateWordError? = null,
    val addCategorySheet: AddCategorySheetState = AddCategorySheetState.Hidden,
    val missingTranslationPrompt: MissingTranslationPromptState = MissingTranslationPromptState.Hidden,
) {
    val translationField: TranslationFieldModel
        get() = translationFieldFor(term = term, preview = translationPreview)

    val saveEnabled: Boolean
        get() = saveEnabledFor(term = term, saving = saving, preview = translationPreview)
}

@Immutable
data class AddWordCategoryOption(
    val id: String,
    val name: String,
)