package com.example.wordpracticeapp.presentation.profile.composable

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.geometry.Offset
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileTotalWordsIcon
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeOpacities
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.profileCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
internal fun ProfileTotalWordsCard(
    totalWordCount: Int,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val cardShape = RoundedCornerShape(WordPracticeRadii.xl)
    val orbColor = colors.goalTrack.copy(alpha = WordPracticeOpacities.homeGoalTrackDecoration)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .profileCard()
            .clip(cardShape)
            .background(colors.goalBg),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val diameter = WordPracticeDimens.profileTotalWordsDecorationSize.toPx()
            val radius = diameter / 2f
            val offsetX = WordPracticeDimens.profileTotalWordsDecorationOffsetX.toPx()
            val offsetY = WordPracticeDimens.profileTotalWordsDecorationOffsetY.toPx()
            val centerX = size.width - radius + offsetX
            val centerY = offsetY + radius
            drawCircle(
                color = orbColor,
                radius = radius,
                center = Offset(centerX, centerY),
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(WordPracticeDimens.profileTotalWordsCardPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(WordPracticeDimens.profileTotalWordsContentGap),
        ) {
            Box(
                modifier = Modifier
                    .size(WordPracticeDimens.profileStatIconContainer)
                    .clip(CircleShape)
                    .background(colors.primary, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                WordPracticeProfileTotalWordsIcon(tint = colors.profileTotalWordsIconTint)
            }
            Column {
                Text(
                    text = strings.profileTotalWordsLabel,
                    style = WordPracticeTypography.profileStatLabel,
                )
                Text(
                    text = totalWordCount.toString(),
                    modifier = Modifier.padding(top = WordPracticeDimens.profileTotalWordsLabelToValueGap),
                    style = WordPracticeTypography.profileStatValue,
                )
            }
        }
    }
}