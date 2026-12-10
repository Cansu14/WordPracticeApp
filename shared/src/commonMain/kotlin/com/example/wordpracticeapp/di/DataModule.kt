package com.example.wordpracticeapp.di

import com.example.wordpracticeapp.data.appearance.LocalAppearanceRepository
import com.example.wordpracticeapp.domain.appearance.AppearanceRepository
import org.koin.dsl.module

val dataModule = module {
    single<AppearanceRepository> { LocalAppearanceRepository(get()) }
}