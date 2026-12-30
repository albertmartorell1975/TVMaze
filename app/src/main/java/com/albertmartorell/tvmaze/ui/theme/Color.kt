package com.albertmartorell.tvmaze.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color

val TVMazePrimary = Color(0xFF3C948B)
val TVMazePrimaryLight = Color(0xFF57B8AE)
val TVMazeBackground = Color(0xFF121619)
val TVMazeSurface = Color(0xFF1C2228)
val TVMazeSurfaceBorder = Color(0xFF2C353D)
val TVMazeTextPrimary = Color(0xFFF1F5F7)
val TVMazeTextSecondary = Color(0xFF9AA6B2)
val TVMazeError = Color(0xFFE05A5A)
val TVMazeErrorSurface = Color(0xFF251A1C)
val TVMazeRatingStar = Color(0xFFF2C94C)

internal val TVMazeDarkColorScheme = darkColorScheme(
    primary = TVMazePrimary,
    onPrimary = TVMazeBackground,
    primaryContainer = TVMazePrimaryLight,
    onPrimaryContainer = TVMazeBackground,
    secondary = TVMazePrimaryLight,
    onSecondary = TVMazeBackground,
    tertiary = TVMazeRatingStar,
    onTertiary = TVMazeBackground,
    background = TVMazeBackground,
    onBackground = TVMazeTextPrimary,
    surface = TVMazeSurface,
    onSurface = TVMazeTextPrimary,
    surfaceVariant = TVMazeSurface,
    onSurfaceVariant = TVMazeTextSecondary,
    surfaceContainerLowest = TVMazeBackground,
    surfaceContainerLow = TVMazeBackground,
    surfaceContainer = TVMazeSurface,
    surfaceContainerHigh = TVMazeSurface,
    surfaceContainerHighest = TVMazeSurfaceBorder,
    outline = TVMazeSurfaceBorder,
    outlineVariant = TVMazeSurfaceBorder,
    error = TVMazeError,
    onError = TVMazeBackground,
    errorContainer = TVMazeErrorSurface,
    onErrorContainer = TVMazeTextPrimary,
)
