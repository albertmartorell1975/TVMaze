package com.albertmartorell.tvmaze.ui.search

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.domain.model.QueryNormalizer
import com.albertmartorell.tvmaze.domain.model.Result
import com.albertmartorell.tvmaze.domain.model.Show
import com.albertmartorell.tvmaze.usecases.SearchShowsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.runningFold
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

/**
 * Passive state holder coordinating debounced TV show searches, cooperative
 * cancellation via `flatMapLatest`, sync-error continuity, and query restoration.
 */
@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchShowsUseCase: SearchShowsUseCase,
    private val savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val _query: MutableStateFlow<String> = MutableStateFlow(savedStateHandle[KEY_QUERY] ?: "")
    val query: StateFlow<String> = _query.asStateFlow()

    private val retryRequests = Channel<SearchIntent.Retry>(Channel.CONFLATED)
    private var retryCounter = 0

    val uiState: StateFlow<SearchUiState> = merge(
        _query.map(SearchIntent::QueryChanged),
        retryRequests.receiveAsFlow(),
    )
        .distinctUntilChanged { previous, current ->
            current !is SearchIntent.Retry &&
                QueryNormalizer.normalize(previous.rawQuery) ==
                QueryNormalizer.normalize(current.rawQuery)
        }
        .flatMapLatest(::executeSearch)
        .runningFold(SearchUiState(), ::reduce)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = SearchUiState(),
        )

    fun onQueryChange(newQuery: String) {
        retryRequests.tryReceive()
        if (newQuery.isNotBlank()) {
            savedStateHandle[KEY_QUERY] = newQuery
        } else {
            savedStateHandle.remove<String>(KEY_QUERY)
        }
        _query.update { newQuery }
    }

    fun onClearQuery() {
        retryRequests.tryReceive()
        savedStateHandle.remove<String>(KEY_QUERY)
        _query.update { "" }
    }

    fun onRetry() {
        if (uiState.value.isLoading) return
        val currentQuery = _query.value
        if (!QueryNormalizer.isSearchable(QueryNormalizer.normalize(currentQuery))) return
        retryRequests.trySend(
            SearchIntent.Retry(
                rawQuery = currentQuery,
                attempt = ++retryCounter,
            ),
        )
    }

    private fun executeSearch(intent: SearchIntent): Flow<SearchEvent> = flow {
        val normalizedQuery = QueryNormalizer.normalize(intent.rawQuery)
        if (!QueryNormalizer.isSearchable(normalizedQuery)) {
            emit(SearchEvent.Cleared)
            return@flow
        }
        if (intent !is SearchIntent.Retry) {
            delay(SEARCH_DEBOUNCE_MS)
        }
        emit(SearchEvent.Loading)
        when (val result = searchShowsUseCase(normalizedQuery)) {
            is Result.Success -> emit(
                SearchEvent.Loaded(
                    displayQuery = intent.rawQuery.trim(),
                    shows = result.data.map(Show::toCardUiModel),
                ),
            )
            is Result.Error -> emit(SearchEvent.Failed(result.error))
        }
    }

    private fun reduce(current: SearchUiState, event: SearchEvent): SearchUiState =
        when (event) {
            SearchEvent.Cleared -> SearchUiState()
            SearchEvent.Loading -> current.copy(
                isLoading = true,
                syncError = null,
            )
            is SearchEvent.Loaded -> {
                val content = if (event.shows.isEmpty()) {
                    SearchContent.EmptyNoResults(event.displayQuery)
                } else {
                    SearchContent.Results(event.shows)
                }
                SearchUiState(
                    content = content,
                    isLoading = false,
                    syncError = null,
                )
            }
            is SearchEvent.Failed -> if (current.content is SearchContent.Results) {
                current.copy(
                    isLoading = false,
                    syncError = event.error,
                )
            } else {
                SearchUiState(
                    content = SearchContent.FullscreenError(event.error),
                    isLoading = false,
                    syncError = null,
                )
            }
        }

    companion object {
        private const val KEY_QUERY = "search_query"

        // Wait briefly after typing stops to stay under TVMaze's public rate limit.
        private const val SEARCH_DEBOUNCE_MS = 350L
    }
}

private sealed interface SearchIntent {
    val rawQuery: String

    data class QueryChanged(override val rawQuery: String) : SearchIntent
    data class Retry(override val rawQuery: String, val attempt: Int) : SearchIntent
}

private sealed interface SearchEvent {
    data object Cleared : SearchEvent
    data object Loading : SearchEvent
    data class Loaded(val displayQuery: String, val shows: List<ShowCardUiModel>) : SearchEvent
    data class Failed(val error: DomainError) : SearchEvent
}
