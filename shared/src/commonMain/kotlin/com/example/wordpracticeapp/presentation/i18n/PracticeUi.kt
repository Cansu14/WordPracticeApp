package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.practice.PracticeCardCount
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.LibraryCategoryFilter
import com.example.wordpracticeapp.domain.words.WordsLoadError

fun UiStrings.practiceLoadErrorMessage(error: WordsLoadError): String = when (error) {
    WordsLoadError.Network -> practiceLoadErrorNetwork
    is WordsLoadError.Unknown -> practiceLoadErrorUnknown
}

fun UiStrings.practiceChallengeModeLabel(mode: PracticeChallengeMode): String = when (mode) {
    PracticeChallengeMode.MultipleChoice -> practiceFilterCardsChallengeModeMultipleChoice
    PracticeChallengeMode.Writing -> practiceFilterCardsChallengeModeWriting
    PracticeChallengeMode.CardOnly -> practiceFilterCardsChallengeModeCardOnly
}

fun UiStrings.practiceCardCountLabel(count: PracticeCardCount): String = when (count) {
    PracticeCardCount.Ten -> practiceFilterCardsCountTen
    PracticeCardCount.Twenty -> practiceFilterCardsCountTwenty
    PracticeCardCount.Thirty -> practiceFilterCardsCountThirty
    PracticeCardCount.Fifty -> practiceFilterCardsCountFifty
    PracticeCardCount.Hundred -> practiceFilterCardsCountHundred
    PracticeCardCount.All -> practiceFilterCardsCountAll
}

fun UiStrings.practiceLanguageDirectionSegmentLabel(direction: PracticeLanguageDirection): String =
    when (direction) {
        PracticeLanguageDirection.WordToTranslation ->
            practiceFilterCardsLanguageDirectionEnglishToTurkish
        PracticeLanguageDirection.TranslationToWord ->
            practiceFilterCardsLanguageDirectionTurkishToEnglish
    }

fun UiStrings.practiceSessionCategorySummary(
    categoryFilter: LibraryCategoryFilter,
    categories: List<LibraryCategory>,
): String = when (categoryFilter) {
    LibraryCategoryFilter.All -> wordsFilterAllLabel
    is LibraryCategoryFilter.Categories -> {
        val names = categories
            .filter { it.id in categoryFilter.ids }
            .map { it.name }
        if (names.isEmpty()) {
            practiceSessionCategorySelectionEmpty
        } else {
            names.joinToString(separator = practiceSessionCategoryNameSeparator)
        }
    }
}