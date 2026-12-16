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
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens

private const val TAB_STROKE = 1.8f
private const val EMPHASIZED_STROKE = 2.35f

@Composable
fun WordPracticeSearchIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = searchIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier,
    )
}

@Composable
fun WordPracticeFabAddIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = fabAddIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(28.dp),
    )
}

@Composable
fun WordPracticeBackChevronIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = backChevronIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier,
    )
}

@Composable
fun WordPracticeLanguageDirectionArrowIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = languageDirectionArrowIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.filterCardsLanguageDirectionArrowSize),
    )
}

@Composable
fun WordPracticeCategorySettingsIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = categorySettingsIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(20.dp),
    )
}

@Composable
fun WordPracticeFilterCardsIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = filterCardsIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier,
    )
}

@Composable
fun WordPracticePlayIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = playIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.practiceHeroFilterIconSize),
    )
}

@Composable
fun WordPracticePlusIcon(
    tint: Color,
    modifier: Modifier = Modifier,
    emphasized: Boolean = false,
) {
    Icon(
        imageVector = if (emphasized) plusIconEmphasized else plusIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier,
    )
}

@Composable
fun WordPracticeMinusIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = minusIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(20.dp),
    )
}

@Composable
fun WordPracticeTrashIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = trashIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(18.dp),
    )
}

@Composable
fun WordPracticeTabHomeIcon(tint: Color, filled: Boolean, modifier: Modifier = Modifier) {
    Icon(
        imageVector = if (filled) tabHomeFilledIcon else tabHomeOutlineIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(24.dp),
    )
}

@Composable
fun WordPracticeTabWordsIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = tabWordsIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(24.dp),
    )
}

/** Profile “Total words” stat — same stroke book icon as the Words tab. */
@Composable
fun WordPracticeProfileTotalWordsIcon(tint: Color, modifier: Modifier = Modifier) {
    WordPracticeTabWordsIcon(
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.profileTotalWordsIconSize),
    )
}

@Composable
fun WordPracticeTabPracticeIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = tabPracticeIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(24.dp),
    )
}

@Composable
fun WordPracticeTabProfileIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = tabProfileIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(24.dp),
    )
}

private fun ImageVector.Builder.strokeTabPath(
    strokeWidth: Float = TAB_STROKE,
    block: androidx.compose.ui.graphics.vector.PathBuilder.() -> Unit,
) {
    path(
        fill = SolidColor(Color.Transparent),
        fillAlpha = 0f,
        stroke = SolidColor(Color.Black),
        strokeLineWidth = strokeWidth,
        strokeLineCap = StrokeCap.Round,
        strokeLineJoin = StrokeJoin.Round,
        pathFillType = PathFillType.NonZero,
    ) {
        block()
    }
}

private val searchIcon: ImageVector by lazy {
    ImageVector.Builder(name = "Search", defaultWidth = 24.dp, defaultHeight = 24.dp, viewportWidth = 24f, viewportHeight = 24f).apply {
        strokeTabPath {
            moveTo(15.25f, 10.75f)
            arcTo(4.75f, 4.75f, 0f, false, true, 6.25f, 10.75f)
            arcTo(4.75f, 4.75f, 0f, false, true, 15.25f, 10.75f)
            moveTo(14.5f, 14.5f)
            lineTo(17.75f, 17.75f)
        }
    }.build()
}

private val fabAddIcon: ImageVector by lazy {
    ImageVector.Builder(name = "FabAdd", defaultWidth = 24.dp, defaultHeight = 24.dp, viewportWidth = 24f, viewportHeight = 24f).apply {
        path(
            fill = SolidColor(Color.Transparent),
            fillAlpha = 0f,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 2.6f,
            strokeLineCap = StrokeCap.Round,
            pathFillType = PathFillType.NonZero,
        ) {
            moveTo(12f, 5f)
            verticalLineTo(19f)
            moveTo(5f, 12f)
            horizontalLineTo(19f)
        }
    }.build()
}

private val languageDirectionArrowIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "LanguageDirectionArrow",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        strokeTabPath(strokeWidth = EMPHASIZED_STROKE) {
            moveTo(5f, 12f)
            lineTo(19f, 12f)
            moveTo(13f, 6f)
            lineTo(19f, 12f)
            lineTo(13f, 18f)
        }
    }.build()
}

private val backChevronIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "BackChevron",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        path(
            fill = SolidColor(Color.Transparent),
            fillAlpha = 0f,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 2f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            pathFillType = PathFillType.NonZero,
        ) {
            moveTo(15f, 6f)
            lineTo(9f, 12f)
            lineTo(15f, 18f)
        }
    }.build()
}

private val playIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "Play",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            pathFillType = PathFillType.EvenOdd,
        ) {
            moveTo(8.5f, 5.5f)
            lineTo(18.5f, 12f)
            lineTo(8.5f, 18.5f)
            close()
        }
    }.build()
}

private val filterCardsIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "FilterCards",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        strokeTabPath {
            moveTo(4f, 8f)
            horizontalLineTo(20f)
            moveTo(4f, 16f)
            horizontalLineTo(20f)
        }
        path(
            fill = SolidColor(Color.Black),
            stroke = null,
            pathFillType = PathFillType.EvenOdd,
        ) {
            moveTo(9f, 8f)
            arcTo(2.25f, 2.25f, 0f, true, true, 9.01f, 8f)
            close()
            moveTo(15f, 16f)
            arcTo(2.25f, 2.25f, 0f, true, true, 15.01f, 16f)
            close()
        }
    }.build()
}

private val categorySettingsIcon: ImageVector by lazy {
    ImageVector.Builder(name = "CategorySettings", defaultWidth = 24.dp, defaultHeight = 24.dp, viewportWidth = 24f, viewportHeight = 24f).apply {
        strokeTabPath {
            moveTo(4f, 7f)
            horizontalLineTo(14f)
            moveTo(18f, 7f)
            horizontalLineTo(20f)
            moveTo(4f, 17f)
            horizontalLineTo(6f)
            moveTo(10f, 17f)
            horizontalLineTo(20f)
            moveTo(16f, 7f)
            arcTo(2f, 2f, 0f, true, true, 16.01f, 7f)
            moveTo(8f, 17f)
            arcTo(2f, 2f, 0f, true, true, 8.01f, 17f)
        }
    }.build()
}

private val plusIcon: ImageVector by lazy {
    ImageVector.Builder(name = "Plus", defaultWidth = 24.dp, defaultHeight = 24.dp, viewportWidth = 24f, viewportHeight = 24f).apply {
        strokeTabPath {
            moveTo(12f, 5f)
            verticalLineTo(19f)
            moveTo(5f, 12f)
            horizontalLineTo(19f)
        }
    }.build()
}

private val plusIconEmphasized: ImageVector by lazy {
    ImageVector.Builder(name = "PlusEmphasized", defaultWidth = 24.dp, defaultHeight = 24.dp, viewportWidth = 24f, viewportHeight = 24f).apply {
        strokeTabPath(strokeWidth = EMPHASIZED_STROKE) {
            moveTo(12f, 5f)
            verticalLineTo(19f)
            moveTo(5f, 12f)
            horizontalLineTo(19f)
        }
    }.build()
}

private val minusIcon: ImageVector by lazy {
    ImageVector.Builder(name = "Minus", defaultWidth = 24.dp, defaultHeight = 24.dp, viewportWidth = 24f, viewportHeight = 24f).apply {
        strokeTabPath {
            moveTo(5f, 12f)
            horizontalLineTo(19f)
        }
    }.build()
}

private val trashIcon: ImageVector by lazy {
    ImageVector.Builder(name = "Trash", defaultWidth = 24.dp, defaultHeight = 24.dp, viewportWidth = 24f, viewportHeight = 24f).apply {
        strokeTabPath {
            moveTo(4f, 7f)
            horizontalLineTo(20f)
            moveTo(10f, 11f)
            verticalLineTo(17f)
            moveTo(14f, 11f)
            verticalLineTo(17f)
            moveTo(6f, 7f)
            lineTo(7f, 19f)
            arcTo(2f, 2f, 0f, false, false, 9f, 21f)
            horizontalLineTo(15f)
            arcTo(2f, 2f, 0f, false, false, 17f, 19f)
            lineTo(18f, 7f)
            moveTo(9f, 7f)
            verticalLineTo(4f)
            horizontalLineTo(15f)
            verticalLineTo(7f)
        }
    }.build()
}

private val tabHomeFilledIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "TabHomeFilled",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        path(
            fill = SolidColor(Color.Black),
            stroke = SolidColor(Color.Black),
            strokeLineWidth = TAB_STROKE,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            pathFillType = PathFillType.NonZero,
        ) {
            moveTo(4f, 11.5f)
            lineTo(12f, 4f)
            lineTo(20f, 11.5f)
            verticalLineTo(20f)
            arcTo(1f, 1f, 0f, false, true, 19f, 21f)
            horizontalLineTo(15f)
            verticalLineTo(15f)
            horizontalLineTo(9f)
            verticalLineTo(21f)
            horizontalLineTo(5f)
            arcTo(1f, 1f, 0f, false, true, 4f, 20f)
            close()
        }
    }.build()
}

private val tabHomeOutlineIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "TabHomeOutline",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        strokeTabPath {
            moveTo(4f, 11.5f)
            lineTo(12f, 4f)
            lineTo(20f, 11.5f)
            verticalLineTo(20f)
            arcTo(1f, 1f, 0f, false, true, 19f, 21f)
            horizontalLineTo(15f)
            verticalLineTo(15f)
            horizontalLineTo(9f)
            verticalLineTo(21f)
            horizontalLineTo(5f)
            arcTo(1f, 1f, 0f, false, true, 4f, 20f)
            close()
        }
    }.build()
}

private val tabWordsIcon: ImageVector by lazy {
    ImageVector.Builder(name = "TabWords", defaultWidth = 24.dp, defaultHeight = 24.dp, viewportWidth = 24f, viewportHeight = 24f).apply {
        strokeTabPath {
            moveTo(5f, 4f)
            horizontalLineTo(15f)
            arcTo(3f, 3f, 0f, false, true, 18f, 7f)
            verticalLineTo(20f)
            horizontalLineTo(8f)
            arcTo(3f, 3f, 0f, false, true, 5f, 17f)
            close()
        }
        strokeTabPath {
            moveTo(5f, 17f)
            arcTo(3f, 3f, 0f, false, true, 8f, 14f)
            horizontalLineTo(18f)
        }
    }.build()
}

private val tabPracticeIcon: ImageVector by lazy {
    ImageVector.Builder(name = "TabPractice", defaultWidth = 24.dp, defaultHeight = 24.dp, viewportWidth = 24f, viewportHeight = 24f).apply {
        strokeTabPath {
            moveTo(5.5f, 7f)
            horizontalLineTo(13.5f)
            arcTo(2.5f, 2.5f, 0f, false, true, 16f, 9.5f)
            verticalLineTo(17.5f)
            arcTo(2.5f, 2.5f, 0f, false, true, 13.5f, 20f)
            horizontalLineTo(5.5f)
            arcTo(2.5f, 2.5f, 0f, false, true, 3f, 17.5f)
            verticalLineTo(9.5f)
            arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 7f)
            close()
        }
        strokeTabPath {
            moveTo(8f, 4f)
            horizontalLineTo(19f)
            arcTo(2f, 2f, 0f, false, true, 21f, 6f)
            verticalLineTo(17f)
        }
    }.build()
}

private val tabProfileIcon: ImageVector by lazy {
    ImageVector.Builder(name = "TabProfile", defaultWidth = 24.dp, defaultHeight = 24.dp, viewportWidth = 24f, viewportHeight = 24f).apply {
        strokeTabPath {
            moveTo(12f, 4f)
            arcTo(4f, 4f, 0f, false, true, 16f, 8f)
            arcTo(4f, 4f, 0f, false, true, 12f, 12f)
            arcTo(4f, 4f, 0f, false, true, 8f, 8f)
            arcTo(4f, 4f, 0f, false, true, 12f, 4f)
            close()
        }
        strokeTabPath {
            moveTo(4f, 21f)
            arcTo(8f, 8f, 0f, false, true, 20f, 21f)
        }
    }.build()
}