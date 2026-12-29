package com.albertmartorell.tvmaze.usecases

import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.domain.model.NormalizedQuery
import com.albertmartorell.tvmaze.domain.model.Result
import com.albertmartorell.tvmaze.domain.model.Show
import com.albertmartorell.tvmaze.domain.repository.ShowRepository
import javax.inject.Inject

/**
 * Normalizes raw search input and skips repository calls when the query is below `NormalizedQuery.MIN_LENGTH`.
 */
class SearchShowsUseCase @Inject constructor(
    private val showRepository: ShowRepository,
) {
    suspend operator fun invoke(query: String): Result<List<Show>, DomainError> {
        val normalizedQuery = NormalizedQuery.from(query)
        if (!normalizedQuery.isSearchable) {
            return Result.Success(emptyList())
        }
        return showRepository.searchShows(normalizedQuery.value)
    }
}
