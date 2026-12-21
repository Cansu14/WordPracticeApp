package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.searchField
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun WordPracticeIconTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    leadingIcon: @Composable (tint: androidx.compose.ui.graphics.Color) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isError: Boolean = false,
    errorMessage: String? = null,
    helperText: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    passwordHidden: Boolean = false,
    trailingContent: (@Composable () -> Unit)? = null,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    val colors = WordPracticeTheme.colors
    val isFocused by interactionSource.collectIsFocusedAsState()
    val shape = RoundedCornerShape(WordPracticeRadii.pill)
    val borderColor = when {
        isError -> colors.favorite
        isFocused -> colors.primary
        else -> colors.border
    }
    val visualTransformation = if (passwordHidden) {
        PasswordVisualTransformation()
    } else {
        VisualTransformation.None
    }
    val (fieldValue, onFieldValueChange) = rememberImeSafeTextFieldValue(value, onValueChange)
    Column(modifier = modifier.fillMaxWidth()) {
        WordPracticeFieldLabel(
            text = label,
            modifier = Modifier.padding(bottom = WordPracticeDimens.labelFieldGap),
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .then(if (isFocused) Modifier.padding(WordPracticeDimens.focusRingWidth) else Modifier),
        ) {
            if (isFocused) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(WordPracticeDimens.fieldHeight)
                        .border(WordPracticeDimens.focusRingWidth, colors.primaryContainer, shape),
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(WordPracticeDimens.fieldHeight)
                    .searchField()
                    .clip(shape)
                    .background(if (enabled) colors.surface else colors.surfaceAlt, shape)
                    .border(WordPracticeDimens.fieldBorderWidth, borderColor, shape)
                    .padding(
                        start = WordPracticeDimens.fieldHorizontalPadding,
                        end = if (trailingContent != null) {
                            WordPracticeDimens.loginFieldTrailingPaddingEnd
                        } else {
                            WordPracticeDimens.fieldHorizontalPadding
                        },
                    ),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                leadingIcon(colors.text2)
                BasicTextField(
                    value = fieldValue,
                    onValueChange = onFieldValueChange,
                    enabled = enabled,
                    singleLine = true,
                    textStyle = WordPracticeTypography.fieldInput.copy(color = colors.text1),
                    cursorBrush = SolidColor(colors.primary),
                    visualTransformation = visualTransformation,
                    keyboardOptions = keyboardOptions,
                    keyboardActions = keyboardActions,
                    interactionSource = interactionSource,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = WordPracticeDimens.loginIconGap)
                        .heightIn(min = WordPracticeDimens.touchMin),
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
                trailingContent?.invoke()
            }
        }
        when {
            isError && errorMessage != null -> {
                Text(
                    text = errorMessage,
                    modifier = Modifier.padding(top = WordPracticeDimens.labelFieldGap),
                    style = WordPracticeTypography.fieldLabel,
                    color = colors.favorite,
                )
            }

            helperText != null -> {
                Text(
                    text = helperText,
                    modifier = Modifier.padding(
                        top = WordPracticeDimens.registerFieldHintTop,
                        start = WordPracticeDimens.registerFieldHintStart,
                    ),
                    style = WordPracticeTypography.fieldHint,
                )
            }
        }
    }
}