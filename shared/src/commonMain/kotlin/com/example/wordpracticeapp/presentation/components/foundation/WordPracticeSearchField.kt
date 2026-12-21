package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.searchField
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun WordPracticeSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    searchContentDescription: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    val colors = WordPracticeTheme.colors
    val isFocused by interactionSource.collectIsFocusedAsState()
    val shape = RoundedCornerShape(WordPracticeRadii.pill)
    val borderColor = if (isFocused) colors.primary else colors.border
    val (fieldValue, onFieldValueChange) = rememberImeSafeTextFieldValue(value, onValueChange)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .then(if (isFocused) Modifier.padding(WordPracticeDimens.focusRingWidth) else Modifier),
    ) {
        if (isFocused) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .border(WordPracticeDimens.focusRingWidth, colors.primaryContainer, shape),
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(WordPracticeDimens.searchHeight)
                .searchField()
                .clip(shape)
                .background(colors.wordsSearchFieldBackground)
                .border(WordPracticeDimens.fieldBorderWidth, borderColor, shape)
                .padding(horizontal = WordPracticeDimens.fieldHorizontalPadding),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            WordPracticeSearchIcon(
                tint = colors.text2,
                modifier = Modifier.size(WordPracticeDimens.wordsSearchIconSize),
            )
            BasicTextField(
                value = fieldValue,
                onValueChange = onFieldValueChange,
                enabled = enabled,
                singleLine = true,
                textStyle = if (fieldValue.text.isNotEmpty()) {
                    WordPracticeTypography.wordsSearchQuery
                } else {
                    WordPracticeTypography.fieldInput.copy(color = colors.text1)
                },
                cursorBrush = SolidColor(colors.primary),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = keyboardActions,
                interactionSource = interactionSource,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = WordPracticeDimens.loginIconGap)
                    .semantics { contentDescription = searchContentDescription },
                decorationBox = { innerTextField ->
                    Box(contentAlignment = Alignment.CenterStart) {
                        if (fieldValue.text.isEmpty()) {
                            Text(
                                text = placeholder,
                                style = WordPracticeTypography.fieldInput,
                                color = colors.text2,
                            )
                        }
                        innerTextField()
                    }
                },
            )
        }
    }
}