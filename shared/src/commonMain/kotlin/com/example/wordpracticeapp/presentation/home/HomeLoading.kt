package com.example.wordpracticeapp.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun HomeLoading(modifier: Modifier = Modifier) {
    val colors = WordPracticeTheme.colors
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(color = colors.primary)
    }
}

@Preview(
    name = "Home loading — light",
    widthDp = HOME_PREVIEW_WIDTH_DP,
    heightDp = HOME_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun HomeLoadingPreviewLight() {
    HomePreviewTheme(dark = false) {
        HomeLoading()
    }
}

@Preview(
    name = "Home loading — dark",
    widthDp = HOME_PREVIEW_WIDTH_DP,
    heightDp = HOME_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun HomeLoadingPreviewDark() {
    HomePreviewTheme(dark = true) {
        HomeLoading()
    }
}