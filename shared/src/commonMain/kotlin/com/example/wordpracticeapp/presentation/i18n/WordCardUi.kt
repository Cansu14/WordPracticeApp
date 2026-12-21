package com.example.wordpracticeapp.presentation.i18n

fun UiStrings.wordCardMasteryPercentLabel(percent: Int): String =
    wordCardMasteryPercentFormat.formatIntArgs(percent)

fun UiStrings.wordCardMasteryContentDescription(percent: Int): String =
    wordCardMasteryContentDescriptionFormat.formatIntArgs(percent)
