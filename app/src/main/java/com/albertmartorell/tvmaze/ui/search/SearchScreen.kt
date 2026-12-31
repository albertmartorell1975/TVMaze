package com.albertmartorell.tvmaze.ui.search

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.ColorImage
import coil3.annotation.ExperimentalCoilApi
import coil3.compose.AsyncImagePreviewHandler
import coil3.compose.LocalAsyncImagePreviewHandler
import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.ui.theme.TVMazeDevicePreview
import com.albertmartorell.tvmaze.ui.theme.TVMazeSurfaceBorder
import com.albertmartorell.tvmaze.ui.theme.TVMazeTheme
import com.albertmartorell.tvmaze.ui.theme.TVMazeThemePreview

/**
 * Stateful entry point for the TV show search screen wired to SearchViewModel
 * and SharedTransitionScope for Hero poster transitions to detail.
 */
@Composable
fun SearchScreen(
    onShowClick: (Int) -> Unit,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
    modifier: Modifier = Modifier,
    viewModel: SearchViewModel = hiltViewModel(),
) {
    val query by viewModel.query.collectAsStateWithLifecycle()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    SearchScreenContent(
        query = query,
        uiState = uiState,
        sharedTransitionScope = sharedTransitionScope,
        animatedVisibilityScope = animatedVisibilityScope,
        onQueryChange = viewModel::onQueryChange,
        onClearQuery = viewModel::onClearQuery,
        onRetry = viewModel::onRetry,
        onShowClick = onShowClick,
        modifier = modifier,
    )
}

/**
 * Stateless UI for the TV show search screen rendering the header bar,
 * two-column results grid, empty/error states, and floating sync-error banner.
 */
@Composable
fun SearchScreenContent(
    query: String,
    uiState: SearchUiState,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onQueryChange: (String) -> Unit,
    onClearQuery: () -> Unit,
    onRetry: () -> Unit,
    onShowClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val layoutDirection = LocalLayoutDirection.current
    val hasResults = uiState.content is SearchContent.Results

    val dismissKeyboard: () -> Unit = {
        focusManager.clearFocus()
        keyboardController?.hide()
    }

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            SearchHeaderSection(
                query = query,
                showInlineLoading = uiState.isLoading && hasResults,
                onQueryChange = onQueryChange,
                onClearQuery = onClearQuery,
                onSearchSubmit = dismissKeyboard,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .windowInsetsPadding(
                        WindowInsets.safeDrawing.only(
                            WindowInsetsSides.Top + WindowInsetsSides.Horizontal,
                        ),
                    ),
            )
        },
        bottomBar = {
            val syncError = uiState.syncError
            if (hasResults && syncError != null) {
                SearchSyncErrorBanner(
                    error = syncError,
                    onRetry = onRetry,
                    modifier = Modifier
                        .fillMaxWidth()
                        .windowInsetsPadding(
                            WindowInsets.safeDrawing.only(
                                WindowInsetsSides.Bottom + WindowInsetsSides.Horizontal,
                            ),
                        )
                        .padding(16.dp),
                )
            }
        },
    ) { innerPadding ->
        val startInset = innerPadding.calculateStartPadding(layoutDirection)
        val endInset = innerPadding.calculateEndPadding(layoutDirection)
        val topInset = innerPadding.calculateTopPadding()
        val bottomInset = innerPadding.calculateBottomPadding()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .consumeWindowInsets(innerPadding),
        ) {
            if (uiState.isLoading && !hasResults) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            } else {
                when (val content = uiState.content) {
                    SearchContent.EmptyInitial -> SearchEmptyInitialView(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 24.dp, vertical = 24.dp),
                    )
                    is SearchContent.EmptyNoResults -> SearchEmptyNoResultsView(
                        query = content.query,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 24.dp, vertical = 24.dp),
                    )
                    is SearchContent.FullscreenError -> SearchFullscreenErrorView(
                        error = content.error,
                        onRetry = onRetry,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 24.dp, vertical = 24.dp),
                    )
                    is SearchContent.Results -> {
                        val gridBottomPadding = bottomInset +
                            if (uiState.syncError != null) 0.dp else 16.dp

                        // Reset scroll to index 0 only when the result list changes.
                        key(content.shows) {
                            ShowResultsGrid(
                                shows = content.shows,
                                sharedTransitionScope = sharedTransitionScope,
                                animatedVisibilityScope = animatedVisibilityScope,
                                onShowClick = { showId ->
                                    dismissKeyboard()
                                    onShowClick(showId)
                                },
                                contentPadding = PaddingValues(
                                    start = startInset + 16.dp,
                                    end = endInset + 16.dp,
                                    top = 8.dp,
                                    bottom = gridBottomPadding,
                                ),
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(top = topInset),
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalCoilApi::class)
private val previewAsyncImageHandler = AsyncImagePreviewHandler {
    ColorImage(color = TVMazeSurfaceBorder.toArgb())
}

private val previewShows = listOf(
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
private fun SearchPreviewShell(
    query: String,
    uiState: SearchUiState,
) {
    TVMazeTheme {
        CompositionLocalProvider(LocalAsyncImagePreviewHandler provides previewAsyncImageHandler) {
            SharedTransitionLayout {
                AnimatedVisibility(visible = true) {
                    SearchScreenContent(
                        query = query,
                        uiState = uiState,
                        sharedTransitionScope = this@SharedTransitionLayout,
                        animatedVisibilityScope = this@AnimatedVisibility,
                        onQueryChange = {},
                        onClearQuery = {},
                        onRetry = {},
                        onShowClick = {},
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }
        }
    }
}

@TVMazeThemePreview
@TVMazeDevicePreview
@Composable
private fun SearchScreenEmptyInitialPreview() {
    SearchPreviewShell(
        query = "",
        uiState = SearchUiState(),
    )
}

@TVMazeThemePreview
@TVMazeDevicePreview
@Composable
private fun SearchScreenResultsPreview() {
    SearchPreviewShell(
        query = "Breaking",
        uiState = SearchUiState(
            content = SearchContent.Results(previewShows),
        ),
    )
}

@TVMazeThemePreview
@TVMazeDevicePreview
@Composable
private fun SearchScreenEmptyNoResultsPreview() {
    SearchPreviewShell(
        query = "zzzzzz",
        uiState = SearchUiState(
            content = SearchContent.EmptyNoResults("zzzzzz"),
        ),
    )
}

@TVMazeThemePreview
@TVMazeDevicePreview
@Composable
private fun SearchScreenFullscreenErrorPreview() {
    SearchPreviewShell(
        query = "Breaking",
        uiState = SearchUiState(
            content = SearchContent.FullscreenError(DomainError.NetworkUnavailable),
        ),
    )
}

@TVMazeThemePreview
@TVMazeDevicePreview
@Composable
private fun SearchScreenSyncErrorPreview() {
    SearchPreviewShell(
        query = "Dark",
        uiState = SearchUiState(
            content = SearchContent.Results(previewShows),
            syncError = DomainError.NetworkUnavailable,
        ),
    )
}
