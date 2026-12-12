package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.wordActionErrorMessage
import com.example.wordpracticeapp.presentation.i18n.wordActionErrorTitle
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.softCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun WordPracticeActionErrorBanner(
    error: WordActionError,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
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
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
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
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = strings.wordActionErrorTitle(error),
                style = WordPracticeTypography.actionErrorBannerTitle,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = strings.wordActionErrorMessage(error),
                style = WordPracticeTypography.actionErrorBannerMessage,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
