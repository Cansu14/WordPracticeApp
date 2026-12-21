package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError

fun UiStrings.practiceGameplayProgressLabel(current: Int, total: Int): String =
    practiceGameplayProgressFormat
        .replaceFirst("%d", current.toString())
        .replaceFirst("%d", total.toString())

fun UiStrings.practiceGameplayTranslatePrompt(direction: PracticeLanguageDirection): String =
    when (direction) {
        PracticeLanguageDirection.WordToTranslation -> practiceGameplayTranslateToTurkishLabel
        PracticeLanguageDirection.TranslationToWord -> practiceGameplayTranslateToEnglishLabel
    }

fun UiStrings.practiceGameplayTypePlaceholder(direction: PracticeLanguageDirection): String =
    when (direction) {
        PracticeLanguageDirection.WordToTranslation -> practiceGameplayTypeTurkishWordPlaceholder
        PracticeLanguageDirection.TranslationToWord -> practiceGameplayTypeEnglishWordPlaceholder
    }

fun UiStrings.practiceGameplayPromptKindLabel(direction: PracticeLanguageDirection): String =
    when (direction) {
        PracticeLanguageDirection.WordToTranslation -> practiceGameplayWordKindLabel
        PracticeLanguageDirection.TranslationToWord -> practiceGameplayTranslationKindLabel
    }

fun UiStrings.practiceGameplayAnswerKindLabel(direction: PracticeLanguageDirection): String =
    when (direction) {
        PracticeLanguageDirection.WordToTranslation -> practiceGameplayTranslationKindLabel
        PracticeLanguageDirection.TranslationToWord -> practiceGameplayWordKindLabel
    }

fun UiStrings.practiceGameplayErrorMessage(error: PracticeGameplayError): String = when (error) {
    PracticeGameplayError.EmptyDeck -> practiceGameplayEmptyDeckError
    PracticeGameplayError.LoadFailed -> practiceGameplayLoadError
}

fun UiStrings.practiceResultPercentLabel(percent: Int): String =
    practiceResultPercentFormat.formatIntArgs(percent)

fun UiStrings.practiceResultQuestionsCountLabel(count: Int): String =
    practiceResultQuestionsCountFormat.replace("%d", count.toString())

fun UiStrings.practiceResultCardsCountLabel(count: Int): String =
    practiceResultCardsCountFormat.replace("%d", count.toString())

fun UiStrings.practiceResultScoreTotalSuffixLabel(total: Int): String =
    practiceResultScoreTotalSuffixFormat.formatIntArgs(total)

fun UiStrings.practiceResultScoreSummaryLabel(correct: Int, total: Int): String =
    practiceResultScoreSummaryFormat
        .replaceFirst("%d", correct.toString())
        .replaceFirst("%d", total.toString())

fun UiStrings.practiceResultModeSubtitle(
    mode: PracticeChallengeMode,
    totalCount: Int,
): String {
    val countLabel = when (mode) {
        PracticeChallengeMode.CardOnly -> practiceResultCardsCountLabel(totalCount)
        PracticeChallengeMode.MultipleChoice,
        PracticeChallengeMode.Writing,
        -> practiceResultQuestionsCountLabel(totalCount)
    }
    return "${practiceChallengeModeLabel(mode)} · $countLabel"
}
