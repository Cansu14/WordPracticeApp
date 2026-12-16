package com.example.wordpracticeapp.presentation.practice.session

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSubscreenErrorWithRetry
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme

@Composable
internal fun PracticeSessionErrorContent(
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    WordPracticeSubscreenErrorWithRetry(
        message = strings.practiceSessionLaunchLoadError,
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