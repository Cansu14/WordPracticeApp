package com.example.wordpracticeapp.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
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
    val typography = WordPracticeTypography.materialTypography(colors)
    val defaultBody = TextStyle(
        fontFamily = WordPracticeFontFamily.nunito,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp,
        color = colors.text1,
    )
    CompositionLocalProvider(
        LocalWordPracticeColors provides colors,
        LocalContentColor provides colors.text1,
        LocalTextStyle provides defaultBody,
    ) {
        MaterialTheme(
            colorScheme = colors.toMaterialScheme(),
            typography = typography,
            content = content,
        )
    }
}