package com.example.wordpracticeapp.presentation.filtercards.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.selected
import com.example.wordpracticeapp.domain.practice.PracticeCardCount
import com.example.wordpracticeapp.presentation.filtercards.FilterCardsCardCountOrder
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.domain.practice.PracticeSessionConfig
import com.example.wordpracticeapp.domain.practice.practiceLanguageDirectionFromSegmentIndex
import com.example.wordpracticeapp.domain.practice.toSegmentIndex
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCategoryChip
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCategoryChipLabelTone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeChallengeModeIcon
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSegmentedControl
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSegmentedItem
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSelectionRadioIndicator
import com.example.wordpracticeapp.presentation.components.foundation.wordPracticePressScale
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.practiceCardCountLabel
import com.example.wordpracticeapp.presentation.i18n.practiceChallengeModeLabel
import com.example.wordpracticeapp.presentation.i18n.practiceLanguageDirectionSegmentLabel
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.softCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
internal fun FilterCardsLanguageDirectionSection(
    sessionConfig: PracticeSessionConfig,
    onDirectionSelected: (PracticeLanguageDirection) -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Text(
            text = strings.practiceFilterCardsLanguageDirectionTitle,
            style = WordPracticeTypography.homePracticeTitle,
        )
        val segments = PracticeLanguageDirection.entries.map { direction ->
            WordPracticeSegmentedItem(
                label = strings.practiceLanguageDirectionSegmentLabel(direction),
                labelContent = { style, color ->
                    FilterCardsLanguageDirectionSegmentLabel(
                        direction = direction,
                        style = style,
                        color = color,
                    )
                },
            )
        }
        WordPracticeSegmentedControl(
            segments = segments,
            selectedIndex = sessionConfig.languageDirection.toSegmentIndex(),
            onSelectedIndexChange = { index ->
                onDirectionSelected(practiceLanguageDirectionFromSegmentIndex(index))
            },
            modifier = Modifier.fillMaxWidth(),
            trackBackgroundColor = colors.surface,
            trackHeight = WordPracticeDimens.filterCardsLanguageDirectionSegmentedHeight,
            unselectedSegmentLabelStyle = WordPracticeTypography.filterCardsLanguageDirectionSegmentLabel,
            selectedSegmentLabelStyle = WordPracticeTypography.filterCardsLanguageDirectionSegmentLabelSelected,
        )
    }
}

@Composable
internal fun FilterCardsChallengeModeSection(
    selectedMode: PracticeChallengeMode,
    onModeSelected: (PracticeChallengeMode) -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Text(
            text = strings.practiceFilterCardsChallengeModeTitle,
            style = WordPracticeTypography.homePracticeTitle,
        )
        Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3)) {
            PracticeChallengeMode.entries.forEach { mode ->
                FilterCardsChallengeModeRow(
                    label = strings.practiceChallengeModeLabel(mode),
                    mode = mode,
                    selected = mode == selectedMode,
                    onClick = { onModeSelected(mode) },
                )
            }
        }
    }
}

@Composable
private fun FilterCardsChallengeModeRow(
    label: String,
    mode: PracticeChallengeMode,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.lg)
    val interactionSource = remember(mode) { MutableInteractionSource() }
    val rowBackground = if (selected) colors.primaryContainer else colors.surface
    val borderColor = if (selected) colors.primary else colors.border
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = WordPracticeDimens.filterCardsModeRowMinHeight)
            .then(if (selected) Modifier else Modifier.softCard())
            .clip(shape)
            .background(rowBackground, shape)
            .border(
                width = WordPracticeDimens.fieldBorderWidth,
                color = borderColor,
                shape = shape,
            )
            .wordPracticePressScale(interactionSource)
            .semantics {
                this.selected = selected
            }
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.RadioButton,
                onClick = onClick,
            )
            .padding(
                horizontal = WordPracticeSpacing.space4,
                vertical = WordPracticeSpacing.space3,
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        val iconCircleFill = if (selected) colors.primary else colors.surfaceAlt
        val iconTint = if (selected) colors.onPrimary else colors.text2
        Box(
            modifier = Modifier
                .size(WordPracticeDimens.filterCardsModeIconCircleSize)
                .clip(CircleShape)
                .background(iconCircleFill),
            contentAlignment = Alignment.Center,
        ) {
            WordPracticeChallengeModeIcon(mode = mode, tint = iconTint)
        }
        Text(
            text = label,
            modifier = Modifier.weight(1f),
            style = WordPracticeTypography.editCategoriesRowName,
        )
        WordPracticeSelectionRadioIndicator(selected = selected)
    }
}

@Composable
internal fun FilterCardsCardCountSection(
    selectedCount: PracticeCardCount,
    onCountSelected: (PracticeCardCount) -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Text(
            text = strings.practiceFilterCardsNumberOfCardsTitle,
            style = WordPracticeTypography.homePracticeTitle,
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            FilterCardsCardCountOrder.forEach { count ->
                WordPracticeCategoryChip(
                    label = strings.practiceCardCountLabel(count),
                    selected = count == selectedCount,
                    onClick = { onCountSelected(count) },
                    unselectedLabelTone = WordPracticeCategoryChipLabelTone.Prominent,
                    contentHorizontalPadding = WordPracticeDimens.filterCardsCountChipHorizontalPadding,
                    selectedLabelStyle = WordPracticeTypography.filterCardsCountChipSelected,
                )
            }
        }
    }
}