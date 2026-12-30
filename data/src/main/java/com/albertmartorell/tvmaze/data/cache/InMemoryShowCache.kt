package com.albertmartorell.tvmaze.data.cache

import com.albertmartorell.tvmaze.domain.model.Show
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject

// 3-minute TTL reduces repeated requests against TVMaze's public rate limit.
private const val CACHE_TTL_MILLIS = 3 * 60 * 1_000L

internal class InMemoryShowCache @Inject constructor(
    private val timeProvider: TimeProvider,
) : ShowCacheDataSource {

    private val searchEntries = ConcurrentHashMap<String, CacheEntry<List<Show>>>()
    private val showEntries = ConcurrentHashMap<Int, CacheEntry<Show>>()

    override fun getSearchResults(normalizedQuery: String): List<Show>? =
        getFreshEntry(searchEntries, normalizedQuery)

    override fun putSearchResults(normalizedQuery: String, shows: List<Show>) {
        val nowMillis = timeProvider.nowMillis()
        searchEntries[normalizedQuery] = CacheEntry(value = shows, storedAtMillis = nowMillis)
        shows.forEach { show ->
            showEntries[show.id] = CacheEntry(value = show, storedAtMillis = nowMillis)
        }
    }

    override fun getShowById(showId: Int): Show? =
        getFreshEntry(showEntries, showId)

    override fun putShow(show: Show) {
        showEntries[show.id] = CacheEntry(value = show, storedAtMillis = timeProvider.nowMillis())
    }

    private fun <K, V> getFreshEntry(
        store: ConcurrentHashMap<K, CacheEntry<V>>,
        key: K,
    ): V? {
        val entry = store[key] ?: return null
        val ageMillis = timeProvider.nowMillis() - entry.storedAtMillis
        if (ageMillis in 0 until CACHE_TTL_MILLIS) {
            return entry.value
        }
        // Conditional remove prevents evicting a newer entry written concurrently.
        store.remove(key, entry)
        return null
    }

    private data class CacheEntry<T>(
        val value: T,
        val storedAtMillis: Long,
    )
}
