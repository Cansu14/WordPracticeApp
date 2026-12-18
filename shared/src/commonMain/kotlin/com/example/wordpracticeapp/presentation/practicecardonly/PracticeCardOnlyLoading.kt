package com.example.wordpracticeapp.presentation.practicecardonly

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayLoading
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayLoadingLayout

@Composable
fun PracticeCardOnlyLoading(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PracticeGameplayLoading(
        onBackClick = onBackClick,
        layout = PracticeGameplayLoadingLayout.CardOnly,
        modifier = modifier,
    )
}

@Preview(name = "Card only loading — light", showBackground = true)
@Composable
private fun PracticeCardOnlyLoadingPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeCardOnlyLoading(onBackClick = {})
    }
}

@Preview(name = "Card only loading — light", showBackground = true)
@Composable
private fun PracticeCardOnlyLoadingDarkPreview() {
    PracticePreviewTheme(dark = true) {
        PracticeCardOnlyLoading(onBackClick = {})
    }
}

