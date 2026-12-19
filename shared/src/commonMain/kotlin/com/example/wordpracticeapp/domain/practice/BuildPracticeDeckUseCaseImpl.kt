package com.example.wordpracticeapp.domain.practice

import com.example.wordpracticeapp.common.base.BaseUseCase
import com.example.wordpracticeapp.domain.cache.CachedFetchParams
import com.example.wordpracticeapp.domain.words.GetWordsLibraryUseCaseImpl
import com.example.wordpracticeapp.domain.words.LibraryCategoryFilter
import com.example.wordpracticeapp.domain.words.LibraryWord
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlin.coroutines.CoroutineContext
import kotlin.random.Random

class BuildPracticeDeckUseCaseImpl(
    private val getWordsLibrary: GetWordsLibraryUseCaseImpl,
    coroutineContext: CoroutineContext = Dispatchers.Default,
) : BaseUseCase<PracticeSessionLaunch, PracticeDeck>(coroutineContext) {
    override fun execute(params: PracticeSessionLaunch): Flow<PracticeDeck> = flow {
        val library = getWordsLibrary(CachedFetchParams(forceRefresh = true)).first()
        val filtered = library.words.filterByCategory(params.categoryFilter)
        if (filtered.isEmpty()) {
            emit(
                PracticeDeck(
                    challengeMode = params.sessionConfig.challengeMode,
                    languageDirection = params.sessionConfig.languageDirection,
                    prompts = emptyList(),
                ),
            )
            return@flow
        }
        val shuffled = filtered.shuffled(Random.Default)
        val limited = params.sessionConfig.cardCount.toDeckLimitOrNull()
            ?.let { shuffled.take(it.coerceAtMost(shuffled.size)) }
            ?: shuffled
        val prompts = limited.map { word ->
            word.toPromptItem(params.sessionConfig.languageDirection)
        }
        val multipleChoiceItems = if (params.sessionConfig.challengeMode == PracticeChallengeMode.MultipleChoice) {
            val answerPool = filtered.map { it.answerFor(params.sessionConfig.languageDirection) }
            prompts.map { prompt ->
                PracticeMultipleChoiceItem(
                    prompt = prompt,
                    options = buildMultipleChoiceOptions(
                        correctAnswer = prompt.answerText,
                        answerPool = answerPool,
                    ),
                )
            }
        } else {
            emptyList()
        }
        emit(
            PracticeDeck(
                challengeMode = params.sessionConfig.challengeMode,
                languageDirection = params.sessionConfig.languageDirection,
                prompts = prompts,
                multipleChoiceItems = multipleChoiceItems,
            ),
        )
    }
}

private fun List<LibraryWord>.filterByCategory(filter: LibraryCategoryFilter): List<LibraryWord> =
    when (filter) {
        LibraryCategoryFilter.All -> this
        is LibraryCategoryFilter.Categories -> filter { word ->
            word.categoryId != null && word.categoryId in filter.ids
        }
    }

private fun LibraryWord.toPromptItem(direction: PracticeLanguageDirection): PracticePromptItem =
    when (direction) {
        PracticeLanguageDirection.WordToTranslation -> PracticePromptItem(
            wordId = id,
            promptText = term,
            answerText = translation,
            categoryName = categoryName,
        )
        PracticeLanguageDirection.TranslationToWord -> PracticePromptItem(
            wordId = id,
            promptText = translation,
            answerText = term,
            categoryName = categoryName,
        )
    }

private fun LibraryWord.answerFor(direction: PracticeLanguageDirection): String =
    when (direction) {
        PracticeLanguageDirection.WordToTranslation -> translation
        PracticeLanguageDirection.TranslationToWord -> term
    }

private const val MULTIPLE_CHOICE_OPTION_COUNT = 4

private fun buildMultipleChoiceOptions(
    correctAnswer: String,
    answerPool: List<String>,
): List<String> {
    val distractors = answerPool
        .asSequence()
        .map { it.trim() }
        .filter { it.isNotEmpty() && !it.equals(correctAnswer, ignoreCase = true) }
        .distinctBy { it.lowercase() }
        .shuffled(Random.Default)
        .take(MULTIPLE_CHOICE_OPTION_COUNT - 1)
        .toList()
    return (distractors + correctAnswer).shuffled(Random.Default)
}
