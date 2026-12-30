package com.albertmartorell.tvmaze.domain.repository

import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.domain.model.Result
import com.albertmartorell.tvmaze.domain.model.Show

/**
 * Domain contract for searching TV shows and fetching individual show details.
 * Implementations must map technical failures to `DomainError` and rethrow `CancellationException`.
 */
interface ShowRepository {
    suspend fun searchShows(query: String): Result<List<Show>, DomainError>
    suspend fun getShowById(showId: Int): Result<Show, DomainError>
}
