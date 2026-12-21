package com.example.wordpracticeapp.domain.mastery

/** Pure mastery rules shared with SQL [apply_user_word_mastery_grades]. */
object WordMastery {
    const val MIN_SCORE = 0.0
    const val MAX_SCORE = 100.0
    const val SOFT_CAP_THRESHOLD = 75.0
    const val CORRECT_DELTA = 1.0
    const val CORRECT_DELTA_ABOVE_SOFT_CAP = 0.5
    const val WRONG_DELTA = 1.0

    fun apply(current: Double, correct: Boolean): Double {
        val clamped = current.coerceIn(MIN_SCORE, MAX_SCORE)
        val next = if (correct) {
            val delta = if (clamped > SOFT_CAP_THRESHOLD) {
                CORRECT_DELTA_ABOVE_SOFT_CAP
            } else {
                CORRECT_DELTA
            }
            clamped + delta
        } else {
            clamped - WRONG_DELTA
        }
        return next.coerceIn(MIN_SCORE, MAX_SCORE)
    }

    /** Integer percent shown in the card ring (truncates fractional progress). */
    fun displayPercent(score: Double): Int =
        score.coerceIn(MIN_SCORE, MAX_SCORE).toInt()
}
