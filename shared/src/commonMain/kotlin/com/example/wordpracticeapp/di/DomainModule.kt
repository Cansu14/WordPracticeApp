package com.example.wordpracticeapp.di

import com.example.wordpracticeapp.domain.appearance.GetAppearanceUseCaseImpl
import com.example.wordpracticeapp.domain.appearance.SaveAppearanceUseCaseImpl
import com.example.wordpracticeapp.domain.auth.HasActiveSessionUseCaseImpl
import com.example.wordpracticeapp.domain.auth.SignInUseCaseImpl
import com.example.wordpracticeapp.domain.auth.SignUpUseCaseImpl
import com.example.wordpracticeapp.domain.language.GetUiLanguageUseCaseImpl
import com.example.wordpracticeapp.domain.language.SaveUiLanguageUseCaseImpl
import org.koin.dsl.module

val domainModule = module {
    factory { GetAppearanceUseCaseImpl(get()) }
    factory { SaveAppearanceUseCaseImpl(get()) }
    factory { GetUiLanguageUseCaseImpl(get()) }
    factory { SaveUiLanguageUseCaseImpl(get()) }
    factory { HasActiveSessionUseCaseImpl(get()) }
    factory { SignInUseCaseImpl(get()) }
    factory { SignUpUseCaseImpl(get(), get()) }
}