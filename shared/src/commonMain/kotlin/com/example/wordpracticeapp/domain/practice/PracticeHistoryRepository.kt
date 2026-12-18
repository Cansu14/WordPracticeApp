package com.example.wordpracticeapp.domain.practice

interface PracticeHistoryRepository {
    suspend fun completeSession(result: PracticeSessionResult)

    /** Check-time grades for Profile totals; does not count toward today's practice. */
    suspend fun recordGradedAnswers(correctCount: Int, wrongCount: Int)

    suspend fun practiceAnswerTotals(): PracticeAnswerTotals
}

data class PracticeAnswerTotals(
    val correctCount: Int,
    val wrongCount: Int,
)
