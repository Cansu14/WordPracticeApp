package com.example.wordpracticeapp.presentation.home.viewmodel

import com.example.wordpracticeapp.common.base.BaseViewModel

class HomeViewModel(
    reducer: HomeReducer,
    initialState: HomeState = HomeState(),
) : BaseViewModel<HomeIntent, HomeState, HomeEffect>(
    initialState,
    reducer,
)