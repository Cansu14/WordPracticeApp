package com.example.wordpracticeapp.domain.practice

fun PracticeCardCount.toDeckLimitOrNull(): Int? = when (this) {
    PracticeCardCount.Ten -> 10
    PracticeCardCount.Twenty -> 20
    PracticeCardCount.Thirty -> 30
    PracticeCardCount.Fifty -> 50
    PracticeCardCount.Hundred -> 100
    PracticeCardCount.All -> null
}
