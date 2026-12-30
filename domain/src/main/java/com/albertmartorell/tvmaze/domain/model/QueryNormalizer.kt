package com.albertmartorell.tvmaze.domain.model

/**
 * Centralizes query normalization and minimum searchable length shared across use cases and cache keys.
 */
object QueryNormalizer {
    const val MIN_LENGTH: Int = 2

    fun normalize(rawQuery: String): String = rawQuery.trim().lowercase()

    fun isSearchable(normalizedQuery: String): Boolean =
        normalizedQuery.length >= MIN_LENGTH
}
