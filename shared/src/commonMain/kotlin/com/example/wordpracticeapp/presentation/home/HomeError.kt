package com.example.wordpracticeapp.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeBottomNav
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.domain.home.HomeLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeUnknownErrorContent
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.homeLoadErrorMessage
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun HomeError(
    error: HomeLoadError,
    onBottomTabSelected: (WordPracticeMainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg),
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(
                    top = WordPracticeDimens.homeHeaderTop,
                    start = WordPracticeDimens.screenHorizontal,
                    end = WordPracticeDimens.screenHorizontal,
                ),
        ) {
            Text(
                text = strings.homeHeadline,
                style = WordPracticeTypography.loginTitle,
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                WordPracticeUnknownErrorContent(
                    message = strings.homeLoadErrorMessage(error),
                )
            }
        }
        WordPracticeBottomNav(
            selectedTab = WordPracticeMainTab.Home,
            onTabSelected = onBottomTabSelected,
        )
    }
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
        HomeError(error = HomeLoadError.Unknown(), onBottomTabSelected = {})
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
        HomeError(error = HomeLoadError.Unknown(), onBottomTabSelected = {})
    }
}