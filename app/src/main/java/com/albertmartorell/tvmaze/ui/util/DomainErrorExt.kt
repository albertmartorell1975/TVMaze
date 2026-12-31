package com.albertmartorell.tvmaze.ui.util

import com.albertmartorell.tvmaze.R
import com.albertmartorell.tvmaze.domain.model.DomainError

/**
 * Maps a domain error to its localized Spanish title resource wrapper.
 */
fun DomainError.toTitleUiText(): UiText = when (this) {
    DomainError.NetworkUnavailable -> UiText.StringResource(R.string.error_network_title)
    DomainError.RateLimited -> UiText.StringResource(R.string.error_rate_limited_title)
    DomainError.ServerError -> UiText.StringResource(R.string.error_server_title)
    DomainError.NotFound -> UiText.StringResource(R.string.error_not_found_title)
    DomainError.Unknown -> UiText.StringResource(R.string.error_unknown_title)
}

/**
 * Maps a domain error to its localized Spanish message resource wrapper.
 */
fun DomainError.toUiText(): UiText = when (this) {
    DomainError.NetworkUnavailable -> UiText.StringResource(R.string.error_network_message)
    DomainError.RateLimited -> UiText.StringResource(R.string.error_rate_limited_message)
    DomainError.ServerError -> UiText.StringResource(R.string.error_server_message)
    DomainError.NotFound -> UiText.StringResource(R.string.error_not_found_message)
    DomainError.Unknown -> UiText.StringResource(R.string.error_unknown_message)
}
