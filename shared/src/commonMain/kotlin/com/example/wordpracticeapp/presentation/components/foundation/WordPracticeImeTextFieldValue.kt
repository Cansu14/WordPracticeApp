package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue

/**
 * Local [TextFieldValue] synced to an external MVI string so IME composition
 * (Turkish ı/ü/ö/ş/ğ/ç, …) is not dropped on each state echo.
 */
@Composable
internal fun rememberImeSafeTextFieldValue(
    value: String,
    onValueChange: (String) -> Unit,
): Pair<TextFieldValue, (TextFieldValue) -> Unit> {
    var fieldValue by remember {
        mutableStateOf(TextFieldValue(text = value, selection = TextRange(value.length)))
    }
    LaunchedEffect(value) {
        if (value != fieldValue.text) {
            fieldValue = TextFieldValue(text = value, selection = TextRange(value.length))
        }
    }
    return fieldValue to { next ->
        fieldValue = next
        onValueChange(next.text)
    }
}
