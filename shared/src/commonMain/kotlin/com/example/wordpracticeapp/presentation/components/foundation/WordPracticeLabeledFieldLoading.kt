package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii

@Composable
fun WordPracticeLabeledFieldLoading(
    modifier: Modifier = Modifier,
    labelWidth: Dp = WordPracticeDimens.addWordLoadingLabelWidth,
    labelHeight: Dp = WordPracticeDimens.addWordLoadingLabelHeight,
    fieldHeight: Dp = WordPracticeDimens.fieldHeight,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        WordPracticeShimmerLineLoading(width = labelWidth, height = labelHeight)
        WordPracticeShimmerBone(
            modifier = Modifier
                .padding(top = WordPracticeDimens.labelFieldGap)
                .fillMaxWidth()
                .height(fieldHeight),
            shape = RoundedCornerShape(WordPracticeRadii.pill),
        )
    }
}