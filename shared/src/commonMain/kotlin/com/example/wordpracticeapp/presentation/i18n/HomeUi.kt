package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.home.HomeLoadError

private fun UiStrings.isTurkish(): Boolean = homeWotdEyebrow == "GÜNÜN KELİMESİ"

fun UiStrings.homePracticeProgressLabel(completed: Int, goal: Int): String =
    if (isTurkish()) "$completed / $goal" else "$completed of $goal"

fun UiStrings.homePracticeRingSubLabel(goal: Int): String =
    if (isTurkish()) "/ $goal" else "of $goal"

fun UiStrings.homePracticeRemainingLabel(remaining: Int): String =
    when {
        remaining <= 0 -> homePracticeGoalReached
        isTurkish() -> "Hedefe $remaining pratik kaldı"
        else -> "$remaining more to reach your goal"
    }

fun UiStrings.homeLoadErrorMessage(error: HomeLoadError): String = when (error) {
    HomeLoadError.Network -> homeLoadErrorNetwork
    is HomeLoadError.Unknown -> homeLoadErrorUnknown
}

fun UiStrings.homeWotdCtaLabel(inMyWords: Boolean): String =
    if (inMyWords) homeRemoveFromMyWordsLabel else homeAddToMyWordsLabel
