package com.albertmartorell.tvmaze.data

import com.albertmartorell.tvmaze.data.cache.TimeProvider

internal class FakeTimeProvider(
    private var currentTimeMillis: Long = 0L,
) : TimeProvider {

    override fun nowMillis(): Long = currentTimeMillis

    fun advanceBy(deltaMillis: Long) {
        currentTimeMillis += deltaMillis
    }
}
