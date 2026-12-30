package com.albertmartorell.tvmaze.data.repository

import com.albertmartorell.tvmaze.data.FakeTimeProvider
import com.albertmartorell.tvmaze.data.FakeTvMazeApi
import com.albertmartorell.tvmaze.data.cache.InMemoryShowCache
import com.albertmartorell.tvmaze.data.network.model.SearchShowResultDto
import com.albertmartorell.tvmaze.data.network.model.ShowDto
import com.albertmartorell.tvmaze.data.network.model.ShowImageDto
import com.albertmartorell.tvmaze.data.network.model.ShowRatingDto
import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.domain.model.Result
import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.SerializationException
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response

class ShowRepositoryImplTest {

    @Test
    fun searchShows_cacheHitWithinTtlAndRefreshesAfterExpiration() = runTest {
        val timeProvider = FakeTimeProvider(currentTimeMillis = 0L)
        val api = FakeTvMazeApi()
        val repository = ShowRepositoryImpl(api = api, cache = InMemoryShowCache(timeProvider))

        api.searchHandler = { listOf(SearchShowResultDto(show = sampleShowDto(id = 169, name = "Breaking Bad"))) }

        val first = repository.searchShows("  Breaking Bad ")
        assertTrue(first is Result.Success)
        assertEquals("breaking bad", api.lastSearchQuery)
        assertEquals(1, api.searchCallCount)
        assertEquals("Breaking Bad", (first as Result.Success).data.single().name)

        timeProvider.advanceBy(179_999L)
        val cached = repository.searchShows("breaking bad")
        assertTrue(cached is Result.Success)
        assertEquals(1, api.searchCallCount)
        assertEquals("Breaking Bad", (cached as Result.Success).data.single().name)

        api.searchHandler = { listOf(SearchShowResultDto(show = sampleShowDto(id = 169, name = "Breaking Bad (Updated)"))) }
        timeProvider.advanceBy(1L)
        val refreshed = repository.searchShows("breaking bad")
        assertTrue(refreshed is Result.Success)
        assertEquals(2, api.searchCallCount)
        assertEquals("Breaking Bad (Updated)", (refreshed as Result.Success).data.single().name)
    }

    @Test
    fun getShowById_usesCachedShowAndFallsBackToNetworkWhenMissingOrExpired() = runTest {
        val timeProvider = FakeTimeProvider(currentTimeMillis = 0L)
        val api = FakeTvMazeApi()
        val repository = ShowRepositoryImpl(api = api, cache = InMemoryShowCache(timeProvider))

        api.searchHandler = { listOf(SearchShowResultDto(show = sampleShowDto(id = 1, name = "Cached Show"))) }
        api.detailHandler = { id -> sampleShowDto(id = id, name = "Remote Show $id") }

        repository.searchShows("cached")
        val fromSearchCache = repository.getShowById(1)
        assertTrue(fromSearchCache is Result.Success)
        assertEquals("Cached Show", (fromSearchCache as Result.Success).data.name)
        assertEquals(0, api.detailCallCount)

        val remoteFetch = repository.getShowById(99)
        assertTrue(remoteFetch is Result.Success)
        assertEquals("Remote Show 99", (remoteFetch as Result.Success).data.name)
        assertEquals(1, api.detailCallCount)
        assertEquals(99, api.lastDetailShowId)

        timeProvider.advanceBy(179_999L)
        val reusedDetail = repository.getShowById(99)
        assertTrue(reusedDetail is Result.Success)
        assertEquals(1, api.detailCallCount)

        api.detailHandler = { id -> sampleShowDto(id = id, name = "Refreshed Show $id") }
        timeProvider.advanceBy(1L)
        val expiredDetail = repository.getShowById(99)
        assertTrue(expiredDetail is Result.Success)
        assertEquals("Refreshed Show 99", (expiredDetail as Result.Success).data.name)
        assertEquals(2, api.detailCallCount)
    }

    @Test
    fun searchAndDetail_mapTechnicalFailuresAndRethrowCancellation() = runTest {
        val timeProvider = FakeTimeProvider(currentTimeMillis = 0L)
        val api = FakeTvMazeApi()
        val repository = ShowRepositoryImpl(api = api, cache = InMemoryShowCache(timeProvider))

        val failureCases = listOf(
            IOException("No internet") to DomainError.NetworkUnavailable,
            httpException(429) to DomainError.RateLimited,
            httpException(404) to DomainError.NotFound,
            httpException(500) to DomainError.ServerError,
            SerializationException("Bad JSON") to DomainError.Unknown,
        )

        failureCases.forEach { (exception, expectedError) ->
            api.searchHandler = { throw exception }
            api.detailHandler = { throw exception }

            val searchResult = repository.searchShows("dark")
            val detailResult = repository.getShowById(42)
            assertEquals(Result.Error(expectedError), searchResult)
            assertEquals(Result.Error(expectedError), detailResult)
        }

        // Errors must not be cached: call detail before search so search indexing cannot mask a detail miss.
        api.searchHandler = { listOf(SearchShowResultDto(show = sampleShowDto(id = 42, name = "Dark"))) }
        api.detailHandler = { id -> sampleShowDto(id = id, name = "Dark") }
        assertTrue(repository.getShowById(42) is Result.Success)
        assertTrue(repository.searchShows("dark") is Result.Success)
        assertEquals(failureCases.size + 1, api.detailCallCount)
        assertEquals(failureCases.size + 1, api.searchCallCount)

        api.searchHandler = { throw CancellationException("search cancelled") }
        api.detailHandler = { throw CancellationException("detail cancelled") }
        val searchCancelled = try {
            repository.searchShows("another query")
            false
        } catch (_: CancellationException) {
            true
        }
        val detailCancelled = try {
            repository.getShowById(777)
            false
        } catch (_: CancellationException) {
            true
        }
        assertTrue(searchCancelled)
        assertTrue(detailCancelled)
    }

    private fun httpException(code: Int): HttpException {
        val body = "".toResponseBody("application/json".toMediaType())
        return HttpException(Response.error<Any>(code, body))
    }

    private fun sampleShowDto(id: Int, name: String): ShowDto = ShowDto(
        id = id,
        name = name,
        image = ShowImageDto(
            medium = "https://img.example/$id-med.jpg",
            original = "https://img.example/$id-orig.jpg",
        ),
        rating = ShowRatingDto(average = 8.9),
        genres = listOf("Drama"),
        status = "Ended",
        premiered = "2008-01-20",
        summary = "<p>Summary for $name</p>",
    )
}
