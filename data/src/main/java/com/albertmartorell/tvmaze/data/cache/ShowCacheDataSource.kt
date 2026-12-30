package com.albertmartorell.tvmaze.data.cache

import com.albertmartorell.tvmaze.domain.model.Show

/**
 * Thread-safe in-memory TTL cache contract indexed by normalized query and show ID.
 */
internal interface ShowCacheDataSource {
    fun getSearchResults(normalizedQuery: String): List<Show>?
    fun putSearchResults(normalizedQuery: String, shows: List<Show>)
    fun getShowById(showId: Int): Show?
    fun putShow(show: Show)
}
