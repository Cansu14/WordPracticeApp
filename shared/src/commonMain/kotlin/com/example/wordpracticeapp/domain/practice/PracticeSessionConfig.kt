package com.example.wordpracticeapp.domain.practice

data class PracticeSessionConfig(
    val languageDirection: PracticeLanguageDirection,
    val challengeMode: PracticeChallengeMode,
    val cardCount: PracticeCardCount,
) {
    companion object {
        val Default = PracticeSessionConfig(
            languageDirection = PracticeLanguageDirection.WordToTranslation,
            challengeMode = PracticeChallengeMode.MultipleChoice,
            cardCount = PracticeCardCount.All,
        )
    }
}