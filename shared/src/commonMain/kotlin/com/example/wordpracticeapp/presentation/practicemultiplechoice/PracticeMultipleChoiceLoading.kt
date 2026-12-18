package com.example.wordpracticeapp.presentation.practicemultiplechoice

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayLoading
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayLoadingLayout

@Composable
fun PracticeMultipleChoiceLoading(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PracticeGameplayLoading(
        onBackClick = onBackClick,
        layout = PracticeGameplayLoadingLayout.MultipleChoice,
        modifier = modifier,
    )
}

@Preview(name = "Multiple choice loading — light", showBackground = true)
@Composable
private fun PracticeMultipleChoiceLoadingPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeMultipleChoiceLoading(onBackClick = {})
    }
}

@Preview(name = "Multiple choice loading — light", showBackground = true)
@Composable
private fun PracticeMultipleChoiceLoadingDarkPreview() {
    PracticePreviewTheme(dark = true) {
        PracticeMultipleChoiceLoading(onBackClick = {})
    }
}