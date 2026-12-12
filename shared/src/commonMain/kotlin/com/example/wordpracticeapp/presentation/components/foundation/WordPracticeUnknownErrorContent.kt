package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

/** Shared full-screen load error layout; [message] from per-screen `UiStrings.*LoadErrorMessage` mappers. */
@Composable
fun WordPracticeUnknownErrorContent(
    message: String,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        WordPracticeUnknownErrorIllustration()
        Text(
            text = strings.loadErrorUnknownTitle,
            modifier = Modifier.padding(top = WordPracticeDimens.homeErrorIllustrationToTitleGap),
            style = WordPracticeTypography.homeErrorTitle,
            textAlign = TextAlign.Center,
        )
        Text(
            text = message,
            modifier = Modifier
                .padding(top = WordPracticeDimens.homeErrorTitleToMessageGap)
                .widthIn(max = WordPracticeDimens.homeErrorMessageMaxWidth),
            style = WordPracticeTypography.homeErrorMessage,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun WordPracticeUnknownErrorIllustration(modifier: Modifier = Modifier) {
    val colors = WordPracticeTheme.colors
    Box(
        modifier = modifier.size(WordPracticeDimens.homeErrorIllustrationSize),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(CircleShape)
                .background(colors.primaryContainer),
        )
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = (-10).dp, y = 18.dp)
                .size(WordPracticeDimens.homeErrorAccentDotLarge)
                .clip(CircleShape)
                .background(colors.heroButton),
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = 14.dp, y = (-22).dp)
                .size(WordPracticeDimens.homeErrorAccentDotSmall)
                .clip(CircleShape)
                .background(colors.invFavorite),
        )
        WordPracticeAlertTriangleIcon(tint = colors.primary)
    }
}