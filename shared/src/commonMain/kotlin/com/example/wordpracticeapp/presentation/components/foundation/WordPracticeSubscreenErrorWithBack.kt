package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.root.screenHeaderTop
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordPracticeSubscreenErrorWithBack(
    title: String,
    message: String,
    titleStyle: TextStyle,
    headerTop: Dp,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val horizontal = WordPracticeDimens.screenHorizontal
    val resolvedHeaderTop = screenHeaderTop(headerTop)
    val titleTopInset =
        resolvedHeaderTop + WordPracticeDimens.screenBackButtonTouchSize + WordPracticeSpacing.space3
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = horizontal)
                .padding(top = titleTopInset),
        ) {
            Text(
                text = title,
                style = titleStyle,
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                WordPracticeUnknownErrorContent(message = message)
            }
        }
        WordPracticeScreenBackButton(
            contentDescription = strings.navigateBackContentDescription,
            onClick = onBackClick,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(horizontal = horizontal)
                .padding(top = resolvedHeaderTop),
        )
    }
}
