package com.example.wordpracticeapp.presentation.words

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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMinusIcon
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSearchIcon
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.wordsNoResultsMessage
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun WordsNoResultsContent(
    searchQuery: String,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        WordsNoResultsIllustration()
        Text(
            text = strings.wordsNoResultsTitle,
            modifier = Modifier.padding(top = WordPracticeDimens.homeErrorIllustrationToTitleGap),
            style = WordPracticeTypography.wordsNoResultsTitle,
            textAlign = TextAlign.Center,
        )
        Text(
            text = strings.wordsNoResultsMessage(searchQuery),
            modifier = Modifier
                .padding(top = WordPracticeDimens.homeErrorTitleToMessageGap)
                .widthIn(max = WordPracticeDimens.homeErrorMessageMaxWidth),
            style = WordPracticeTypography.wordsNoResultsMessage,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun WordsNoResultsIllustration(modifier: Modifier = Modifier) {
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
        Box(
            modifier = Modifier.size(WordPracticeDimens.wordsNoResultsSearchIconSize),
            contentAlignment = Alignment.Center,
        ) {
            WordPracticeSearchIcon(
                tint = colors.primary,
                modifier = Modifier.size(WordPracticeDimens.wordsNoResultsSearchIconSize),
            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = 10.dp, y = 6.dp)
                    .size(WordPracticeDimens.wordsNoResultsMinusBadgeSize)
                    .clip(CircleShape)
                    .background(colors.surface),
                contentAlignment = Alignment.Center,
            ) {
                WordPracticeMinusIcon(
                    tint = colors.primary,
                    modifier = Modifier.size(WordPracticeDimens.wordsNoResultsMinusIconSize),
                )
            }
        }
    }
}

@Preview(
    name = "Words no results — light",
    widthDp = WORDS_PREVIEW_WIDTH_DP,
    heightDp = WORDS_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = 0xFFFFF7F2,
)
@Composable
private fun WordsNoResultsContentPreviewLight() {
    WordsPreviewTheme(dark = false) {
        WordsNoResultsContent(searchQuery = "xyz")
    }
}