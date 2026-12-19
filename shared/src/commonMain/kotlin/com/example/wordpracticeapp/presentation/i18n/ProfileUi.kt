package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.profile.viewmodel.ProfileEditNameError

fun UiStrings.profileLoadErrorMessage(error: WordsLoadError): String = when (error) {
    WordsLoadError.Network -> profileLoadErrorNetwork
    is WordsLoadError.Unknown -> profileLoadErrorUnknown
}

fun UiStrings.profileEditNameErrorMessage(error: ProfileEditNameError): String = when (error) {
    ProfileEditNameError.Empty -> profileEditNameErrorEmpty
    ProfileEditNameError.SaveFailed -> profileEditNameErrorSave
}

fun UiStrings.profilePracticePercentLabel(correct: Int, wrong: Int): String {
    val total = correct + wrong
    val percent = if (total == 0) 0 else correct * 100 / total
    return profilePracticePercentFormat.formatIntArgs(percent)
}