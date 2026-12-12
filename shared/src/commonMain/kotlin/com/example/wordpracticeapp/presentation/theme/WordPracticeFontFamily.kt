package com.example.wordpracticeapp.presentation.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font
import wordpracticeapp.shared.generated.resources.Fredoka_SemiBold
import wordpracticeapp.shared.generated.resources.Nunito_Bold
import wordpracticeapp.shared.generated.resources.Nunito_ExtraBold
import wordpracticeapp.shared.generated.resources.Nunito_Regular
import wordpracticeapp.shared.generated.resources.Nunito_SemiBold
import wordpracticeapp.shared.generated.resources.Res

object WordPracticeFontFamily {
    val fredoka: FontFamily
        @Composable get() = FontFamily(
            Font(Res.font.Fredoka_SemiBold, FontWeight.SemiBold, FontStyle.Normal),
        )

    val nunito: FontFamily
        @Composable get() = FontFamily(
            Font(Res.font.Nunito_Regular, FontWeight.Normal, FontStyle.Normal),
            Font(Res.font.Nunito_SemiBold, FontWeight.SemiBold, FontStyle.Normal),
            Font(Res.font.Nunito_Bold, FontWeight.Bold, FontStyle.Normal),
            Font(Res.font.Nunito_ExtraBold, FontWeight.ExtraBold, FontStyle.Normal),
        )

    val nunitoExtraBold: FontFamily
        @Composable get() = FontFamily(
            Font(Res.font.Nunito_ExtraBold, FontWeight.ExtraBold, FontStyle.Normal),
        )
}