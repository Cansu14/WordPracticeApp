package com.example.wordpracticeapp.presentation.filtercards

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSubscreenErrorWithRetry
import com.example.wordpracticeapp.presentation.filtercards.viewmodel.FilterCardsError
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.filterCardsErrorMessage

@Composable
internal fun FilterCardsErrorContent(
    error: FilterCardsError,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    WordPracticeSubscreenErrorWithRetry(
        message = strings.filterCardsErrorMessage(error),
        onBackClick = onBackClick,
        onRetryClick = onRetryClick,
        modifier = modifier,
    )
}

@Preview(name = "Filter cards error — light", showBackground = true)
@Composable
private fun FilterCardsErrorContentPreview() {
    FilterCardsPreviewTheme(dark = false) {
        FilterCardsErrorContent(
            error = FilterCardsError.LoadConfig,
            onBackClick = {},
            onRetryClick = {},
        )
    }
}