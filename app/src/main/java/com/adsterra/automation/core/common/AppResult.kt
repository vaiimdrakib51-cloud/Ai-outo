package com.adsterra.automation.core.common

sealed interface AppResult<out T> {
    data class Success<T>(val data: T) : AppResult<T>
    data class Error(val error: AppError) : AppResult<Nothing>
}

sealed class AppError(
    open val message: String,
    open val cause: Throwable? = null
) {
    data class NetworkUnavailable(
        override val message: String = "Internet connection is unavailable.",
        override val cause: Throwable? = null
    ) : AppError(message, cause)

    data class Authentication(
        override val message: String = "Authentication failed or session expired.",
        override val cause: Throwable? = null
    ) : AppError(message, cause)

    data class TokenExpired(
        val platform: String,
        override val message: String = "$platform authorization token has expired.",
        override val cause: Throwable? = null
    ) : AppError(message, cause)

    data class PermissionDenied(
        override val message: String = "Required permission was denied.",
        override val cause: Throwable? = null
    ) : AppError(message, cause)

    data class RateLimited(
        val retryAfterSeconds: Long? = null,
        override val message: String = "API rate limit reached. Please retry shortly.",
        override val cause: Throwable? = null
    ) : AppError(message, cause)

    data class Validation(
        override val message: String,
        override val cause: Throwable? = null
    ) : AppError(message, cause)

    data class Server(
        val code: Int? = null,
        override val message: String = "Server error occurred.",
        override val cause: Throwable? = null
    ) : AppError(message, cause)

    data class Unknown(
        override val message: String = "An unexpected error occurred.",
        override val cause: Throwable? = null
    ) : AppError(message, cause)
}

inline fun <T, R> AppResult<T>.map(transform: (T) -> R): AppResult<R> = when (this) {
    is AppResult.Success -> AppResult.Success(transform(data))
    is AppResult.Error -> this
}

inline fun <T> AppResult<T>.onSuccess(action: (T) -> Unit): AppResult<T> {
    if (this is AppResult.Success) action(data)
    return this
}

inline fun <T> AppResult<T>.onError(action: (AppError) -> Unit): AppResult<T> {
    if (this is AppResult.Error) action(error)
    return this
}
