package com.example.wordpracticeapp.presentation.profile.viewmodel

import androidx.compose.runtime.Immutable
import com.example.wordpracticeapp.common.base.Reducer

@Immutable
data class ProfileState(
    val status: ProfileStatus = ProfileStatus.Loading,
) : Reducer.State