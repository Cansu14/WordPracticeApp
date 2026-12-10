package com.example.wordpracticeapp

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.root.AppRoot

@Composable
@Preview
fun App(onDarkThemeChanged: (isDark: Boolean) -> Unit = {}) {
    AppRoot(onDarkThemeChanged = onDarkThemeChanged)
}