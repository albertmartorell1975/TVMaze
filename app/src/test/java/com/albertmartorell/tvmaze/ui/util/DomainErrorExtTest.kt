package com.albertmartorell.tvmaze.ui.util

import com.albertmartorell.tvmaze.R
import com.albertmartorell.tvmaze.domain.model.DomainError
import org.junit.Assert.assertEquals
import org.junit.Test

class DomainErrorExtTest {

    @Test
    fun domainErrors_mapToDistinctSpanishTitleAndMessageResources() {
        val expected = listOf(
            DomainError.NetworkUnavailable to (
                R.string.error_network_title to R.string.error_network_message
                ),
            DomainError.RateLimited to (
                R.string.error_rate_limited_title to R.string.error_rate_limited_message
                ),
            DomainError.ServerError to (
                R.string.error_server_title to R.string.error_server_message
                ),
            DomainError.NotFound to (
                R.string.error_not_found_title to R.string.error_not_found_message
                ),
            DomainError.Unknown to (
                R.string.error_unknown_title to R.string.error_unknown_message
                ),
        )

        val titles = expected.map { (error, pair) ->
            val mapped = error.toTitleUiText()
            assertEquals(UiText.StringResource(pair.first), mapped)
            mapped
        }
        val messages = expected.map { (error, pair) ->
            val mapped = error.toUiText()
            assertEquals(UiText.StringResource(pair.second), mapped)
            mapped
        }

        assertEquals(expected.size, titles.toSet().size)
        assertEquals(expected.size, messages.toSet().size)
    }
}
