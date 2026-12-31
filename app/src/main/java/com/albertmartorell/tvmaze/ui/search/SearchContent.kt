package com.albertmartorell.tvmaze.ui.search

import com.albertmartorell.tvmaze.domain.model.DomainError

/**
 * Mutually exclusive primary states rendered by the search screen.
 */
sealed interface SearchContent {
    data object EmptyInitial : SearchContent
    data class Results(val shows: List<ShowCardUiModel>) : SearchContent
    data class EmptyNoResults(val query: String) : SearchContent
    data class FullscreenError(val error: DomainError) : SearchContent
}
