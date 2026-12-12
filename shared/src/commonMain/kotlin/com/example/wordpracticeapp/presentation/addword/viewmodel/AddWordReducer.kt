package com.example.wordpracticeapp.presentation.addword.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError
import com.example.wordpracticeapp.domain.setcategory.UserCategory
import com.example.wordpracticeapp.presentation.addcategory.AddCategorySheetState

class AddWordReducer : Reducer<AddWordIntent, AddWordState, AddWordEffect> {
    override fun reduce(
        state: AddWordState,
        intent: AddWordIntent,
    ): Pair<AddWordState, AddWordEffect?> = when (intent) {
        AddWordIntent.Opened,
        AddWordIntent.RetryClicked,
        -> state.copy(status = AddWordStatus.Loading) to null

        is AddWordIntent.CategoriesLoadSucceeded -> {
            val previous = state.status as? AddWordStatus.Ready
            state.copy(
                status = AddWordStatus.Ready(
                    AddWordReadyContent(
                        term = previous?.content?.term.orEmpty(),
                        categories = intent.categories.toOptions(),
                        selectedCategoryId = previous?.content?.selectedCategoryId,
                        saving = false,
                        saveError = null,
                        addCategorySheet = previous?.content?.addCategorySheet ?: AddCategorySheetState.Hidden,
                        missingTranslationPrompt = MissingTranslationPromptState.Hidden,
                        translationPreview = TranslationPreviewState.Idle,
                    ),
                ),
            ) to null
        }

        is AddWordIntent.CategoriesLoadFailed -> state.copy(
            status = AddWordStatus.Error(intent.error),
        ) to null

        AddWordIntent.BackClicked -> state to AddWordEffect.NavigateBack

        is AddWordIntent.TermChanged -> updateReady(state) { content ->
            val trimmed = intent.value.trim()
            content.copy(
                term = intent.value,
                saveError = null,
                pendingSave = null,
                saving = false,
                translationPreview = if (trimmed.isEmpty()) {
                    TranslationPreviewState.Idle
                } else {
                    TranslationPreviewState.Loading
                },
            )
        } to null

        is AddWordIntent.TranslationPreviewLoading -> updateReady(state) { content ->
            if (content.term.trim() != intent.forTerm.trim()) content else content.copy(
                translationPreview = TranslationPreviewState.Loading,
            )
        } to null

        is AddWordIntent.TranslationPreviewResolved -> updateReady(state) { content ->
            if (!content.term.trim().equals(intent.forTerm.trim(), ignoreCase = true)) content else {
                content.copy(
                    translationPreview = TranslationPreviewState.Resolved(
                        forTerm = intent.forTerm.trim(),
                        translation = intent.translation,
                        poolWordId = intent.poolWordId,
                    ),
                )
            }
        } to null

        is AddWordIntent.TranslationPreviewMissing -> updateReady(state) { content ->
            if (!content.term.trim().equals(intent.forTerm.trim(), ignoreCase = true)) content else {
                content.copy(
                    translationPreview = TranslationPreviewState.Missing(forTerm = intent.forTerm.trim()),
                )
            }
        } to null

        AddWordIntent.TranslationPreviewIdle -> updateReady(state) { content ->
            content.copy(translationPreview = TranslationPreviewState.Idle)
        } to null

        is AddWordIntent.CategoryToggled -> updateReady(state) { content ->
            content.copy(
                selectedCategoryId = if (content.selectedCategoryId == intent.categoryId) {
                    null
                } else {
                    intent.categoryId
                },
                saveError = null,
            )
        } to null

        AddWordIntent.SaveClicked -> updateReady(state) { content ->
            applySaveClickOutcome(content, outcomeForSaveClicked(content))
        } to null

        AddWordIntent.SaveResolveMissing -> updateReady(state) { content ->
            content.copy(
                saving = false,
                pendingSave = null,
                missingTranslationPrompt = MissingTranslationPromptState.Visible,
            )
        } to null

        AddWordIntent.SaveWithoutTranslationDismissed -> updateReady(state) { content ->
            content.copy(missingTranslationPrompt = MissingTranslationPromptState.Hidden)
        } to null

        AddWordIntent.SaveWithoutTranslationConfirmed -> updateReady(state) { content ->
            applySaveClickOutcome(content, outcomeForSaveWithoutTranslation(content))
        } to null

        AddWordIntent.SaveSucceeded -> state to AddWordEffect.NavigateBack

        is AddWordIntent.SaveFailed -> updateReady(state) { content ->
            content.copy(saving = false, pendingSave = null, saveError = intent.error)
        } to null

        AddWordIntent.AddCategoryClicked -> updateReady(state) { content ->
            content.copy(addCategorySheet = AddCategorySheetState.Visible(nameInput = ""))
        } to null

        AddWordIntent.AddCategorySheetDismissed -> updateReady(state) { content ->
            val sheet = content.addCategorySheet as? AddCategorySheetState.Visible ?: return@updateReady content
            if (sheet.saving) content else content.copy(addCategorySheet = AddCategorySheetState.Hidden)
        } to null

        is AddWordIntent.AddCategoryNameChanged -> updateReady(state) { content ->
            val sheet = content.addCategorySheet as? AddCategorySheetState.Visible ?: return@updateReady content
            content.copy(
                addCategorySheet = sheet.copy(
                    nameInput = intent.name,
                    saveError = null,
                ),
            )
        } to null

        AddWordIntent.AddCategorySaveClicked -> updateReady(state) { content ->
            val sheet = content.addCategorySheet as? AddCategorySheetState.Visible ?: return@updateReady content
            if (sheet.saving) return@updateReady content
            val trimmed = sheet.nameInput.trim()
            if (trimmed.isEmpty()) {
                return@updateReady content.copy(
                    addCategorySheet = sheet.copy(
                        saving = false,
                        saveError = CreateCategoryError.EmptyName,
                    ),
                )
            }
            content.copy(
                addCategorySheet = sheet.copy(saving = true, saveError = null),
            )
        } to null

        is AddWordIntent.AddCategorySaveFailed -> updateReady(state) { content ->
            val sheet = content.addCategorySheet as? AddCategorySheetState.Visible ?: return@updateReady content
            content.copy(
                addCategorySheet = sheet.copy(saving = false, saveError = intent.error),
            )
        } to null

        is AddWordIntent.AddCategorySaveSucceeded -> updateReady(state) { content ->
            content.copy(
                categories = intent.categories.toOptions(),
                selectedCategoryId = intent.newCategoryId,
                addCategorySheet = AddCategorySheetState.Hidden,
            )
        } to null
    }

    private fun updateReady(
        state: AddWordState,
        transform: (AddWordReadyContent) -> AddWordReadyContent,
    ): AddWordState {
        val ready = state.status as? AddWordStatus.Ready ?: return state
        return state.copy(status = AddWordStatus.Ready(transform(ready.content)))
    }

    private fun List<UserCategory>.toOptions(): List<AddWordCategoryOption> = map {
        AddWordCategoryOption(id = it.id, name = it.name)
    }

    private fun applySaveClickOutcome(
        content: AddWordReadyContent,
        outcome: SaveClickOutcome,
    ): AddWordReadyContent = when (outcome) {
        SaveClickOutcome.NoOp -> content

        is SaveClickOutcome.ValidationError -> content.copy(
            saving = false,
            pendingSave = null,
            saveError = outcome.error,
            missingTranslationPrompt = MissingTranslationPromptState.Hidden,
        )

        SaveClickOutcome.ShowMissingTranslationPrompt -> content.copy(
            saving = false,
            pendingSave = null,
            saveError = null,
            missingTranslationPrompt = MissingTranslationPromptState.Visible,
        )

        is SaveClickOutcome.StartSave -> content.copy(
            saving = true,
            pendingSave = outcome.pending,
            saveError = null,
            missingTranslationPrompt = MissingTranslationPromptState.Hidden,
        )
    }
}