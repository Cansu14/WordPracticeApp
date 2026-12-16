package com.example.wordpracticeapp.presentation.filtercards.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeLanguageDirectionArrowIcon
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.filterCardsLanguageSegmentFrom
import com.example.wordpracticeapp.presentation.i18n.filterCardsLanguageSegmentTo
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing

@Composable
internal fun FilterCardsLanguageDirectionSegmentLabel(
    direction: PracticeLanguageDirection,
    style: TextStyle,
    color: Color,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1),
    ) {
        Text(
            text = strings.filterCardsLanguageSegmentFrom(direction),
            style = style,
            color = color,
        )
        WordPracticeLanguageDirectionArrowIcon(tint = color)
        Text(
            text = strings.filterCardsLanguageSegmentTo(direction),
            style = style,
            color = color,
        )
    }
}