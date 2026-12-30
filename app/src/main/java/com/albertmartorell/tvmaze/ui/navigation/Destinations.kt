package com.albertmartorell.tvmaze.ui.navigation

import kotlinx.serialization.Serializable

/**
 * Type-safe start destination for the TV show search screen.
 */
@Serializable
data object SearchRoute

/**
 * Type-safe ID-only destination for the TV show detail screen.
 * Keeps the backstack bundle minimal to avoid TransactionTooLargeException.
 */
@Serializable
data class DetailRoute(
    val showId: Int,
)

/**
 * Returns the canonical Hero shared-element key pairing a show card poster
 * with its detail poster.
 */
fun showPosterSharedElementKey(showId: Int): String = "show-poster-$showId"
