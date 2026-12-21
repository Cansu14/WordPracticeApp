package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.text.input.VisualTransformation
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.searchField
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun WordPracticeTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    enabled: Boolean = true,
    isError: Boolean = false,
    errorMessage: String? = null,
    singleLine: Boolean = true,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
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
    val (fieldValue, onFieldValueChange) = rememberImeSafeTextFieldValue(value, onValueChange)
    Column(modifier = modifier.fillMaxWidth()) {
        if (label != null) {
            WordPracticeFieldLabel(
                text = label,
                modifier = Modifier.padding(bottom = WordPracticeDimens.labelFieldGap),
            )
        }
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
            BasicTextField(
                value = fieldValue,
                onValueChange = onFieldValueChange,
                enabled = enabled,
                singleLine = singleLine,
                textStyle = WordPracticeTypography.fieldInput.copy(color = colors.text1),
                cursorBrush = SolidColor(colors.primary),
                visualTransformation = visualTransformation,
                keyboardOptions = keyboardOptions,
                keyboardActions = keyboardActions,
                interactionSource = interactionSource,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(WordPracticeDimens.fieldHeight)
                    .searchField()
                    .clip(shape)
                    .background(if (enabled) colors.surface else colors.surfaceAlt, shape)
                    .border(WordPracticeDimens.fieldBorderWidth, borderColor, shape)
                    .padding(horizontal = WordPracticeDimens.fieldHorizontalPadding),
                decorationBox = { innerTextField ->
                    Box(contentAlignment = Alignment.CenterStart) {
                        if (fieldValue.text.isEmpty() && placeholder != null) {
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
        if (isError && errorMessage != null) {
            Text(
                text = errorMessage,
                modifier = Modifier.padding(top = WordPracticeDimens.labelFieldGap),
                style = WordPracticeTypography.fieldLabel,
                color = colors.favorite,
            )
        }
    }
}