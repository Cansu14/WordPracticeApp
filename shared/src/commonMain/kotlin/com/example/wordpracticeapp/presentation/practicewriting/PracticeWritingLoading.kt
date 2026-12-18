package com.example.wordpracticeapp.presentation.practicewriting

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayLoading
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayLoadingLayout

@Composable
fun PracticeWritingLoading(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PracticeGameplayLoading(
        onBackClick = onBackClick,
        layout = PracticeGameplayLoadingLayout.Writing,
        modifier = modifier,
    )
}

@Preview(name = "Writing loading — light", showBackground = true)
@Composable
private fun PracticeWritingLoadingPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeWritingLoading(onBackClick = {})
    }
}

@Preview(name = "Writing loading — light", showBackground = true)
@Composable
private fun PracticeWritingLoadingDarkPreview() {
    PracticePreviewTheme(dark = true) {
        PracticeWritingLoading(onBackClick = {})
    }
}
