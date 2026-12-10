package com.example.wordpracticeapp.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.home.HomeLoadError
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeBottomNav
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticePrimaryButton
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.homeLoadErrorMessage
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun HomeError(
    error: HomeLoadError,
    onRetryClick: () -> Unit,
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
                .padding(horizontal = WordPracticeSpacing.space5),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = strings.homeLoadErrorMessage(error),
                style = WordPracticeTypography.loginSubtitle,
                color = colors.text2,
            )
            WordPracticePrimaryButton(
                text = strings.homeRetryLabel,
                onClick = onRetryClick,
                modifier = Modifier.padding(top = WordPracticeSpacing.space4),
            )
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
)
@Composable
private fun HomeErrorPreviewLight() {
    HomePreviewTheme(dark = false) {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            HomeError(
                error = HomeLoadError.Network,
                onRetryClick = {},
                onBottomTabSelected = {},
            )
        }
    }
}

@Preview(
    name = "Home error — dark",
    widthDp = HOME_PREVIEW_WIDTH_DP,
    heightDp = HOME_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun HomeErrorPreviewDark() {
    HomePreviewTheme(dark = true) {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            HomeError(
                error = HomeLoadError.Unknown(null),
                onRetryClick = {},
                onBottomTabSelected = {},
            )
        }
    }
}