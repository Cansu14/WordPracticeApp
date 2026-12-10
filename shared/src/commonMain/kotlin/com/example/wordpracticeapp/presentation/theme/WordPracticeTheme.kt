package com.example.wordpracticeapp.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.example.wordpracticeapp.domain.appearance.AppearanceMode

object WordPracticeTheme {
    val colors: WordPracticeColorTokens
        @Composable
        get() = LocalWordPracticeColors.current
}

@Composable
fun WordPracticeTheme(
    appearance: AppearanceMode = AppearanceMode.Default,
    content: @Composable () -> Unit,
) {
    val useDark = when (appearance) {
        AppearanceMode.System -> isSystemInDarkTheme()
        AppearanceMode.Light -> false
        AppearanceMode.Dark -> true
    }
    val colors = if (useDark) WordPracticeColors.dark else WordPracticeColors.light
    CompositionLocalProvider(LocalWordPracticeColors provides colors) {
        MaterialTheme(
            colorScheme = colors.toMaterialScheme(),
            content = content,
        )
    }
}