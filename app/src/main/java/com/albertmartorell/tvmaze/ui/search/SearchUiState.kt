package com.albertmartorell.tvmaze.ui.search

import com.albertmartorell.tvmaze.domain.model.DomainError

/**
 * Hybrid UI state for the search screen pairing mutually exclusive content
 * with additive loading and synchronization-error flags.
 */
data class SearchUiState(
    val content: SearchContent = SearchContent.EmptyInitial,
    val isLoading: Boolean = false,
    val syncError: DomainError? = null,
)

/**
 * Mutually exclusive primary states rendered by the search screen.
 */
sealed interface SearchContent {
    data object EmptyInitial : SearchContent
    data class Results(val shows: List<ShowCardUiModel>) : SearchContent
    data class EmptyNoResults(val query: String) : SearchContent
    data class FullscreenError(val error: DomainError) : SearchContent
}

/**
 * Display-ready show card model with non-nullable, default-free fields.
 * Empty strings denote optional attributes omitted by TVMaze.
 */
data class ShowCardUiModel(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val ratingLabel: String,
    val subtitle: String,
)
