package com.albertmartorell.tvmaze.data.cache

import java.util.concurrent.TimeUnit
import javax.inject.Inject

/**
 * Monotonic clock abstraction enabling deterministic TTL tests on the JVM.
 */
internal fun interface TimeProvider {
    fun nowMillis(): Long
}

internal class SystemTimeProvider @Inject constructor() : TimeProvider {
    override fun nowMillis(): Long = TimeUnit.NANOSECONDS.toMillis(System.nanoTime())
}
