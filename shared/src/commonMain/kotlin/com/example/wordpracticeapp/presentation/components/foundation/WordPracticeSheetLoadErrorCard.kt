package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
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
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

/** Compact sheet error banner (Set / Add category failures). */
@Composable
fun WordPracticeSheetLoadErrorCard(
    message: String,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(WordPracticeRadii.lg))
            .background(colors.surfaceAlt)
            .padding(
                horizontal = WordPracticeDimens.sheetLoadErrorCardPaddingHorizontal,
                vertical = WordPracticeDimens.sheetLoadErrorCardPaddingVertical,
            ),
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(WordPracticeDimens.sheetLoadErrorIconCircle)
                .clip(CircleShape)
                .background(colors.primaryContainer),
            contentAlignment = Alignment.Center,
        ) {
            WordPracticeAlertTriangleIcon(
                tint = colors.primary,
                size = WordPracticeDimens.sheetLoadErrorIconSize,
            )
        }
        Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1)) {
            Text(
                text = strings.loadErrorUnknownTitle,
                style = WordPracticeTypography.sheetLoadErrorTitle,
            )
            Text(
                text = message,
                style = WordPracticeTypography.sheetLoadErrorMessage,
            )
        }
    }
}