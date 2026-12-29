package com.albertmartorell.tvmaze.domain.model

/**
 * Canonical trimmed and lowercased query representation shared across cache keys and search checks.
 * Values shorter than `MIN_LENGTH` must not trigger repository requests.
 */
@JvmInline
value class NormalizedQuery private constructor(val value: String) {
    val isSearchable: Boolean
        get() = value.length >= MIN_LENGTH

    companion object {
        const val MIN_LENGTH: Int = 2

        fun from(rawQuery: String): NormalizedQuery =
            NormalizedQuery(rawQuery.trim().lowercase())
    }
}
