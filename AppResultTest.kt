package com.adsterra.automation.core.common

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class AppResultTest {

    @Test
    fun `map transforms Success data and preserves type`() {
        val result: AppResult<Int> = AppResult.Success(21)

        val mapped = result.map { it * 2 }

        assertThat(mapped).isEqualTo(AppResult.Success(42))
    }

    @Test
    fun `map preserves Error without invoking transform`() {
        val error = AppError.RateLimited(retryAfterSeconds = 60)
        val result: AppResult<Int> = AppResult.Error(error)
        var transformInvoked = false

        val mapped = result.map {
            transformInvoked = true
            it * 2
        }

        assertThat(transformInvoked).isFalse()
        assertThat(mapped).isEqualTo(AppResult.Error(error))
    }

    @Test
    fun `onSuccess and onError callbacks fire exclusively for matching branch`() {
        var successValue: String? = null
        var capturedError: AppError? = null

        AppResult.Success("Synced")
            .onSuccess { successValue = it }
            .onError { capturedError = it }

        assertThat(successValue).isEqualTo("Synced")
        assertThat(capturedError).isNull()

        successValue = null
        val networkError = AppError.NetworkUnavailable()
        AppResult.Error(networkError)
            .onSuccess { successValue = "unexpected" }
            .onError { capturedError = it }

        assertThat(successValue).isNull()
        assertThat(capturedError).isEqualTo(networkError)
    }
}
