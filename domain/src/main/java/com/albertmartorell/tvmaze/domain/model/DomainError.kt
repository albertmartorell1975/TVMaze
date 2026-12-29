package com.albertmartorell.tvmaze.domain.model

/**
 * Typed failure hierarchy crossing the data-to-domain boundary without exposing framework errors.
 * `CancellationException` must never be mapped to this hierarchy and must always propagate.
 */
sealed interface DomainError {
    data object NetworkUnavailable : DomainError
    data object RateLimited : DomainError
    data object ServerError : DomainError
    data object NotFound : DomainError
    data object Unknown : DomainError
}
