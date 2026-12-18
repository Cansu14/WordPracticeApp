package com.example.wordpracticeapp.presentation.practicewriting.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeDeck
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeAnswerOutcome
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError
import com.example.wordpracticeapp.presentation.practice.gameplay.answersMatch

class PracticeWritingReducer :
    Reducer<PracticeWritingIntent, PracticeWritingState, PracticeWritingEffect> {
    override fun reduce(
        state: PracticeWritingState,
        intent: PracticeWritingIntent,
    ): Pair<PracticeWritingState, PracticeWritingEffect?> = when (intent) {
        PracticeWritingIntent.Opened ->
            state.copy(status = PracticeWritingStatus.Loading) to null

        is PracticeWritingIntent.DeckLoadSucceeded ->
            deckReady(intent.deck) to null

        is PracticeWritingIntent.DeckLoadFailed ->
            state.copy(status = PracticeWritingStatus.Error(intent.error)) to null

        is PracticeWritingIntent.AnswerChanged ->
            updateReady(state) { content ->
                if (content.graded || content.usedFullHint) {
                    content
                } else {
                    content.copy(
                        typedAnswer = intent.value,
                        userTypedFreely = true,
                        usedFullHint = false,
                    )
                }
            } to null

        PracticeWritingIntent.HintClicked ->
            updateReady(state) { content ->
                if (content.graded || content.usedFullHint) return@updateReady content
                val answer = content.currentQuestion.answerText
                if (content.hintedLength >= answer.length) return@updateReady content
                val nextLength = content.hintedLength + 1
                val revealed = answer.take(nextLength)
                val usedFullHint = nextLength == answer.length && !content.userTypedFreely
                if (!usedFullHint) {
                    content.copy(
                        typedAnswer = revealed,
                        hintedLength = nextLength,
                    )
                } else {
                    content.withGradedAnswer(
                        typedAnswer = revealed,
                        outcome = PracticeAnswerOutcome.NotAnswered,
                        usedFullHint = true,
                        hintedLength = nextLength,
                    )
                }
            } to null

        PracticeWritingIntent.CheckClicked ->
            updateReady(state) { content ->
                if (content.graded || content.usedFullHint) return@updateReady content
                content.withGradedAnswer(
                    typedAnswer = content.typedAnswer,
                    outcome = content.checkedOutcome(),
                    usedFullHint = false,
                    hintedLength = content.hintedLength,
                )
            } to null

        PracticeWritingIntent.NextClicked ->
            updateReady(state) { content ->
                if (!content.graded || content.isLastQuestion) {
                    content
                } else {
                    content.moveToQuestion(content.currentIndex + 1)
                }
            } to null

        PracticeWritingIntent.FinishClicked -> state to null

        PracticeWritingIntent.ResultSaveSucceeded ->
            state to PracticeWritingEffect.NavigateToResult

        PracticeWritingIntent.BackClicked -> {
            val ready = state.status as? PracticeWritingStatus.Ready
            val content = ready?.content
            if (content == null || content.currentIndex == 0) {
                state to PracticeWritingEffect.NavigateBack
            } else {
                updateReady(state) { it.moveToQuestion(it.currentIndex - 1) } to null
            }
        }
    }

    private fun deckReady(deck: PracticeDeck): PracticeWritingState {
        if (deck.challengeMode != PracticeChallengeMode.Writing || deck.prompts.isEmpty()) {
            return PracticeWritingState(
                status = PracticeWritingStatus.Error(
                    if (deck.prompts.isEmpty()) {
                        PracticeGameplayError.EmptyDeck
                    } else {
                        PracticeGameplayError.LoadFailed
                    },
                ),
            )
        }
        return PracticeWritingState(
            status = PracticeWritingStatus.Ready(
                content = PracticeWritingReadyContent(
                    languageDirection = deck.languageDirection,
                    questions = deck.prompts.map { prompt ->
                        PracticeWritingQuestion(
                            wordId = prompt.wordId,
                            promptText = prompt.promptText,
                            answerText = prompt.answerText,
                            categoryName = prompt.categoryName,
                        )
                    },
                ),
            ),
        )
    }

    private fun updateReady(
        state: PracticeWritingState,
        transform: (PracticeWritingReadyContent) -> PracticeWritingReadyContent,
    ): PracticeWritingState {
        val ready = state.status as? PracticeWritingStatus.Ready ?: return state
        return state.copy(status = PracticeWritingStatus.Ready(transform(ready.content)))
    }
}

internal fun PracticeWritingReadyContent.checkedOutcome(): PracticeAnswerOutcome {
    val typed = typedAnswer.trim()
    if (typed.isEmpty()) return PracticeAnswerOutcome.NotAnswered
    return if (answersMatch(typed, currentQuestion.answerText)) {
        PracticeAnswerOutcome.Correct
    } else {
        PracticeAnswerOutcome.Wrong
    }
}

internal fun PracticeWritingReadyContent.latestOutcome(): PracticeAnswerOutcome? =
    answerHistory.getOrNull(currentIndex)?.outcome ?: outcomes.lastOrNull()

private fun PracticeWritingReadyContent.withGradedAnswer(
    typedAnswer: String,
    outcome: PracticeAnswerOutcome,
    usedFullHint: Boolean,
    hintedLength: Int,
): PracticeWritingReadyContent {
    val record = PracticeWritingAnswerRecord(
        typedAnswer = typedAnswer,
        outcome = outcome,
        usedFullHint = usedFullHint,
    )
    val history = answerHistory.take(currentIndex) + record
    return copy(
        typedAnswer = typedAnswer,
        hintedLength = hintedLength,
        usedFullHint = usedFullHint,
        graded = true,
        outcomes = history.map { it.outcome },
        answerHistory = history,
    )
}

private fun PracticeWritingReadyContent.moveToQuestion(index: Int): PracticeWritingReadyContent {
    val record = answerHistory.getOrNull(index)
    return if (record != null) {
        copy(
            currentIndex = index,
            typedAnswer = record.typedAnswer,
            hintedLength = if (record.usedFullHint) record.typedAnswer.length else 0,
            userTypedFreely = !record.usedFullHint && record.typedAnswer.isNotEmpty(),
            usedFullHint = record.usedFullHint,
            graded = true,
        )
    } else {
        copy(
            currentIndex = index,
            typedAnswer = "",
            hintedLength = 0,
            userTypedFreely = false,
            usedFullHint = false,
            graded = false,
        )
    }
}

