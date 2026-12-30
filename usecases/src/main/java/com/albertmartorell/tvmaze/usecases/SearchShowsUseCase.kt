package com.albertmartorell.tvmaze.usecases

import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.domain.model.QueryNormalizer
import com.albertmartorell.tvmaze.domain.model.Result
import com.albertmartorell.tvmaze.domain.model.Show
import com.albertmartorell.tvmaze.domain.repository.ShowRepository
import javax.inject.Inject

/**
 * Normalizes raw search input and skips repository calls when the query is below `QueryNormalizer.MIN_LENGTH`.
 */
class SearchShowsUseCase @Inject constructor(
    private val showRepository: ShowRepository,
) {
    suspend operator fun invoke(query: String): Result<List<Show>, DomainError> {
        val normalizedQuery = QueryNormalizer.normalize(query)
        if (!QueryNormalizer.isSearchable(normalizedQuery)) {
            return Result.Success(emptyList())
        }
        return showRepository.searchShows(normalizedQuery)
    }
}
