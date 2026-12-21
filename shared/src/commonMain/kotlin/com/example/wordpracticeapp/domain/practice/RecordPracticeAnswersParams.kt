package com.example.wordpracticeapp.domain.practice

import com.example.wordpracticeapp.domain.mastery.WordMasteryGrade

data class RecordPracticeAnswersParams(
    val correctCount: Int,
    val wrongCount: Int,
    val masteryGrades: List<WordMasteryGrade> = emptyList(),
)
