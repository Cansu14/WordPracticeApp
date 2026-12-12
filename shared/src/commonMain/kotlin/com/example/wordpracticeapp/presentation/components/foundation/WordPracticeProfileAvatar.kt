package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.profileAvatarHalo
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

/** Static profile placeholder — not interactive; image does not change per user. */
@Composable
fun WordPracticeProfileAvatar(modifier: Modifier = Modifier) {
    val colors = WordPracticeTheme.colors
    val circleFill = if (colors.isDark) colors.primaryContainer else colors.primary
    val iconTint = colors.profileAvatarIconTint
    Box(
        modifier = modifier
            .profileAvatarHalo()
            .size(WordPracticeDimens.profileAvatarSize)
            .clip(CircleShape)
            .background(circleFill),
        contentAlignment = Alignment.Center,
    ) {
        WordPracticeTabProfileIcon(
            tint = iconTint,
            modifier = Modifier.size(WordPracticeDimens.profileAvatarIconSize),
        )
    }
}