package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

/** Bottom prompt + link row on Login / Create account (stays pinned, not centered with form). */
@Composable
fun WordPracticeAuthFooterPrompt(
    prompt: String,
    linkLabel: String,
    linkEnabled: Boolean,
    onLinkClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(
                start = WordPracticeDimens.screenHorizontal,
                end = WordPracticeDimens.screenHorizontal,
                bottom = WordPracticeDimens.loginFooterBottom,
            )
            .heightIn(min = WordPracticeDimens.touchMin),
        horizontalArrangement = Arrangement.spacedBy(
            WordPracticeDimens.loginFooterPromptLinkGap,
            Alignment.CenterHorizontally,
        ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = prompt,
            style = WordPracticeTypography.loginFooterPrompt,
        )
        Box(
            modifier = Modifier
                .heightIn(min = WordPracticeDimens.touchMin)
                .clickable(
                    enabled = linkEnabled,
                    role = Role.Button,
                    onClick = onLinkClick,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = linkLabel,
                style = WordPracticeTypography.loginFooterLink,
            )
        }
    }
}
