package com.albertmartorell.tvmaze.usecases

import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.domain.model.Result
import com.albertmartorell.tvmaze.domain.model.Show
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SearchShowsUseCaseTest {

    @Test
    fun invoke_normalizesQueryAndReturnsShows() = runTest {
        val sampleShows = listOf(
            Show(
                id = 169,
                name = "Breaking Bad",
                imageUrl = "https://example.com/poster.jpg",
                rating = 9.2,
                genres = listOf("Drama", "Crime"),
                status = "Ended",
                premieredYear = "2008",
                summary = "A chemistry teacher turns to manufacturing.",
            ),
        )
        val repository = FakeShowRepository().apply {
            searchResult = Result.Success(sampleShows)
        }
        val useCase = SearchShowsUseCase(repository)

        val trimmedResult = useCase("  Breaking Bad  ")
        val minLengthResult = useCase("Ok")

        assertEquals(Result.Success(sampleShows), trimmedResult)
        assertEquals(Result.Success(sampleShows), minLengthResult)
        assertEquals(listOf("breaking bad", "ok"), repository.recordedQueries)
    }

    @Test
    fun invoke_queryShorterThanMinLength_returnsEmptyWithoutCallingRepository() = runTest {
        val repository = FakeShowRepository()
        val useCase = SearchShowsUseCase(repository)

        val invalidQueries = listOf("", "   ", "a", " a ")
        invalidQueries.forEach { rawQuery ->
            assertEquals(Result.Success(emptyList<Show>()), useCase(rawQuery))
        }
        assertTrue(repository.recordedQueries.isEmpty())
    }

    @Test
    fun invoke_repositoryError_propagatesDomainError() = runTest {
        val repository = FakeShowRepository()
        val useCase = SearchShowsUseCase(repository)

        repository.searchResult = Result.Error(DomainError.RateLimited)
        assertEquals(Result.Error(DomainError.RateLimited), useCase("dark"))

        repository.searchResult = Result.Error(DomainError.NetworkUnavailable)
        assertEquals(Result.Error(DomainError.NetworkUnavailable), useCase("dark"))
    }
}
