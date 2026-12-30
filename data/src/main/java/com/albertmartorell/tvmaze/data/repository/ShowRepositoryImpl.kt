package com.albertmartorell.tvmaze.data.repository

import com.albertmartorell.tvmaze.data.cache.ShowCacheDataSource
import com.albertmartorell.tvmaze.data.mapper.toDomain
import com.albertmartorell.tvmaze.data.network.TvMazeApi
import com.albertmartorell.tvmaze.data.network.safeCall
import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.domain.model.QueryNormalizer
import com.albertmartorell.tvmaze.domain.model.Result
import com.albertmartorell.tvmaze.domain.model.Show
import com.albertmartorell.tvmaze.domain.repository.ShowRepository
import javax.inject.Inject

internal class ShowRepositoryImpl @Inject constructor(
    private val api: TvMazeApi,
    private val cache: ShowCacheDataSource,
) : ShowRepository {

    override suspend fun searchShows(query: String): Result<List<Show>, DomainError> {
        val normalizedQuery = QueryNormalizer.normalize(query)
        cache.getSearchResults(normalizedQuery)?.let { cachedShows ->
            return Result.Success(cachedShows)
        }

        val result = safeCall {
            api.searchShows(normalizedQuery).map { it.show.toDomain() }
        }
        return when (result) {
            is Result.Success -> {
                cache.putSearchResults(normalizedQuery, result.data)
                result
            }
            is Result.Error -> result
        }
    }

    override suspend fun getShowById(showId: Int): Result<Show, DomainError> {
        cache.getShowById(showId)?.let { cachedShow ->
            return Result.Success(cachedShow)
        }

        val result = safeCall {
            api.getShowById(showId).toDomain()
        }
        return when (result) {
            is Result.Success -> {
                cache.putShow(result.data)
                result
            }
            is Result.Error -> result
        }
    }
}
