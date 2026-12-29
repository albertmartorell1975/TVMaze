package com.albertmartorell.tvmaze.usecases

import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.domain.model.Result
import com.albertmartorell.tvmaze.domain.model.Show
import com.albertmartorell.tvmaze.domain.repository.ShowRepository
import javax.inject.Inject

class GetShowDetailUseCase @Inject constructor(
    private val showRepository: ShowRepository,
) {
    suspend operator fun invoke(showId: Int): Result<Show, DomainError> =
        showRepository.getShowById(showId)
}
