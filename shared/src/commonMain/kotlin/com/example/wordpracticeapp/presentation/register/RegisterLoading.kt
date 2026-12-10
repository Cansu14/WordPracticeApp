package com.example.wordpracticeapp.presentation.register

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButton
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.login.LoginScaffold
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun RegisterLoading(
    uiLanguage: UiLanguage,
    modifier: Modifier = Modifier,
) {
    val strings = uiStrings(uiLanguage)
    val colors = WordPracticeTheme.colors
    LoginScaffold(modifier) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(
                    top = WordPracticeDimens.loginHeaderTop,
                    start = WordPracticeDimens.screenHorizontal,
                    end = WordPracticeDimens.screenHorizontal,
                ),
        ) {
            Text(
                text = strings.registerTitle,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                style = WordPracticeTypography.loginTitle,
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator(color = colors.primary)
            }
        }
        WordPracticeButterButton(
            text = strings.registerButtonLabel,
            onClick = {},
            enabled = false,
            modifier = Modifier
                .padding(
                    start = WordPracticeDimens.screenHorizontal,
                    end = WordPracticeDimens.screenHorizontal,
                    bottom = WordPracticeDimens.loginFooterBottom,
                ),
        )
    }
}

@Preview(
    name = "Register loading — light",
    widthDp = REGISTER_PREVIEW_WIDTH_DP,
    heightDp = REGISTER_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun RegisterLoadingPreviewLight() {
    RegisterPreviewTheme(dark = false) {
        RegisterLoading(uiLanguage = UiLanguage.English)
    }
}

@Preview(
    name = "Register loading — dark",
    widthDp = REGISTER_PREVIEW_WIDTH_DP,
    heightDp = REGISTER_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun RegisterLoadingPreviewDark() {
    RegisterPreviewTheme(dark = true) {
        RegisterLoading(uiLanguage = UiLanguage.English)
    }
}