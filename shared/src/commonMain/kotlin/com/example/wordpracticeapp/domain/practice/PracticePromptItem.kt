package com.example.wordpracticeapp.domain.practice

data class PracticePromptItem(
    val wordId: String,
    val promptText: String,
    val answerText: String,
    val categoryName: String?,
)

data class PracticeMultipleChoiceItem(
    val prompt: PracticePromptItem,
    val options: List<String>,
)

data class PracticeDeck(
    val challengeMode: PracticeChallengeMode,
    val languageDirection: PracticeLanguageDirection,
    val prompts: List<PracticePromptItem>,
    val multipleChoiceItems: List<PracticeMultipleChoiceItem> = emptyList(),
) {
    val size: Int get() = prompts.size
}

sealed interface PracticeSessionResult {
    val challengeMode: PracticeChallengeMode

    data class Scored(
        override val challengeMode: PracticeChallengeMode,
        val correctCount: Int,
        val wrongCount: Int,
        val notAnsweredCount: Int,
        val totalCount: Int,
    ) : PracticeSessionResult {
        val percentCorrect: Int
            get() = if (totalCount == 0) 0 else (correctCount * 100) / totalCount
    }

    data class CardOnlySummary(
        override val challengeMode: PracticeChallengeMode = PracticeChallengeMode.CardOnly,
        val cardsPracticed: Int,
    ) : PracticeSessionResult
}
