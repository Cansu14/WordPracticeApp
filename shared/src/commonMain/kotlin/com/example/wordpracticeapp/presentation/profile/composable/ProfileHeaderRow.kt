package com.example.wordpracticeapp.presentation.profile.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCircleIconButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileAvatar
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileEditNameIcon
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
internal fun ProfileHeaderRow(
    displayName: String,
    email: String,
    onEditNameClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space4),
    ) {
        WordPracticeProfileAvatar()
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
            ) {
                Text(
                    text = displayName,
                    modifier = Modifier.weight(1f, fill = false),
                    style = WordPracticeTypography.profileDisplayName,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                WordPracticeCircleIconButton(
                    contentDescription = strings.profileEditNameContentDescription,
                    onClick = onEditNameClick,
                    containerColor = colors.surfaceAlt,
                    touchSize = WordPracticeDimens.profileEditNameTouchSize,
                    circleSize = WordPracticeDimens.profileEditNameCircleSize,
                    borderColor = colors.border,
                ) {
                    WordPracticeProfileEditNameIcon(tint = colors.text1)
                }
            }
            Text(
                text = email,
                style = WordPracticeTypography.profileEmail,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
