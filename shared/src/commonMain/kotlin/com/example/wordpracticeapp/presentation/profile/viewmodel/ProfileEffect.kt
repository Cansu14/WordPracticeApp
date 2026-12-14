package com.example.wordpracticeapp.presentation.profile.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.language.UiLanguage

sealed interface ProfileEffect : Reducer.Effect {
    data class UiLanguageChanged(val language: UiLanguage) : ProfileEffect

    data object SignedOut : ProfileEffect
}