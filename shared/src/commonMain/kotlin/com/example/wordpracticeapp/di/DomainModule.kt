package com.example.wordpracticeapp.di

import com.example.wordpracticeapp.domain.appearance.GetAppearanceUseCaseImpl
import com.example.wordpracticeapp.domain.appearance.SaveAppearanceUseCaseImpl
import org.koin.dsl.module

val domainModule = module {
    factory { GetAppearanceUseCaseImpl(get()) }
    factory { SaveAppearanceUseCaseImpl(get()) }
}