package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens

private const val MODE_ICON_STROKE = 2f

private fun ImageVector.Builder.modeStrokePath(
    block: androidx.compose.ui.graphics.vector.PathBuilder.() -> Unit,
) {
    path(
        fill = SolidColor(Color.Transparent),
        fillAlpha = 0f,
        stroke = SolidColor(Color.Black),
        strokeLineWidth = MODE_ICON_STROKE,
        strokeLineCap = StrokeCap.Round,
        strokeLineJoin = StrokeJoin.Round,
        pathFillType = PathFillType.NonZero,
    ) {
        block()
    }
}

@Composable
fun WordPracticeChallengeModeIcon(
    mode: PracticeChallengeMode,
    tint: Color,
    modifier: Modifier = Modifier,
) {
    val imageVector = when (mode) {
        PracticeChallengeMode.MultipleChoice -> multipleChoiceModeIcon
        PracticeChallengeMode.Writing -> writingModeIcon
        PracticeChallengeMode.CardOnly -> cardOnlyModeIcon
    }
    Icon(
        imageVector = imageVector,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.filterCardsModeIconGraphicSize),
    )
}

private val multipleChoiceModeIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "ChallengeMultipleChoice",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        modeStrokePath {
            moveTo(8f, 6f)
            horizontalLineToRelative(13f)
        }
        modeStrokePath {
            moveTo(8f, 12f)
            horizontalLineToRelative(13f)
        }
        modeStrokePath {
            moveTo(8f, 18f)
            horizontalLineToRelative(13f)
        }
        modeStrokePath {
            moveTo(3f, 6f)
            horizontalLineToRelative(0.01f)
        }
        modeStrokePath {
            moveTo(3f, 12f)
            horizontalLineToRelative(0.01f)
        }
        modeStrokePath {
            moveTo(3f, 18f)
            horizontalLineToRelative(0.01f)
        }
    }.build()
}

private val writingModeIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "ChallengeWriting",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        modeStrokePath {
            moveTo(12f, 20f)
            horizontalLineToRelative(8f)
        }
        modeStrokePath {
            moveTo(16.5f, 3.5f)
            arcToRelative(2.12f, 2.12f, 0f, false, true, 3f, 3f)
            lineTo(7f, 19f)
            lineToRelative(-4f, 1f)
            lineToRelative(1f, -4f)
            close()
        }
    }.build()
}

private val cardOnlyModeIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "ChallengeCardOnly",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        modeStrokePath {
            moveTo(4f, 5f)
            horizontalLineToRelative(16f)
            arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
            verticalLineToRelative(10f)
            arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
            horizontalLineToRelative(-16f)
            arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
            verticalLineToRelative(-10f)
            arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
            close()
        }
        modeStrokePath {
            moveTo(8f, 9f)
            horizontalLineToRelative(8f)
        }
    }.build()
}