package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.size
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
import androidx.compose.material3.Icon
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens

private const val PROFILE_THEME_ICON_STROKE = 2f

private fun ImageVector.Builder.profileThemeStrokePath(
    strokeWidth: Float = PROFILE_THEME_ICON_STROKE,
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

@Composable
fun WordPracticeProfileBellIcon(
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Icon(
        imageVector = profileBellIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.profileNotificationsIconSize),
    )
}

@Composable
fun WordPracticeProfileEditNameIcon(
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Icon(
        imageVector = profileEditNameIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.profileEditNameIconSize),
    )
}

@Composable
fun WordPracticeProfileLogOutIcon(
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Icon(
        imageVector = profileLogOutIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.profileLogOutIconSize),
    )
}

@Composable
fun WordPracticeProfileThemeSunIcon(
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Icon(
        imageVector = profileSunIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.profileThemeSegmentIconSlot),
    )
}

@Composable
fun WordPracticeProfileThemeMoonIcon(
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Icon(
        imageVector = profileMoonIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.profileThemeSegmentIconSlot),
    )
}

@Composable
fun WordPracticeProfileThemeSystemIcon(
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Icon(
        imageVector = profileSystemIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.profileThemeSegmentIconSlot),
    )
}

@Composable
fun WordPracticeProfileCheckIcon(
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Icon(
        imageVector = profileCheckIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.profilePracticeStatIconSize),
    )
}

@Composable
fun WordPracticeProfileCrossIcon(
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Icon(
        imageVector = profileCrossIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.profilePracticeStatIconSize),
    )
}

/** Classic bell (stroke) — flared body + clapper, matches theme segment stroke weight. */
private val profileBellIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "ProfileBell",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        profileThemeStrokePath {
            moveTo(18f, 8f)
            arcTo(6f, 6f, 0f, false, false, 6f, 8f)
            curveTo(6f, 15f, 3f, 17f, 3f, 17f)
            horizontalLineToRelative(18f)
            curveTo(21f, 17f, 18f, 15f, 18f, 8f)
        }
        profileThemeStrokePath {
            moveTo(13.73f, 21f)
            arcTo(2f, 2f, 0f, false, true, 10.27f, 21f)
        }
    }.build()
}

private val profileLogOutIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "ProfileLogOut",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        path(
            fill = SolidColor(Color.Black),
            pathFillType = PathFillType.NonZero,
        ) {
            moveTo(17f, 7f)
            lineTo(15.6f, 8.4f)
            lineTo(17.2f, 10f)
            horizontalLineTo(9f)
            verticalLineTo(12f)
            horizontalLineTo(17.2f)
            lineTo(15.6f, 13.6f)
            lineTo(17f, 15f)
            lineTo(21f, 11f)
            close()
            moveTo(5f, 5f)
            horizontalLineTo(11f)
            verticalLineTo(3f)
            horizontalLineTo(5f)
            arcTo(2f, 2f, 0f, false, false, 3f, 5f)
            verticalLineTo(19f)
            arcTo(2f, 2f, 0f, false, false, 5f, 21f)
            horizontalLineTo(11f)
            verticalLineTo(19f)
            horizontalLineTo(5f)
            close()
        }
    }.build()
}

private val profileSunIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "ProfileSun",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        profileThemeStrokePath {
            moveTo(16f, 12f)
            arcTo(4f, 4f, 0f, false, true, 8f, 12f)
            arcTo(4f, 4f, 0f, false, true, 16f, 12f)
            moveTo(12f, 2f)
            verticalLineTo(4.5f)
            moveTo(12f, 19.5f)
            verticalLineTo(22f)
            moveTo(4.22f, 4.22f)
            lineTo(5.93f, 5.93f)
            moveTo(18.07f, 18.07f)
            lineTo(19.78f, 19.78f)
            moveTo(2f, 12f)
            horizontalLineTo(4.5f)
            moveTo(19.5f, 12f)
            horizontalLineTo(22f)
            moveTo(4.22f, 19.78f)
            lineTo(5.93f, 18.07f)
            moveTo(18.07f, 5.93f)
            lineTo(19.78f, 4.22f)
        }
    }.build()
}

/** Lucide-style waxing crescent (filled), tuned for 18dp profile theme segment. */
private val profileMoonIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "ProfileMoon",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        path(
            fill = SolidColor(Color.Black),
            pathFillType = PathFillType.NonZero,
        ) {
            moveTo(12f, 3f)
            arcTo(6f, 6f, 0f, false, false, 21f, 12f)
            arcTo(9f, 9f, 0f, true, true, 12f, 3f)
            close()
        }
    }.build()
}

private val profileSystemIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "ProfileSystem",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        profileThemeStrokePath {
            moveTo(8f, 3f)
            lineTo(16f, 3f)
            arcTo(2f, 2f, 0f, false, true, 18f, 5f)
            lineTo(18f, 19f)
            arcTo(2f, 2f, 0f, false, true, 16f, 21f)
            lineTo(8f, 21f)
            arcTo(2f, 2f, 0f, false, true, 6f, 19f)
            lineTo(6f, 5f)
            arcTo(2f, 2f, 0f, false, true, 8f, 3f)
            moveTo(11f, 18f)
            lineTo(13f, 18f)
        }
    }.build()
}

private val profileCheckIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "ProfileCheck",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        path(
            fill = SolidColor(Color.Black),
            pathFillType = PathFillType.NonZero,
        ) {
            moveTo(9f, 16.2f)
            lineTo(4.8f, 12f)
            lineTo(3.4f, 13.4f)
            lineTo(9f, 19f)
            lineTo(21f, 7f)
            lineTo(19.6f, 5.6f)
            close()
        }
    }.build()
}

private val profileCrossIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "ProfileCross",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        path(
            fill = SolidColor(Color.Black),
            pathFillType = PathFillType.NonZero,
        ) {
            moveTo(18.3f, 5.7f)
            lineTo(12f, 12f)
            lineTo(5.7f, 5.7f)
            lineTo(4.3f, 7.1f)
            lineTo(10.6f, 13.4f)
            lineTo(4.3f, 19.7f)
            lineTo(5.7f, 21.1f)
            lineTo(12f, 14.8f)
            lineTo(18.3f, 21.1f)
            lineTo(19.7f, 19.7f)
            lineTo(13.4f, 13.4f)
            lineTo(19.7f, 7.1f)
            close()
        }
    }.build()
}

private val profileEditNameIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "ProfileEditName",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        profileThemeStrokePath {
            moveTo(4f, 20f)
            lineTo(8.5f, 18.8f)
            lineTo(18.2f, 9.1f)
            arcTo(1.6f, 1.6f, 0f, false, false, 18.2f, 6.8f)
            lineTo(17.2f, 5.8f)
            arcTo(1.6f, 1.6f, 0f, false, false, 14.9f, 5.8f)
            lineTo(5.2f, 15.5f)
            close()
            moveTo(13.6f, 7.1f)
            lineTo(16.9f, 10.4f)
        }
    }.build()
}