package com.example.wordpracticeapp.presentation.root

import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab

internal val MAIN_TAB_ROUTES = setOf(
    AppRoute.Home,
    AppRoute.Words,
    AppRoute.Practice,
    AppRoute.Profile,
)

internal fun String?.toMainTab(): WordPracticeMainTab? = when (this) {
    AppRoute.Home -> WordPracticeMainTab.Home
    AppRoute.Words -> WordPracticeMainTab.Words
    AppRoute.Practice -> WordPracticeMainTab.Practice
    AppRoute.Profile -> WordPracticeMainTab.Profile
    else -> null
}

internal fun WordPracticeMainTab.toRoute(): String = when (this) {
    WordPracticeMainTab.Home -> AppRoute.Home
    WordPracticeMainTab.Words -> AppRoute.Words
    WordPracticeMainTab.Practice -> AppRoute.Practice
    WordPracticeMainTab.Profile -> AppRoute.Profile
}