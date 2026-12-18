package com.example.wordpracticeapp.presentation.practicecardonly

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayErrorContent

@Composable
fun PracticeCardOnlyError(
    error: PracticeGameplayError,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PracticeGameplayErrorContent(
        error = error,
        onBackClick = onBackClick,
        onRetryClick = onRetryClick,
        modifier = modifier,
    )
}

@Preview(name = "Card only error — light", showBackground = true)
@Composable
private fun PracticeCardOnlyErrorPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeCardOnlyError(
            error = PracticeGameplayError.LoadFailed,
            onBackClick = {},
            onRetryClick = {},
        )
    }
}
