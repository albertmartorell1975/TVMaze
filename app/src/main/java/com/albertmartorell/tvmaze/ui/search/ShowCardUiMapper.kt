package com.albertmartorell.tvmaze.ui.search

import com.albertmartorell.tvmaze.domain.model.Show
import java.util.Locale

private const val SUBTITLE_SEPARATOR = " · "

internal fun Show.toCardUiModel(): ShowCardUiModel = ShowCardUiModel(
    id = id,
    name = name,
    imageUrl = imageUrl.orEmpty(),
    ratingLabel = rating?.let { String.format(Locale.US, "%.1f", it) }.orEmpty(),
    subtitle = listOfNotNull(
        genres.firstOrNull()?.takeIf(String::isNotBlank),
        premieredYear?.takeIf(String::isNotBlank),
    ).joinToString(SUBTITLE_SEPARATOR),
)
