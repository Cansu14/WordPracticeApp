package com.example.wordpracticeapp.presentation.login

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCenteredScreenTitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun LoginLoading(
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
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
            WordPracticeShimmerHost {
                WordPracticeCenteredScreenTitleLoading(
                    width = WordPracticeDimens.authLoadingTitleWidth,
                )
            }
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
            text = strings.loginButtonLabel,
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
    name = "Login loading — light",
    widthDp = LOGIN_PREVIEW_WIDTH_DP,
    heightDp = LOGIN_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun LoginLoadingPreviewLight() {
    LoginPreviewTheme(dark = false) {
        LoginLoading()
    }
}

@Preview(
    name = "Login loading — dark",
    widthDp = LOGIN_PREVIEW_WIDTH_DP,
    heightDp = LOGIN_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun LoginLoadingPreviewDark() {
    LoginPreviewTheme(dark = true) {
        LoginLoading()
    }
}