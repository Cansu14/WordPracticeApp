package com.example.wordpracticeapp.di

import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

val wordPracticeModules = listOf(
    dataModule,
    domainModule,
    presentationModule,
)

private var wordPracticeKoinStarted = false

fun initWordPracticeKoin(appDeclaration: KoinAppDeclaration = {}) {
    if (wordPracticeKoinStarted) return
    wordPracticeKoinStarted = true
    startKoin {
        appDeclaration()
        modules(wordPracticeModules + platformModule())
    }
}