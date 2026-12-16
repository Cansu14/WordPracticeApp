package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.softCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun WordPracticeSimpleErrorBanner(
    message: String,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .softCard()
            .clip(shape)
            .background(colors.surface, shape)
            .border(
                width = WordPracticeDimens.actionErrorBannerBorderWidth,
                color = colors.favorite,
                shape = shape,
            )
            .padding(
                horizontal = WordPracticeDimens.actionErrorBannerPaddingHorizontal,
                vertical = WordPracticeDimens.actionErrorBannerPaddingVertical,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(WordPracticeDimens.actionErrorBannerIconCircle)
                .clip(CircleShape)
                .background(colors.favorite),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "!",
                style = WordPracticeTypography.actionErrorBannerIconMark,
            )
        }
        Text(
            text = message,
            modifier = Modifier
                .padding(start = WordPracticeSpacing.space3)
                .weight(1f),
            style = WordPracticeTypography.homeErrorMessage,
            color = colors.text1,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
        )
    }
}