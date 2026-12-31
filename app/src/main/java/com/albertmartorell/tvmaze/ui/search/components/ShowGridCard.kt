package com.albertmartorell.tvmaze.ui.search.components

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.albertmartorell.tvmaze.R
import com.albertmartorell.tvmaze.ui.navigation.ShowPosterSharedElementKey
import com.albertmartorell.tvmaze.ui.search.ShowCardUiModel
import com.albertmartorell.tvmaze.ui.theme.TVMazeThemePreview

private const val GRID_COLUMNS = 2
private const val POSTER_ASPECT_RATIO = 2f / 3f
private const val RATING_BADGE_ALPHA = 0.85f
private const val PLACEHOLDER_ICON_ALPHA = 0.5f
private const val SHOW_CARD_CONTENT_TYPE = "show_card"

@Composable
internal fun ShowResultsGrid(
    shows: List<ShowCardUiModel>,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onShowClick: (Int) -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
) {
    val gridState = rememberLazyGridState()

    LazyVerticalGrid(
        columns = GridCells.Fixed(GRID_COLUMNS),
        modifier = modifier,
        state = gridState,
        contentPadding = contentPadding,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(
            items = shows,
            key = { it.id },
            contentType = { SHOW_CARD_CONTENT_TYPE },
        ) { show ->
            ShowGridCard(
                show = show,
                sharedTransitionScope = sharedTransitionScope,
                animatedVisibilityScope = animatedVisibilityScope,
                onClick = { onShowClick(show.id) },
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
internal fun ShowGridCard(
    show: ShowCardUiModel,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val posterShape = MaterialTheme.shapes.medium
    val posterContentDescription = stringResource(R.string.cd_show_poster, show.name)

    Surface(
        onClick = onClick,
        modifier = modifier.minimumInteractiveComponentSize(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            with(sharedTransitionScope) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(POSTER_ASPECT_RATIO)
                        .sharedElement(
                            sharedContentState = rememberSharedContentState(
                                key = ShowPosterSharedElementKey(show.id),
                            ),
                            animatedVisibilityScope = animatedVisibilityScope,
                            clipInOverlayDuringTransition = OverlayClip(posterShape),
                        )
                        .clip(posterShape)
                        .background(MaterialTheme.colorScheme.surfaceContainerHighest),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_tvmaze_brand),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(
                            alpha = PLACEHOLDER_ICON_ALPHA,
                        ),
                        modifier = Modifier.size(40.dp),
                    )
                    if (show.imageUrl.isNotBlank()) {
                        AsyncImage(
                            model = show.imageUrl,
                            contentDescription = posterContentDescription,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    if (show.ratingLabel.isNotBlank()) {
                        RatingBadge(
                            ratingLabel = show.ratingLabel,
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(8.dp),
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = show.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                if (show.subtitle.isNotBlank()) {
                    Text(
                        text = show.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@Composable
private fun RatingBadge(
    ratingLabel: String,
    modifier: Modifier = Modifier,
) {
    val badgeContentDescription = stringResource(R.string.cd_show_rating, ratingLabel)

    Surface(
        modifier = modifier.clearAndSetSemantics {
            contentDescription = badgeContentDescription
        },
        shape = MaterialTheme.shapes.extraLarge,
        color = MaterialTheme.colorScheme.background.copy(alpha = RATING_BADGE_ALPHA),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_star),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(14.dp),
            )
            Text(
                text = ratingLabel,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
            )
        }
    }
}

@TVMazeThemePreview
@Composable
private fun ShowGridCardPreview() {
    SearchPreviewContainer { sharedTransitionScope, animatedVisibilityScope ->
        Box(
            modifier = Modifier
                .width(180.dp)
                .padding(12.dp),
        ) {
            ShowGridCard(
                show = previewShows.first(),
                sharedTransitionScope = sharedTransitionScope,
                animatedVisibilityScope = animatedVisibilityScope,
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
