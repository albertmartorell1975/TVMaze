package com.albertmartorell.tvmaze.ui.search.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.albertmartorell.tvmaze.R
import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.ui.theme.TVMazeAccessibilityPreview
import com.albertmartorell.tvmaze.ui.theme.TVMazeTheme
import com.albertmartorell.tvmaze.ui.theme.TVMazeThemePreview
import com.albertmartorell.tvmaze.ui.util.toUiText

private const val LARGE_FONT_SCALE_THRESHOLD = 1.5f

@Composable
internal fun SearchSyncErrorBanner(
    error: DomainError,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val stackVertically = LocalDensity.current.fontScale >= LARGE_FONT_SCALE_THRESHOLD

    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.errorContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error),
        shadowElevation = 6.dp,
    ) {
        if (stackVertically) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                SyncErrorMessageRow(
                    error = error,
                    modifier = Modifier.fillMaxWidth(),
                )
                RetryBannerButton(
                    onRetry = onRetry,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                SyncErrorMessageRow(
                    error = error,
                    modifier = Modifier.weight(1f),
                )
                RetryBannerButton(onRetry = onRetry)
            }
        }
    }
}

@Composable
private fun SyncErrorMessageRow(
    error: DomainError,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_warning),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier.size(24.dp),
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = stringResource(R.string.search_sync_error_title),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onErrorContainer,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = error.toUiText().asString(),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun RetryBannerButton(
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onRetry,
        modifier = modifier.heightIn(min = 48.dp),
        shape = MaterialTheme.shapes.extraLarge,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
        ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
    ) {
        Text(
            text = stringResource(R.string.action_retry),
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@TVMazeThemePreview
@TVMazeAccessibilityPreview
@Composable
private fun SearchSyncErrorBannerPreview() {
    TVMazeTheme {
        SearchSyncErrorBanner(
            error = DomainError.RateLimited,
            onRetry = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
        )
    }
}
