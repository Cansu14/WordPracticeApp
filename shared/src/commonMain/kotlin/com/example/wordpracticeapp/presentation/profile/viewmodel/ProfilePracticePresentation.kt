package com.example.wordpracticeapp.presentation.profile.viewmodel

internal fun practiceAnswerTotal(
    practiceCorrectCount: Int,
    practiceWrongCount: Int,
): Int = practiceCorrectCount + practiceWrongCount

internal fun hasPracticeAnswers(
    practiceCorrectCount: Int,
    practiceWrongCount: Int,
): Boolean = practiceAnswerTotal(practiceCorrectCount, practiceWrongCount) > 0

internal fun practiceCorrectBarWeight(
    practiceCorrectCount: Int,
    practiceWrongCount: Int,
): Float = if (!hasPracticeAnswers(practiceCorrectCount, practiceWrongCount)) {
    1f
} else {
    practiceCorrectCount.toFloat().coerceAtLeast(0.001f)
}

internal fun practiceWrongBarWeight(
    practiceCorrectCount: Int,
    practiceWrongCount: Int,
): Float = if (!hasPracticeAnswers(practiceCorrectCount, practiceWrongCount)) {
    0f
} else {
    practiceWrongCount.toFloat().coerceAtLeast(0.001f)
}