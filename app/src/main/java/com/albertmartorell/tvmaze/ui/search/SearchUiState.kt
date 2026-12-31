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
