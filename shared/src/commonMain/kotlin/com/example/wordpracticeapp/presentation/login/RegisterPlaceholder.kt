package com.example.wordpracticeapp.presentation.login

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenScaffold
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings

@Composable
internal fun RegisterPlaceholder(modifier: Modifier = Modifier) {
    val strings = LocalUiStrings.current
    WordPracticeScreenScaffold(modifier = modifier) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            androidx.compose.material3.Text(
                text = strings.loginCreateAccountLabel,
                color = com.example.wordpracticeapp.presentation.theme.WordPracticeTheme.colors.text2,
            )
        }
    }
}