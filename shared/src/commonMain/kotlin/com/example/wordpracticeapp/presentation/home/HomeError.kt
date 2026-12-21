package com.example.wordpracticeapp.presentation.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.home.HomeLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTabErrorScreen
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.homeLoadErrorMessage
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun HomeError(
    error: HomeLoadError,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    WordPracticeMainTabErrorScreen(
        title = strings.homeHeadline,
        message = strings.homeLoadErrorMessage(error),
        titleStyle = WordPracticeTypography.loginTitle,
        headerTop = WordPracticeDimens.homeHeaderTop,
        modifier = modifier,
    )
}

@Preview(
    name = "Home error — light",
    widthDp = HOME_PREVIEW_WIDTH_DP,
    heightDp = HOME_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = 0xFFFFF7F2,
)
@Composable
internal fun HomeErrorPreviewLight() {
    HomePreviewTheme(dark = false) {
        HomeError(error = HomeLoadError.Unknown())
    }
}

@Preview(
    name = "Home error — dark",
    widthDp = HOME_PREVIEW_WIDTH_DP,
    heightDp = HOME_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = 0xFF1B1426,
)
@Composable
internal fun HomeErrorPreviewDark() {
    HomePreviewTheme(dark = true) {
        HomeError(error = HomeLoadError.Unknown())
    }
}
