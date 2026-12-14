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
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileAvatar
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
internal fun ProfileHeaderRow(
    displayName: String,
    email: String,
    modifier: Modifier = Modifier,
) {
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
            Text(
                text = displayName,
                style = WordPracticeTypography.profileDisplayName,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = email,
                style = WordPracticeTypography.profileEmail,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}