package com.albertmartorell.tvmaze.ui.search.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.toArgb
import coil3.ColorImage
import coil3.annotation.ExperimentalCoilApi
import coil3.compose.AsyncImagePreviewHandler
import coil3.compose.LocalAsyncImagePreviewHandler
import com.albertmartorell.tvmaze.ui.search.ShowCardUiModel
import com.albertmartorell.tvmaze.ui.theme.TVMazeSurfaceBorder
import com.albertmartorell.tvmaze.ui.theme.TVMazeTheme

@OptIn(ExperimentalCoilApi::class)
internal val previewAsyncImageHandler = AsyncImagePreviewHandler {
    ColorImage(color = TVMazeSurfaceBorder.toArgb())
}

internal val previewShows = listOf(
    ShowCardUiModel(
        id = 169,
        name = "Breaking Bad",
        imageUrl = "https://preview.invalid/breaking-bad.jpg",
        ratingLabel = "9.2",
        subtitle = "Drama · 2008",
    ),
    ShowCardUiModel(
        id = 541,
        name = "Prison Break",
        imageUrl = "https://preview.invalid/prison-break.jpg",
        ratingLabel = "8.4",
        subtitle = "Acción · 2005",
    ),
    ShowCardUiModel(
        id = 17861,
        name = "Dark",
        imageUrl = "",
        ratingLabel = "",
        subtitle = "Ciencia ficción · 2017",
    ),
    ShowCardUiModel(
        id = 526,
        name = "Breakout Kings",
        imageUrl = "https://preview.invalid/breakout-kings.jpg",
        ratingLabel = "7.3",
        subtitle = "Crimen · 2011",
    ),
)

@OptIn(ExperimentalCoilApi::class)
@Composable
internal fun SearchPreviewContainer(
    content: @Composable (SharedTransitionScope, AnimatedVisibilityScope) -> Unit,
) {
    TVMazeTheme {
        CompositionLocalProvider(LocalAsyncImagePreviewHandler provides previewAsyncImageHandler) {
            SharedTransitionLayout {
                AnimatedVisibility(visible = true) {
                    content(this@SharedTransitionLayout, this@AnimatedVisibility)
                }
            }
        }
    }
}
