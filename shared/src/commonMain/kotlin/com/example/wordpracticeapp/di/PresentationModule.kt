package com.example.wordpracticeapp.di

import com.example.wordpracticeapp.presentation.home.viewmodel.HomeReducer
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeViewModel
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootReducer
import com.example.wordpracticeapp.presentation.root.viewmodel.AppRootViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val presentationModule = module {
    factory { AppRootReducer() }
    viewModel {
        AppRootViewModel(
            getAppearance = get(),
            saveAppearance = get(),
            reducer = get(),
        )
    }
    factory { HomeReducer() }
    viewModel { HomeViewModel(reducer = get()) }
}