package com.example.wordpracticeapp.presentation.addword.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.wordpracticeapp.common.base.BaseViewModel
import com.example.wordpracticeapp.common.network.isLikelyNetworkError
import com.example.wordpracticeapp.domain.addword.CreateWordError
import com.example.wordpracticeapp.domain.addword.CreateUserWordParams
import com.example.wordpracticeapp.domain.addword.CreateUserWordUseCaseImpl
import com.example.wordpracticeapp.domain.addword.ResolveWordTranslationParams
import com.example.wordpracticeapp.domain.addword.ResolveWordTranslationUseCaseImpl
import com.example.wordpracticeapp.domain.addword.WordTranslationResolveResult
import com.example.wordpracticeapp.domain.addword.toCreateWordError
import com.example.wordpracticeapp.domain.editcategories.CreateUserCategoryParams
import com.example.wordpracticeapp.domain.editcategories.CreateUserCategoryUseCaseImpl
import com.example.wordpracticeapp.domain.editcategories.toCreateCategoryError
import com.example.wordpracticeapp.domain.library.NotifyUserWordsChangedUseCaseImpl
import com.example.wordpracticeapp.domain.setcategory.ListUserCategoriesUseCaseImpl
import com.example.wordpracticeapp.domain.words.toWordsLoadError
import com.example.wordpracticeapp.presentation.addcategory.AddCategorySheetState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class AddWordViewModel(
    private val listUserCategories: ListUserCategoriesUseCaseImpl,
    private val createUserCategory: CreateUserCategoryUseCaseImpl,
    private val resolveWordTranslation: ResolveWordTranslationUseCaseImpl,
    private val createUserWord: CreateUserWordUseCaseImpl,
    private val notifyUserWordsChanged: NotifyUserWordsChangedUseCaseImpl,
    reducer: AddWordReducer,
) : BaseViewModel<AddWordIntent, AddWordState, AddWordEffect>(
    initialState = AddWordState(),
    reducer = reducer,
) {
    private var translationPreviewJob: Job? = null

    override fun sendIntent(event: AddWordIntent) {
        super.sendIntent(event)
        when (event) {
            AddWordIntent.Opened -> loadCategories()

            is AddWordIntent.TermChanged -> scheduleTranslationPreview()

            AddWordIntent.SaveClicked,
            AddWordIntent.SaveWithoutTranslationConfirmed,
            -> executePendingSave()

            AddWordIntent.AddCategorySaveClicked -> createCategoryIfSubmitting()

            else -> Unit
        }
    }

    private fun executePendingSave() {
        val ready = state.value.status as? AddWordStatus.Ready ?: return
        when (val pending = ready.content.pendingSave) {
            null -> Unit

            is PendingSave.WithTranslation -> {
                val poolId = pending.poolWordId
                if (poolId != null) {
                    persistUserWord(
                        term = pending.term,
                        translation = pending.translation,
                        sourcePoolWordId = poolId,
                        categoryId = pending.categoryId,
                    )
                } else {
                    persistResolvedTranslation(
                        term = pending.term,
                        fallbackTranslation = pending.translation,
                        categoryId = pending.categoryId,
                    )
                }
            }

            is PendingSave.WithoutTranslation -> persistUserWord(
                term = pending.term,
                translation = null,
                sourcePoolWordId = null,
                categoryId = pending.categoryId,
            )

            is PendingSave.ResolveFirst -> resolveThenPersist(
                term = pending.term,
                categoryId = pending.categoryId,
            )
        }
    }

    private fun scheduleTranslationPreview() {
        translationPreviewJob?.cancel()
        translationPreviewJob = viewModelScope.launch {
            val ready = state.value.status as? AddWordStatus.Ready ?: return@launch
            val term = ready.content.term.trim()
            if (term.isEmpty()) {
                sendIntent(AddWordIntent.TranslationPreviewIdle)
                return@launch
            }
            delay(TRANSLATION_PREVIEW_DEBOUNCE_MS)
            val latest = state.value.status as? AddWordStatus.Ready ?: return@launch
            val latestTerm = latest.content.term.trim()
            if (latestTerm.isEmpty() || !latestTerm.equals(term, ignoreCase = true)) return@launch

            sendIntent(AddWordIntent.TranslationPreviewLoading(latestTerm))
            runCatching {
                resolveWordTranslation(
                    ResolveWordTranslationParams(term = latestTerm, persist = false),
                ).first()
            }
                .onSuccess { result ->
                    when (result) {
                        is WordTranslationResolveResult.Resolved -> {
                            sendIntent(
                                AddWordIntent.TranslationPreviewResolved(
                                    forTerm = latestTerm,
                                    translation = result.translation,
                                    poolWordId = result.poolWordId,
                                ),
                            )
                        }

                        WordTranslationResolveResult.Missing -> {
                            sendIntent(AddWordIntent.TranslationPreviewMissing(latestTerm))
                        }
                    }
                }
                .onFailure {
                    sendIntent(AddWordIntent.TranslationPreviewMissing(latestTerm))
                }
        }
    }

    private fun resolveThenPersist(term: String, categoryId: String?) {
        viewModelScope.launch {
            runCatching {
                resolveWordTranslation(
                    ResolveWordTranslationParams(term = term, persist = true),
                ).first()
            }
                .onSuccess { result ->
                    when (result) {
                        is WordTranslationResolveResult.Resolved -> {
                            persistUserWord(
                                term = term,
                                translation = result.translation,
                                sourcePoolWordId = result.poolWordId,
                                categoryId = categoryId,
                            )
                        }

                        WordTranslationResolveResult.Missing -> {
                            sendIntent(AddWordIntent.SaveResolveMissing)
                        }
                    }
                }
                .onFailure { throwable ->
                    val error = when {
                        throwable.isLikelyNetworkError() -> CreateWordError.Network
                        else -> CreateWordError.ResolveFailed
                    }
                    sendIntent(AddWordIntent.SaveFailed(error))
                }
        }
    }

    private fun persistResolvedTranslation(
        term: String,
        fallbackTranslation: String,
        categoryId: String?,
    ) {
        viewModelScope.launch {
            runCatching {
                resolveWordTranslation(
                    ResolveWordTranslationParams(term = term, persist = true),
                ).first()
            }
                .onSuccess { result ->
                    when (result) {
                        is WordTranslationResolveResult.Resolved -> {
                            persistUserWord(
                                term = term,
                                translation = result.translation,
                                sourcePoolWordId = result.poolWordId,
                                categoryId = categoryId,
                            )
                        }

                        WordTranslationResolveResult.Missing -> {
                            persistUserWord(
                                term = term,
                                translation = fallbackTranslation,
                                sourcePoolWordId = null,
                                categoryId = categoryId,
                            )
                        }
                    }
                }
                .onFailure { throwable ->
                    val error = when {
                        throwable.isLikelyNetworkError() -> CreateWordError.Network
                        else -> CreateWordError.ResolveFailed
                    }
                    sendIntent(AddWordIntent.SaveFailed(error))
                }
        }
    }

    private fun persistUserWord(
        term: String,
        translation: String?,
        sourcePoolWordId: String?,
        categoryId: String?,
    ) {
        viewModelScope.launch {
            runCatching {
                createUserWord(
                    CreateUserWordParams(
                        term = term,
                        translation = translation,
                        categoryId = categoryId,
                        sourcePoolWordId = sourcePoolWordId,
                    ),
                ).first()
            }.onSuccess {
                notifyUserWordsChanged(Unit).first()
                sendIntent(AddWordIntent.SaveSucceeded)
            }.onFailure { throwable ->
                sendIntent(AddWordIntent.SaveFailed(throwable.toCreateWordError()))
            }
        }
    }

    private fun loadCategories() {
        viewModelScope.launch {
            runCatching { listUserCategories(Unit).first() }
                .onSuccess { categories -> sendIntent(AddWordIntent.CategoriesLoadSucceeded(categories)) }
                .onFailure { throwable -> sendIntent(AddWordIntent.CategoriesLoadFailed(throwable.toWordsLoadError())) }
        }
    }

    private fun createCategoryIfSubmitting() {
        val ready = state.value.status as? AddWordStatus.Ready ?: return
        val sheet = ready.content.addCategorySheet as? AddCategorySheetState.Visible ?: return
        if (!sheet.saving) return
        val name = sheet.nameInput.trim()
        viewModelScope.launch {
            runCatching {
                createUserCategory(CreateUserCategoryParams(name = name)).first()
            }.onSuccess { created ->
                notifyUserWordsChanged(Unit).first()
                runCatching { listUserCategories(Unit).first() }
                    .onSuccess { categories ->
                        sendIntent(
                            AddWordIntent.AddCategorySaveSucceeded(
                                categories = categories,
                                newCategoryId = created.id,
                            ),
                        )
                    }
                    .onFailure { error ->
                        sendIntent(AddWordIntent.AddCategorySaveFailed(error.toCreateCategoryError()))
                    }
            }.onFailure { throwable ->
                sendIntent(AddWordIntent.AddCategorySaveFailed(throwable.toCreateCategoryError()))
            }
        }
    }

    companion object {
        /** Wait until typing pauses before looking up translation (no DB write). */
        private const val TRANSLATION_PREVIEW_DEBOUNCE_MS = 650L
    }
}
