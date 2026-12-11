package com.example.wordpracticeapp.presentation.editcategories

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
fun EditCategoriesLoading(modifier: Modifier = Modifier) {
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
    name = "Edit categories loading — light",
    widthDp = EDIT_CATEGORIES_PREVIEW_WIDTH_DP,
    heightDp = EDIT_CATEGORIES_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun EditCategoriesLoadingPreviewLight() {
    EditCategoriesPreviewTheme(dark = false) {
        EditCategoriesLoading()
    }
}

@Preview(
    name = "Edit categories loading — dark",
    widthDp = EDIT_CATEGORIES_PREVIEW_WIDTH_DP,
    heightDp = EDIT_CATEGORIES_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun EditCategoriesLoadingPreviewDark() {
    EditCategoriesPreviewTheme(dark = true) {
        EditCategoriesLoading()
    }
}