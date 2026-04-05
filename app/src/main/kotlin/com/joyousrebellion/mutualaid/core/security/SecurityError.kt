// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.security

/**
 * Typed security errors mirroring iOS SecurityError enum.
 *
 * User-facing messages must be non-technical and generic to avoid
 * leaking security implementation details.
 */
sealed class SecurityError : Exception() {
    data object BiometricNotAvailable : SecurityError()
    data object BiometricNotEnrolled : SecurityError()
    data object BiometricLockout : SecurityError()
    data class AuthenticationFailed(override val cause: Throwable? = null) : SecurityError()
    data object TamperDetected : SecurityError()
    data object KeyStoreUnavailable : SecurityError()
    data class KeychainReadFailed(val detail: String) : SecurityError()
    data class KeychainWriteFailed(val detail: String) : SecurityError()
    data object DatabaseLocked : SecurityError()
    data object Unauthorized : SecurityError()
    data object DuressActivated : SecurityError()
    data class Unknown(override val cause: Throwable) : SecurityError()

    /** Generic user-facing message that reveals no internal details. */
    val userMessage: String
        get() = when (this) {
            is BiometricNotAvailable -> "Biometric authentication is not available on this device."
            is BiometricNotEnrolled -> "No biometrics enrolled. Please set up fingerprint or face unlock in device settings."
            is BiometricLockout -> "Too many attempts. Please try again later."
            is AuthenticationFailed -> "Authentication failed. Please try again."
            is TamperDetected -> "This app cannot run on this device."
            is KeyStoreUnavailable -> "Secure storage is unavailable."
            is KeychainReadFailed -> "Could not access secure storage."
            is KeychainWriteFailed -> "Could not save to secure storage."
            is DatabaseLocked -> "Data is locked. Please authenticate."
            is Unauthorized -> "You do not have permission for this action."
            is DuressActivated -> "Authentication failed. Please try again."
            is Unknown -> "An unexpected error occurred."
        }
}
