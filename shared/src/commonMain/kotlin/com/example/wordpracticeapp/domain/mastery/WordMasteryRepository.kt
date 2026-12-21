package com.example.wordpracticeapp.domain.mastery

interface WordMasteryRepository {
    suspend fun applyGrades(grades: List<WordMasteryGrade>)
}
