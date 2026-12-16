package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Immutable
data class WordPracticeSegmentedItem(
    val label: String,
    val leading: (@Composable () -> Unit)? = null,
    val labelContent: (@Composable (textStyle: TextStyle, color: Color) -> Unit)? = null,
)

@Composable
fun WordPracticeSegmentedControl(
    segments: List<WordPracticeSegmentedItem>,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    segmentLabelStyle: TextStyle = WordPracticeTypography.profileSegmentLabel,
    trackBackgroundColor: Color? = null,
    selectedSegmentLabelStyle: TextStyle? = null,
    unselectedSegmentLabelStyle: TextStyle? = null,
    trackHeight: Dp = WordPracticeDimens.profileSegmentedHeight,
    segmentIconSlot: Dp = WordPracticeDimens.profileSegmentIconSlot,
) {
    val colors = WordPracticeTheme.colors
    val trackFill = trackBackgroundColor ?: colors.surfaceAlt
    val selectedLabelStyle = selectedSegmentLabelStyle ?: segmentLabelStyle
    val unselectedLabelStyle = unselectedSegmentLabelStyle ?: segmentLabelStyle
    val trackShape = RoundedCornerShape(WordPracticeRadii.pill)
    Row(
        modifier = modifier
            .height(trackHeight)
            .clip(trackShape)
            .background(trackFill)
            .border(
                width = WordPracticeDimens.fieldBorderWidth,
                color = colors.border,
                shape = trackShape,
            )
            .padding(WordPracticeSpacing.space1),
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1),
    ) {
        segments.forEachIndexed { index, segment ->
            val selected = index == selectedIndex
            val segmentShape = RoundedCornerShape(WordPracticeRadii.pill)
            val interactionSource = remember(segment.label) { MutableInteractionSource() }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(segmentShape)
                    .then(
                        if (selected) {
                            Modifier.background(colors.primary)
                        } else {
                            Modifier
                        },
                    )
                    .wordPracticePressScale(interactionSource)
                    .semantics {
                        this.selected = selected
                    }
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        role = Role.Tab,
                        onClick = { onSelectedIndexChange(index) },
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    segment.leading?.let { leading ->
                        Box(
                            modifier = Modifier.size(segmentIconSlot),
                            contentAlignment = Alignment.Center,
                        ) {
                            leading()
                        }
                    }
                    val labelStyle = if (selected) selectedLabelStyle else unselectedLabelStyle
                    val labelColor = if (selected) colors.onPrimary else colors.text2
                    if (segment.labelContent != null) {
                        segment.labelContent(labelStyle, labelColor)
                    } else {
                        Text(
                            text = segment.label,
                            modifier = Modifier.padding(
                                start = if (segment.leading != null) WordPracticeSpacing.space1 else 0.dp,
                            ),
                            style = labelStyle,
                            color = labelColor,
                        )
                    }
                }
            }
        }
    }
}