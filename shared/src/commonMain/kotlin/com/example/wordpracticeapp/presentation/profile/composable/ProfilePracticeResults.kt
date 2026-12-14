package com.example.wordpracticeapp.presentation.profile.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileCheckIcon
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileCrossIcon
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.profilePracticePercentLabel
import com.example.wordpracticeapp.presentation.profile.viewmodel.hasPracticeAnswers
import com.example.wordpracticeapp.presentation.profile.viewmodel.practiceCorrectBarWeight
import com.example.wordpracticeapp.presentation.profile.viewmodel.practiceWrongBarWeight
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.profilePracticeResultsCardShadow
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
internal fun ProfilePracticeResultsSection(
    practiceCorrectCount: Int,
    practiceWrongCount: Int,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val hasAnswers = hasPracticeAnswers(practiceCorrectCount, practiceWrongCount)
    ProfilePracticeResultsCard(modifier = modifier) {
        Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3)) {
            Column(verticalArrangement = Arrangement.spacedBy(WordPracticeDimens.profilePracticeTitleToBarGap)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    CompositionLocalProvider(LocalTextStyle provides TextStyle()) {
                        Text(
                            text = strings.profilePracticeResultsTitle,
                            style = WordPracticeTypography.profilePracticeResultsTitle,
                        )
                    }
                    Text(
                        text = strings.profilePracticePercentLabel(
                            practiceCorrectCount,
                            practiceWrongCount,
                        ),
                        style = WordPracticeTypography.profilePracticePercent,
                    )
                }
                ProfilePracticeResultBar(
                    hasPracticeAnswers = hasAnswers,
                    correctWeight = practiceCorrectBarWeight(practiceCorrectCount, practiceWrongCount),
                    wrongWeight = practiceWrongBarWeight(practiceCorrectCount, practiceWrongCount),
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                ProfilePracticeStatRow(
                    count = practiceCorrectCount,
                    suffix = strings.profilePracticeCorrectSuffix,
                    icon = {
                        WordPracticeProfileCheckIcon(tint = colors.success)
                    },
                )
                ProfilePracticeStatRow(
                    count = practiceWrongCount,
                    suffix = strings.profilePracticeWrongSuffix,
                    icon = {
                        WordPracticeProfileCrossIcon(tint = colors.favorite)
                    },
                )
            }
        }
    }
}

@Composable
private fun ProfilePracticeResultsCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = modifier
            .padding(vertical = WordPracticeSpacing.space1)
            .profilePracticeResultsCardShadow(),
    ) {
        ProfileOutlinedCard(
            modifier = Modifier.fillMaxWidth(),
            padding = PaddingValues(WordPracticeDimens.profileCardPadding),
            content = content,
        )
    }
}

@Composable
private fun ProfilePracticeStatRow(
    count: Int,
    suffix: String,
    icon: @Composable () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
        verticalAlignment = Alignment.Bottom,
    ) {
        Box(
            modifier = Modifier
                .offset(y = WordPracticeDimens.profilePracticeStatIconOffsetY)
                .size(WordPracticeDimens.profilePracticeStatIconSize),
            contentAlignment = Alignment.Center,
        ) {
            icon()
        }
        Text(
            text = count.toString(),
            style = WordPracticeTypography.profilePracticeStatCount,
        )
        Text(
            text = suffix,
            style = WordPracticeTypography.profilePracticeStatSuffix,
        )
    }
}

@Composable
private fun ProfilePracticeResultBar(
    hasPracticeAnswers: Boolean,
    correctWeight: Float,
    wrongWeight: Float,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val trackShape = RoundedCornerShape(WordPracticeRadii.pill)
    if (!hasPracticeAnswers) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(WordPracticeDimens.profilePracticeBarHeight)
                .clip(trackShape)
                .background(colors.ringTrack),
        )
        return
    }
    val segmentShape = RoundedCornerShape(WordPracticeRadii.pill)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(WordPracticeDimens.profilePracticeBarHeight)
            .clip(trackShape)
            .background(colors.ringTrack),
        horizontalArrangement = Arrangement.spacedBy(WordPracticeDimens.profilePracticeBarSegmentGap),
    ) {
        Box(
            modifier = Modifier
                .weight(correctWeight)
                .fillMaxHeight()
                .clip(segmentShape)
                .background(colors.success),
        )
        Box(
            modifier = Modifier
                .weight(wrongWeight)
                .fillMaxHeight()
                .clip(segmentShape)
                .background(colors.favorite),
        )
    }
}