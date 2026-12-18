package com.example.wordpracticeapp.presentation.practiceresult

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayErrorContent

@Composable
fun PracticeResultError(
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

@Preview(name = "Practice result error — light", showBackground = true)
@Composable
private fun PracticeResultErrorPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeResultError(
            error = PracticeGameplayError.LoadFailed,
            onBackClick = {},
            onRetryClick = {},
        )
    }
}
