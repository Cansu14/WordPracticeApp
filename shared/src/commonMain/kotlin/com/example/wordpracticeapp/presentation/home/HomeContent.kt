package com.example.wordpracticeapp.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun HomeContent(
    onStartPractice: () -> Unit,
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    startPracticeLabel: String,
) {
    val colors = WordPracticeTheme.colors
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = title,
            color = colors.ink,
            style = androidx.compose.material3.MaterialTheme.typography.headlineMedium,
            modifier = Modifier.fillMaxWidth(),
        )
        Text(
            text = subtitle,
            color = colors.ink2,
            style = androidx.compose.material3.MaterialTheme.typography.bodyLarge,
            modifier = Modifier.fillMaxWidth(),
        )
        Button(
            onClick = onStartPractice,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colors.accent,
                contentColor = colors.onAccent,
            ),
        ) {
            Text(startPracticeLabel)
        }
    }
}

@Preview
@Composable
private fun HomeContentPreview() {
    val strings = uiStrings(UiLanguage.English)
    WordPracticeTheme {
        HomeContent(
            onStartPractice = {},
            title = strings.homeTitle,
            subtitle = strings.homeSubtitle,
            startPracticeLabel = strings.homeStartPracticeLabel,
        )
    }
}