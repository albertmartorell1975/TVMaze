package com.albertmartorell.tvmaze.data.network

import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.domain.model.Result
import java.io.IOException
import java.util.Collections
import java.util.IdentityHashMap
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException

private const val HTTP_NOT_FOUND = 404
private const val HTTP_TOO_MANY_REQUESTS = 429

/**
 * Executes a suspending data call, translates technical exceptions to `DomainError`,
 * and rethrows `CancellationException` intact.
 */
internal suspend inline fun <T> safeCall(
    crossinline action: suspend () -> T,
): Result<T, DomainError> = try {
    Result.Success(action())
} catch (e: CancellationException) {
    throw e
} catch (e: Exception) {
    Result.Error(e.toDomainError())
}

/**
 * Walks the cause chain with identity tracking to prevent cycles and rethrows
 * `CancellationException` if found anywhere in the chain. Maps the first recognized
 * `IOException` or `HttpException` to a `DomainError`, defaulting to `DomainError.Unknown`.
 */
internal fun Throwable.toDomainError(): DomainError {
    val visited = Collections.newSetFromMap(IdentityHashMap<Throwable, Boolean>())
    var current: Throwable? = this
    var mappedError: DomainError? = null
    while (current != null && visited.add(current)) {
        when (current) {
            is CancellationException -> throw current
            is IOException -> if (mappedError == null) mappedError = DomainError.NetworkUnavailable
            is HttpException -> if (mappedError == null) {
                mappedError = when (current.code()) {
                    HTTP_NOT_FOUND -> DomainError.NotFound
                    HTTP_TOO_MANY_REQUESTS -> DomainError.RateLimited
                    else -> DomainError.ServerError
                }
            }
        }
        current = current.cause
    }
    return mappedError ?: DomainError.Unknown
}
