package com.albertmartorell.tvmaze.testing

import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.domain.model.Result
import com.albertmartorell.tvmaze.domain.model.Show
import com.albertmartorell.tvmaze.domain.repository.ShowRepository
import kotlin.coroutines.cancellation.CancellationException

internal class FakeShowRepository : ShowRepository {
    val startedQueries: MutableList<String> = mutableListOf()
    val cancelledQueries: MutableList<String> = mutableListOf()
    var onSearch: suspend (String) -> Result<List<Show>, DomainError> = {
        Result.Success(emptyList())
    }
    var detailResult: Result<Show, DomainError> = Result.Error(DomainError.NotFound)

    override suspend fun searchShows(query: String): Result<List<Show>, DomainError> {
        startedQueries.add(query)
        return try {
            onSearch(query)
        } catch (e: CancellationException) {
            cancelledQueries.add(query)
            throw e
        }
    }

    override suspend fun getShowById(showId: Int): Result<Show, DomainError> = detailResult
}
