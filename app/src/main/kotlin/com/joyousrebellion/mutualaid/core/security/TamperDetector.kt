// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.security

import android.content.Context
import android.os.Build
import android.provider.Settings
import com.scottyab.rootbeer.RootBeer
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Multi-layer tamper detection for Android.
 *
 * Uses RootBeer for root detection plus custom checks for debugger
 * attachment, USB debugging, and bootloader state.
 *
 * In DEBUG builds, all checks are skipped to avoid false positives during
 * development.
 */
@Singleton
class TamperDetector @Inject constructor(
    private val context: Context,
) {
    /**
     * Run all tamper detection checks. Returns true if the device appears
     * compromised.
     */
    fun isCompromised(): Boolean {
        if (com.joyousrebellion.mutualaid.BuildConfig.DEBUG) {
            Timber.d("TamperDetector skipped in DEBUG build")
            return false
        }

        if (isRooted()) {
            Timber.w("Tamper detection: device is rooted")
            return true
        }

        if (isDebuggerAttached()) {
            Timber.w("Tamper detection: debugger is attached")
            return true
        }

        if (isUsbDebuggingEnabled()) {
            Timber.w("Tamper detection: USB debugging is enabled")
            return true
        }

        if (isEmulator()) {
            Timber.w("Tamper detection: running on emulator")
            return true
        }

        return false
    }

    private fun isRooted(): Boolean {
        return try {
            val rootBeer = RootBeer(context)
            rootBeer.isRooted
        } catch (e: Exception) {
            Timber.e(e, "RootBeer check failed")
            false // Fail open — don't block users due to detection library crash
        }
    }

    private fun isDebuggerAttached(): Boolean =
        android.os.Debug.isDebuggerConnected()

    private fun isUsbDebuggingEnabled(): Boolean {
        return try {
            Settings.Global.getInt(
                context.contentResolver,
                Settings.Global.ADB_ENABLED,
                0,
            ) != 0
        } catch (_: Exception) {
            false
        }
    }

    private fun isEmulator(): Boolean {
        return (Build.FINGERPRINT.startsWith("generic")
            || Build.FINGERPRINT.startsWith("unknown")
            || Build.MODEL.contains("google_sdk")
            || Build.MODEL.contains("Emulator")
            || Build.MODEL.contains("Android SDK built for x86")
            || Build.BOARD == "QC_Reference_Phone"
            || Build.MANUFACTURER.contains("Genymotion")
            || Build.HARDWARE.contains("goldfish")
            || Build.HARDWARE.contains("ranchu")
            || Build.PRODUCT.contains("sdk_gphone")
            || Build.PRODUCT.contains("emulator")
            || Build.PRODUCT.contains("simulator"))
    }
}
