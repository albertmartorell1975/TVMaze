package com.albertmartorell.tvmaze.ui.search

import com.albertmartorell.tvmaze.domain.model.Show
import java.util.Locale

private const val SUBTITLE_SEPARATOR = " · "
private const val RATING_FORMAT = "%.1f"

internal fun Show.toCardUiModel(): ShowCardUiModel = ShowCardUiModel(
    id = id,
    name = name,
    imageUrl = imageUrl.orEmpty(),
    ratingLabel = rating?.let { String.format(Locale.US, RATING_FORMAT, it) }.orEmpty(),
    subtitle = listOfNotNull(
        genres.firstOrNull()?.takeIf(String::isNotBlank),
        premieredYear?.takeIf(String::isNotBlank),
    ).joinToString(SUBTITLE_SEPARATOR),
)
