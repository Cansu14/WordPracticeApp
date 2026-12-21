package com.example.wordpracticeapp.domain.practice

fun scoredPracticeResult(
    challengeMode: PracticeChallengeMode,
    outcomes: List<PracticeAnswerOutcome>,
): PracticeSessionResult.Scored {
    val correctCount = outcomes.count { it == PracticeAnswerOutcome.Correct }
    val wrongCount = outcomes.count { it == PracticeAnswerOutcome.Wrong }
    val notAnsweredCount = outcomes.count { it == PracticeAnswerOutcome.NotAnswered }
    return PracticeSessionResult.Scored(
        challengeMode = challengeMode,
        correctCount = correctCount,
        wrongCount = wrongCount,
        notAnsweredCount = notAnsweredCount,
        totalCount = outcomes.size,
    )
}
