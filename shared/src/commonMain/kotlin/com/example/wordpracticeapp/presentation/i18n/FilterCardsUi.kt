package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.presentation.filtercards.viewmodel.FilterCardsError

fun UiStrings.filterCardsErrorMessage(error: FilterCardsError): String = when (error) {
    FilterCardsError.LoadConfig -> practiceFilterCardsLoadConfigError
    FilterCardsError.SaveConfig -> practiceFilterCardsSaveConfigError
}

fun UiStrings.filterCardsLanguageSegmentFrom(direction: PracticeLanguageDirection): String =
    when (direction) {
        PracticeLanguageDirection.WordToTranslation -> practiceFilterCardsLanguageNameEnglish
        PracticeLanguageDirection.TranslationToWord -> practiceFilterCardsLanguageNameTurkish
    }

fun UiStrings.filterCardsLanguageSegmentTo(direction: PracticeLanguageDirection): String =
    when (direction) {
        PracticeLanguageDirection.WordToTranslation -> practiceFilterCardsLanguageNameTurkish
        PracticeLanguageDirection.TranslationToWord -> practiceFilterCardsLanguageNameEnglish
}