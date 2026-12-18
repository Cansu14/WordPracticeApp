package com.example.wordpracticeapp.presentation.practice.gameplay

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
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens

@Composable
fun WordPracticeGameplayArrowIcon(
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = WordPracticeDimens.loginIconSize,
) {
    Icon(
        imageVector = gameplayArrowIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(size),
    )
}

@Composable
fun WordPracticeGameplayHintIcon(
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = WordPracticeDimens.practiceGameplayHintIconSize,
) {
    Icon(
        imageVector = gameplayHintIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(size),
    )
}

@Composable
fun WordPracticeGameplayRestartIcon(
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = WordPracticeDimens.loginIconSize,
) {
    Icon(
        imageVector = gameplayRestartIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(size),
    )
}

@Composable
fun WordPracticeGameplayDashIcon(
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = WordPracticeDimens.practiceGameplayStatusIconSize,
) {
    Icon(
        imageVector = gameplayDashIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(size),
    )
}

private const val GAMEPLAY_STROKE = 2f

private fun ImageVector.Builder.gameplayStrokePath(
    block: androidx.compose.ui.graphics.vector.PathBuilder.() -> Unit,
) {
    path(
        fill = SolidColor(Color.Transparent),
        fillAlpha = 0f,
        stroke = SolidColor(Color.Black),
        strokeLineWidth = GAMEPLAY_STROKE,
        strokeLineCap = StrokeCap.Round,
        strokeLineJoin = StrokeJoin.Round,
        pathFillType = PathFillType.NonZero,
    ) {
        block()
    }
}

private val gameplayArrowIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "GameplayArrow",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        gameplayStrokePath {
            moveTo(5f, 12f)
            lineTo(19f, 12f)
            moveTo(13f, 6f)
            lineTo(19f, 12f)
            lineTo(13f, 18f)
        }
    }.build()
}

private val gameplayHintIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "GameplayHint",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        gameplayStrokePath {
            moveTo(9f, 18f)
            horizontalLineTo(15f)
            moveTo(10f, 21f)
            horizontalLineTo(14f)
            moveTo(12f, 3f)
            arcToRelative(6f, 6f, 0f, false, true, 4f, 10.5f)
            curveToRelative(-0.8f, 0.7f, -1.2f, 1.6f, -1.2f, 2.5f)
            horizontalLineTo(9.2f)
            curveToRelative(0f, -0.9f, -0.4f, -1.8f, -1.2f, -2.5f)
            arcTo(6f, 6f, 0f, false, true, 12f, 3f)
            close()
        }
    }.build()
}

private val gameplayRestartIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "GameplayRestart",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        gameplayStrokePath {
            moveTo(4.5f, 12f)
            arcToRelative(7.5f, 7.5f, 0f, true, true, 2.2f, 5.3f)
            moveTo(4.5f, 16.5f)
            verticalLineTo(12f)
            horizontalLineTo(9f)
        }
    }.build()
}

private val gameplayDashIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "GameplayDash",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        gameplayStrokePath {
            moveTo(6f, 12f)
            horizontalLineTo(18f)
        }
    }.build()
}
