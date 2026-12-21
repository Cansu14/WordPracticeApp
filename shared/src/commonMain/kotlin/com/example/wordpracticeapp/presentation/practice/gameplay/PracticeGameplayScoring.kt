package com.example.wordpracticeapp.presentation.practice.gameplay

import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeSessionResult

// Thin re-export — ViewModels should import from domain.practice.scoredPracticeResult directly.
fun scoredPracticeResult(
    challengeMode: PracticeChallengeMode,
    outcomes: List<PracticeAnswerOutcome>,
): PracticeSessionResult.Scored =
    com.example.wordpracticeapp.domain.practice.scoredPracticeResult(challengeMode, outcomes)
