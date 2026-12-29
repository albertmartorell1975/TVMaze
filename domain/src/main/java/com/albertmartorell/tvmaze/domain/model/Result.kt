package com.albertmartorell.tvmaze.domain.model

/**
 * Typed outcome returned by domain repositories and use cases.
 * Consume with an exhaustive `when` expression instead of functional wrapper helpers.
 */
sealed interface Result<out T, out E : DomainError> {
    data class Success<out T>(val data: T) : Result<T, Nothing>
    data class Error<out E : DomainError>(val error: E) : Result<Nothing, E>
}
