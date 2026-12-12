package com.example.wordpracticeapp.presentation.addword

import androidx.compose.runtime.Composable
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeConfirmDialog
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings

@Composable
fun AddWordMissingTranslationDialog(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    val strings = LocalUiStrings.current
    WordPracticeConfirmDialog(
        title = strings.addWordMissingTranslationTitle,
        message = strings.addWordMissingTranslationMessage,
        confirmLabel = strings.addWordMissingTranslationConfirm,
        cancelLabel = strings.addWordMissingTranslationDismiss,
        onConfirm = onConfirm,
        onDismiss = onDismiss,
    )
}