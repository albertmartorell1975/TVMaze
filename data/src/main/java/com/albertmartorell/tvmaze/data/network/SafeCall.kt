package com.albertmartorell.tvmaze.data.network

import com.albertmartorell.tvmaze.domain.model.DomainError
import com.albertmartorell.tvmaze.domain.model.Result
import java.io.IOException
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

internal fun Throwable.toDomainError(): DomainError = when (this) {
    is IOException -> DomainError.NetworkUnavailable
    is HttpException -> when (code()) {
        HTTP_NOT_FOUND -> DomainError.NotFound
        HTTP_TOO_MANY_REQUESTS -> DomainError.RateLimited
        else -> DomainError.ServerError
    }
    else -> DomainError.Unknown
}
