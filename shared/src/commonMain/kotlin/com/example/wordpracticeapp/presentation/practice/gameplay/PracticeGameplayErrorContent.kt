package com.example.wordpracticeapp.presentation.practice.gameplay

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSubscreenErrorWithRetry
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.practiceGameplayErrorMessage
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme

@Composable
fun PracticeGameplayErrorContent(
    error: PracticeGameplayError,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    WordPracticeSubscreenErrorWithRetry(
        message = strings.practiceGameplayErrorMessage(error),
        onBackClick = onBackClick,
        onRetryClick = onRetryClick,
        modifier = modifier,
    )
}

@Preview(name = "Gameplay error — light", showBackground = true)
@Composable
private fun PracticeGameplayErrorContentPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeGameplayErrorContent(
            error = PracticeGameplayError.LoadFailed,
            onBackClick = {},
            onRetryClick = {},
        )
    }
}
