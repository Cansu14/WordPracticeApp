package com.example.wordpracticeapp.presentation.practice.session

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSubscreenErrorWithRetry
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme

enum class PracticeSessionErrorKind {
    LaunchLoadFailed,
    EmptyDeck,
}

@Composable
internal fun PracticeSessionErrorContent(
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
    messageKind: PracticeSessionErrorKind = PracticeSessionErrorKind.LaunchLoadFailed,
) {
    val strings = LocalUiStrings.current
    val message = when (messageKind) {
        PracticeSessionErrorKind.LaunchLoadFailed -> strings.practiceSessionLaunchLoadError
        PracticeSessionErrorKind.EmptyDeck -> strings.practiceSessionEmptyDeckError
    }
    WordPracticeSubscreenErrorWithRetry(
        message = message,
        onBackClick = onBackClick,
        onRetryClick = onRetryClick,
        modifier = modifier,
    )
}

@Preview(name = "Practice session error — light", showBackground = true)
@Composable
private fun PracticeSessionErrorContentPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeSessionErrorContent(onBackClick = {}, onRetryClick = {})
    }
}

@Preview(name = "Practice session empty deck — light", showBackground = true)
@Composable
private fun PracticeSessionEmptyDeckPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeSessionErrorContent(
            messageKind = PracticeSessionErrorKind.EmptyDeck,
            onBackClick = {},
            onRetryClick = {},
        )
    }
}
