package com.albertmartorell.tvmaze.ui.search

import androidx.lifecycle.SavedStateHandle
import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.domain.model.Result
import com.albertmartorell.tvmaze.domain.model.Show
import com.albertmartorell.tvmaze.testing.FakeShowRepository
import com.albertmartorell.tvmaze.testing.MainDispatcherRule
import com.albertmartorell.tvmaze.usecases.SearchShowsUseCase
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val breakingBad = Show(
        id = 169,
        name = "Breaking Bad",
        imageUrl = "https://example.com/bb.jpg",
        rating = 9.2,
        genres = listOf("Drama", "Crime"),
        status = "Ended",
        premieredYear = "2008",
        summary = "Chemistry teacher.",
    )

    private val dark = Show(
        id = 17861,
        name = "Dark",
        imageUrl = "https://example.com/dark.jpg",
        rating = 8.9,
        genres = listOf("Sci-Fi", "Thriller"),
        status = "Ended",
        premieredYear = "2017",
        summary = "Time travel.",
    )

    @Test
    fun initialState_isPassive_andQueryThresholdDebounceAndNormalizationFilterCalls() =
        runTest(mainDispatcherRule.testDispatcher) {
            val repository = FakeShowRepository().apply {
                onSearch = { query ->
                    when (query) {
                        "break" -> Result.Success(listOf(breakingBad))
                        else -> Result.Success(emptyList())
                    }
                }
            }
            val viewModel = SearchViewModel(SearchShowsUseCase(repository), SavedStateHandle())

            assertEquals("", viewModel.query.value)
            assertEquals(SearchUiState(), viewModel.uiState.value)
            assertTrue(repository.startedQueries.isEmpty())

            backgroundScope.launch { viewModel.uiState.collect {} }
            runCurrent()
            assertTrue(repository.startedQueries.isEmpty())

            viewModel.onQueryChange("b")
            advanceTimeBy(500L)
            runCurrent()
            viewModel.onQueryChange(" a ")
            advanceTimeBy(500L)
            runCurrent()
            assertTrue(repository.startedQueries.isEmpty())
            assertEquals(SearchContent.EmptyInitial, viewModel.uiState.value.content)

            viewModel.onQueryChange("br")
            advanceTimeBy(200L)
            runCurrent()
            viewModel.onQueryChange("break")
            advanceTimeBy(349L)
            runCurrent()
            assertTrue(repository.startedQueries.isEmpty())

            advanceTimeBy(1L)
            runCurrent()
            assertEquals(listOf("break"), repository.startedQueries)
            assertEquals(
                SearchUiState(
                    content = SearchContent.Results(listOf(breakingBad.toCardUiModel())),
                    isLoading = false,
                    syncError = null,
                ),
                viewModel.uiState.value,
            )

            viewModel.onQueryChange("break ")
            advanceTimeBy(500L)
            runCurrent()
            assertEquals(listOf("break"), repository.startedQueries)

            viewModel.onQueryChange("  ZZZ ")
            advanceTimeBy(350L)
            runCurrent()
            assertEquals(listOf("break", "zzz"), repository.startedQueries)
            assertEquals(SearchContent.EmptyNoResults("ZZZ"), viewModel.uiState.value.content)
        }

    @Test
    fun overlappingSearches_andClearQuery_cancelInFlightRequestAndPreventStaleResults() =
        runTest(mainDispatcherRule.testDispatcher) {
            val savedStateHandle = SavedStateHandle()
            val breakDeferred = CompletableDeferred<Result<List<Show>, DomainError>>()
            val darkDeferred = CompletableDeferred<Result<List<Show>, DomainError>>()
            val strangerDeferred = CompletableDeferred<Result<List<Show>, DomainError>>()
            val repository = FakeShowRepository().apply {
                onSearch = { query ->
                    when (query) {
                        "break" -> breakDeferred.await()
                        "dark" -> darkDeferred.await()
                        "stranger" -> strangerDeferred.await()
                        else -> Result.Success(emptyList())
                    }
                }
            }
            val viewModel = SearchViewModel(SearchShowsUseCase(repository), savedStateHandle)
            backgroundScope.launch { viewModel.uiState.collect {} }

            viewModel.onQueryChange("break")
            advanceTimeBy(350L)
            runCurrent()
            assertEquals(listOf("break"), repository.startedQueries)
            assertTrue(viewModel.uiState.value.isLoading)

            viewModel.onQueryChange("dark")
            runCurrent()
            assertEquals(listOf("break"), repository.cancelledQueries)
            assertNull(viewModel.uiState.value.syncError)
            assertFalse(viewModel.uiState.value.content is SearchContent.FullscreenError)

            advanceTimeBy(350L)
            runCurrent()
            assertEquals(listOf("break", "dark"), repository.startedQueries)

            darkDeferred.complete(Result.Success(listOf(dark)))
            runCurrent()
            assertEquals(
                SearchUiState(
                    content = SearchContent.Results(listOf(dark.toCardUiModel())),
                    isLoading = false,
                    syncError = null,
                ),
                viewModel.uiState.value,
            )

            viewModel.onQueryChange("stranger")
            advanceTimeBy(350L)
            runCurrent()
            assertTrue(viewModel.uiState.value.isLoading)

            viewModel.onClearQuery()
            runCurrent()
            assertEquals("", viewModel.query.value)
            assertEquals(listOf("break", "stranger"), repository.cancelledQueries)
            assertEquals(SearchUiState(), viewModel.uiState.value)
            assertTrue(savedStateHandle.keys().isEmpty())

            val preCollectionRepository = FakeShowRepository()
            val preCollectionViewModel = SearchViewModel(
                SearchShowsUseCase(preCollectionRepository),
                SavedStateHandle(),
            )
            preCollectionViewModel.onQueryChange("dark")
            preCollectionViewModel.onRetry()
            preCollectionViewModel.onClearQuery()
            backgroundScope.launch { preCollectionViewModel.uiState.collect {} }
            advanceTimeBy(350L)
            runCurrent()
            assertEquals(SearchContent.EmptyInitial, preCollectionViewModel.uiState.value.content)
            assertTrue(preCollectionRepository.startedQueries.isEmpty())
        }

    @Test
    fun searchErrors_handleFullscreenAndSyncErrorRetry_andSavedStateRestoresQuery() =
        runTest(mainDispatcherRule.testDispatcher) {
            val savedStateHandle = SavedStateHandle()
            val retryDeferred = CompletableDeferred<Result<List<Show>, DomainError>>()
            val syncRetryDeferred = CompletableDeferred<Result<List<Show>, DomainError>>()
            var breakAttempts = 0
            var darkAttempts = 0

            val repository = FakeShowRepository().apply {
                onSearch = { query ->
                    when (query) {
                        "break" -> {
                            breakAttempts += 1
                            if (breakAttempts == 1) {
                                Result.Error(DomainError.NetworkUnavailable)
                            } else {
                                retryDeferred.await()
                            }
                        }
                        "dark" -> {
                            darkAttempts += 1
                            if (darkAttempts == 1) {
                                Result.Error(DomainError.RateLimited)
                            } else {
                                syncRetryDeferred.await()
                            }
                        }
                        else -> Result.Success(emptyList())
                    }
                }
            }
            val viewModel = SearchViewModel(SearchShowsUseCase(repository), savedStateHandle)
            backgroundScope.launch { viewModel.uiState.collect {} }

            viewModel.onQueryChange("break")
            advanceTimeBy(350L)
            runCurrent()
            assertEquals(
                SearchUiState(
                    content = SearchContent.FullscreenError(DomainError.NetworkUnavailable),
                    isLoading = false,
                    syncError = null,
                ),
                viewModel.uiState.value,
            )

            viewModel.onRetry()
            runCurrent()
            assertEquals(2, breakAttempts)
            assertTrue(viewModel.uiState.value.isLoading)

            viewModel.onRetry()
            runCurrent()
            assertEquals(2, breakAttempts)

            retryDeferred.complete(Result.Success(listOf(breakingBad)))
            runCurrent()
            assertEquals(
                SearchUiState(
                    content = SearchContent.Results(listOf(breakingBad.toCardUiModel())),
                    isLoading = false,
                    syncError = null,
                ),
                viewModel.uiState.value,
            )

            viewModel.onQueryChange("dark")
            advanceTimeBy(350L)
            runCurrent()
            assertEquals(
                SearchUiState(
                    content = SearchContent.Results(listOf(breakingBad.toCardUiModel())),
                    isLoading = false,
                    syncError = DomainError.RateLimited,
                ),
                viewModel.uiState.value,
            )

            viewModel.onRetry()
            runCurrent()
            assertEquals(2, darkAttempts)
            assertEquals(SearchContent.Results(listOf(breakingBad.toCardUiModel())), viewModel.uiState.value.content)
            assertTrue(viewModel.uiState.value.isLoading)
            assertNull(viewModel.uiState.value.syncError)

            syncRetryDeferred.complete(Result.Success(listOf(dark)))
            runCurrent()
            assertEquals(
                SearchUiState(
                    content = SearchContent.Results(listOf(dark.toCardUiModel())),
                    isLoading = false,
                    syncError = null,
                ),
                viewModel.uiState.value,
            )

            val restoredRepository = FakeShowRepository().apply {
                onSearch = { Result.Success(listOf(dark)) }
            }
            val restoredViewModel = SearchViewModel(
                SearchShowsUseCase(restoredRepository),
                savedStateHandle,
            )
            assertEquals("dark", restoredViewModel.query.value)
            assertTrue(restoredRepository.startedQueries.isEmpty())

            backgroundScope.launch { restoredViewModel.uiState.collect {} }
            advanceTimeBy(350L)
            runCurrent()
            assertEquals(listOf("dark"), restoredRepository.startedQueries)
            assertEquals(
                SearchUiState(
                    content = SearchContent.Results(listOf(dark.toCardUiModel())),
                    isLoading = false,
                    syncError = null,
                ),
                restoredViewModel.uiState.value,
            )
        }
}
