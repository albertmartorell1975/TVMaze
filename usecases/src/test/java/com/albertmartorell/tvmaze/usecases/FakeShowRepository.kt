package com.albertmartorell.tvmaze.usecases

import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.domain.model.Result
import com.albertmartorell.tvmaze.domain.model.Show
import com.albertmartorell.tvmaze.domain.repository.ShowRepository

internal class FakeShowRepository : ShowRepository {
    val recordedQueries: MutableList<String> = mutableListOf()
    var searchResult: Result<List<Show>, DomainError> = Result.Success(emptyList())
    var detailResult: Result<Show, DomainError> = Result.Error(DomainError.NotFound)

    override suspend fun searchShows(query: String): Result<List<Show>, DomainError> {
        recordedQueries.add(query)
        return searchResult
    }

    override suspend fun getShowById(showId: Int): Result<Show, DomainError> = detailResult
}
