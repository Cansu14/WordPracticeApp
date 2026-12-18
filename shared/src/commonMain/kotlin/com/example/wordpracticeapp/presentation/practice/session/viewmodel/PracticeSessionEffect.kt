package com.example.wordpracticeapp.presentation.practice.session.viewmodel

import com.example.wordpracticeapp.common.base.Reducer
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode

sealed interface PracticeSessionEffect : Reducer.Effect {
    data object NavigateBack : PracticeSessionEffect

    data class NavigateToGameplay(val challengeMode: PracticeChallengeMode) : PracticeSessionEffect
}
