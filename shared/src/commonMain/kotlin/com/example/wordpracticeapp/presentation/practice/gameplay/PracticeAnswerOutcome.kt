package com.example.wordpracticeapp.presentation.practice.gameplay

// Thin re-export from domain so existing presentation imports continue to compile.
typealias PracticeAnswerOutcome = com.example.wordpracticeapp.domain.practice.PracticeAnswerOutcome

fun answersMatch(left: String, right: String): Boolean =
    com.example.wordpracticeapp.domain.practice.answersMatch(left, right)
