package com.albertmartorell.tvmaze.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

/**
 * Root Material 3 dark theme configured with the fixed TVMaze palette,
 * accessible typography (`>= 12.sp`), and component shapes.
 */
@Composable
fun TVMazeTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = TVMazeDarkColorScheme,
        typography = TVMazeTypography,
        shapes = TVMazeShapes,
        content = content,
    )
}
