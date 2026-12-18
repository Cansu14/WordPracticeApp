package com.example.wordpracticeapp.presentation.practicemultiplechoice

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayError
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayErrorContent

@Composable
fun PracticeMultipleChoiceError(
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

@Preview(name = "Multiple choice error — light", showBackground = true)
@Composable
private fun PracticeMultipleChoiceErrorPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeMultipleChoiceError(
            error = PracticeGameplayError.LoadFailed,
            onBackClick = {},
            onRetryClick = {},
        )
    }
}
