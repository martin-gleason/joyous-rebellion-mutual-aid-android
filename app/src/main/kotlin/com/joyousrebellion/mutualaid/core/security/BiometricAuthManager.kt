// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.security

import androidx.biometric.BiometricManager
import androidx.biometric.BiometricManager.Authenticators.BIOMETRIC_STRONG
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

/**
 * Manages biometric authentication using AndroidX BiometricPrompt.
 *
 * Mirrors iOS BiometricAuthManager.swift — handles Face/Fingerprint auth
 * with progressive delay on failed attempts.
 */
@Singleton
class BiometricAuthManager @Inject constructor() {

    private val _isAuthenticated = MutableStateFlow(false)
    val isAuthenticated: StateFlow<Boolean> = _isAuthenticated.asStateFlow()

    private val _isLocked = MutableStateFlow(true)
    val isLocked: StateFlow<Boolean> = _isLocked.asStateFlow()

    private var failedAttemptCount = 0

    companion object {
        private const val MAX_DELAY_SECONDS = 30L
    }

    /**
     * Check whether the device supports strong biometric authentication.
     */
    fun canAuthenticate(activity: FragmentActivity): BiometricCapability {
        val biometricManager = BiometricManager.from(activity)
        return when (biometricManager.canAuthenticate(BIOMETRIC_STRONG)) {
            BiometricManager.BIOMETRIC_SUCCESS -> BiometricCapability.AVAILABLE
            BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE -> BiometricCapability.NO_HARDWARE
            BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE -> BiometricCapability.HARDWARE_UNAVAILABLE
            BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED -> BiometricCapability.NOT_ENROLLED
            else -> BiometricCapability.UNKNOWN
        }
    }

    /**
     * Show the biometric prompt and suspend until the user authenticates
     * or fails. Returns a [Result] to avoid throwing across coroutine boundaries.
     */
    suspend fun authenticate(activity: FragmentActivity): Result<Unit> =
        suspendCoroutine { continuation ->
            val executor = ContextCompat.getMainExecutor(activity)

            val callback = object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    failedAttemptCount = 0
                    _isAuthenticated.value = true
                    _isLocked.value = false
                    Timber.d("Biometric authentication succeeded")
                    continuation.resume(Result.success(Unit))
                }

                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    failedAttemptCount++
                    Timber.w("Biometric auth error: code=$errorCode, msg=$errString")
                    val error = when (errorCode) {
                        BiometricPrompt.ERROR_LOCKOUT,
                        BiometricPrompt.ERROR_LOCKOUT_PERMANENT -> SecurityError.BiometricLockout
                        BiometricPrompt.ERROR_NO_BIOMETRICS -> SecurityError.BiometricNotEnrolled
                        BiometricPrompt.ERROR_HW_NOT_PRESENT,
                        BiometricPrompt.ERROR_HW_UNAVAILABLE -> SecurityError.BiometricNotAvailable
                        BiometricPrompt.ERROR_NEGATIVE_BUTTON,
                        BiometricPrompt.ERROR_USER_CANCELED -> SecurityError.AuthenticationFailed()
                        else -> SecurityError.AuthenticationFailed()
                    }
                    continuation.resume(Result.failure(error))
                }

                override fun onAuthenticationFailed() {
                    failedAttemptCount++
                    Timber.d("Biometric authentication failed (attempt $failedAttemptCount)")
                    // Don't resume — BiometricPrompt stays open for retry
                }
            }

            val promptInfo = BiometricPrompt.PromptInfo.Builder()
                .setTitle("JR Mutual Aid")
                .setSubtitle("Authenticate to unlock your data")
                .setNegativeButtonText("Cancel")
                .setAllowedAuthenticators(BIOMETRIC_STRONG)
                .build()

            BiometricPrompt(activity, executor, callback).authenticate(promptInfo)
        }

    /**
     * Lock the app. Called on background timeout or explicit lock.
     */
    fun lockApp() {
        _isAuthenticated.value = false
        _isLocked.value = true
        Timber.d("App locked")
    }

    /**
     * Progressive delay in seconds based on failed attempt count.
     * 0, 1, 2, 4, 8, 16, 30 (capped).
     */
    fun getDelayForFailedAttempts(): Long {
        if (failedAttemptCount <= 1) return 0
        val delay = 1L shl (failedAttemptCount - 2) // 2^(n-2)
        return delay.coerceAtMost(MAX_DELAY_SECONDS)
    }
}

enum class BiometricCapability {
    AVAILABLE,
    NO_HARDWARE,
    HARDWARE_UNAVAILABLE,
    NOT_ENROLLED,
    UNKNOWN,
}
