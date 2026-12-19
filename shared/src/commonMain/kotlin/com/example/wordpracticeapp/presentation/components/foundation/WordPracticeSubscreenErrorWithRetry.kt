package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.root.screenHeaderTop
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordPracticeSubscreenErrorWithRetry(
    message: String,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
    footerBottom: androidx.compose.ui.unit.Dp = WordPracticeDimens.filterCardsFooterBottom,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val horizontal = WordPracticeDimens.screenHorizontal
    val headerTop = screenHeaderTop(WordPracticeDimens.editCategoriesHeaderTop)
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = horizontal)
                .padding(
                    top = headerTop + WordPracticeDimens.screenBackButtonTouchSize + WordPracticeSpacing.space3,
                ),
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                WordPracticeUnknownErrorContent(message = message)
            }
            WordPracticePrimaryButton(
                text = strings.profileRetryLabel,
                onClick = onRetryClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = footerBottom),
            )
        }
        WordPracticeScreenBackButton(
            contentDescription = strings.navigateBackContentDescription,
            onClick = onBackClick,
            modifier = Modifier
                .padding(horizontal = horizontal)
                .padding(top = headerTop),
        )
    }
}