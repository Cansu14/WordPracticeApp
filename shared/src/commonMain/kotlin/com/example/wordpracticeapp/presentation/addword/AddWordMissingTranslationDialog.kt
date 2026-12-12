package com.example.wordpracticeapp.presentation.addword

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun AddWordMissingTranslationDialog(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = strings.addWordMissingTranslationTitle,
                style = WordPracticeTypography.loginTitle,
                color = colors.text1,
            )
        },
        text = {
            Text(
                text = strings.addWordMissingTranslationMessage,
                style = WordPracticeTypography.loginSubtitle,
                color = colors.text2,
            )
        },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(
                    text = strings.addWordMissingTranslationConfirm,
                    style = WordPracticeTypography.buttonPrimary,
                    color = colors.primary,
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    text = strings.addWordMissingTranslationDismiss,
                    style = WordPracticeTypography.buttonPrimary,
                    color = colors.text2,
                )
            }
        },
        containerColor = colors.surface,
    )
}

@Preview
@Composable
private fun AddWordMissingTranslationDialogPreview() {
    WordPracticeTheme {
        androidx.compose.runtime.CompositionLocalProvider(
            LocalUiStrings provides uiStrings(UiLanguage.Turkish),
        ) {
            AddWordMissingTranslationDialog(onConfirm = {}, onDismiss = {})
        }
    }
}