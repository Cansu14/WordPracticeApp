package com.example.wordpracticeapp.presentation.words

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeBottomNav
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordsLoading(
    onBottomTabSelected: (WordPracticeMainTab) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg),
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            CircularProgressIndicator(color = colors.primary)
        }
        WordPracticeBottomNav(
            selectedTab = WordPracticeMainTab.Words,
            onTabSelected = onBottomTabSelected,
        )
    }
}

@Preview(
    name = "Words loading — light",
    widthDp = WORDS_PREVIEW_WIDTH_DP,
    heightDp = WORDS_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun WordsLoadingPreview() {
    WordsPreviewTheme(dark = false) {
        WordsLoading()
    }
}