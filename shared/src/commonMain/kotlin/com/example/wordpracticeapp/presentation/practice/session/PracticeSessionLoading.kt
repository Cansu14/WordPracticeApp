package com.example.wordpracticeapp.presentation.practice.session

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayLoading
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayLoadingLayout

@Composable
internal fun PracticeSessionLoading(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    challengeMode: PracticeChallengeMode? = null,
) {
    PracticeGameplayLoading(
        onBackClick = onBackClick,
        layout = challengeMode.toGameplayLoadingLayout(),
        modifier = modifier,
    )
}

private fun PracticeChallengeMode?.toGameplayLoadingLayout(): PracticeGameplayLoadingLayout =
    when (this) {
        PracticeChallengeMode.Writing -> PracticeGameplayLoadingLayout.Writing
        PracticeChallengeMode.CardOnly -> PracticeGameplayLoadingLayout.CardOnly
        PracticeChallengeMode.MultipleChoice,
        null,
        -> PracticeGameplayLoadingLayout.MultipleChoice
    }

@Preview(name = "Practice session loading MC — light", showBackground = true)
@Composable
private fun PracticeSessionLoadingPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeSessionLoading(
            onBackClick = {},
            challengeMode = PracticeChallengeMode.MultipleChoice,
        )
    }
}
