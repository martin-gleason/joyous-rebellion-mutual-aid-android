// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.security

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Monitors app lifecycle transitions and locks the app after inactivity.
 *
 * When the app goes to the background, a timer starts. If the app doesn't
 * return to the foreground before the timeout, the BiometricAuthManager
 * is told to lock.
 *
 * Default timeout: 2 minutes (matching iOS).
 */
@Singleton
class AutoLockManager @Inject constructor(
    private val biometricAuthManager: BiometricAuthManager,
) : DefaultLifecycleObserver {

    companion object {
        private const val DEFAULT_TIMEOUT_MS = 2 * 60 * 1000L // 2 minutes
    }

    private var timeoutMs: Long = DEFAULT_TIMEOUT_MS
    private var lockJob: Job? = null
    private val scope = CoroutineScope(Dispatchers.Main)

    /**
     * Start observing the process lifecycle. Call once from Application.onCreate().
     */
    fun startObserving() {
        ProcessLifecycleOwner.get().lifecycle.addObserver(this)
        Timber.d("AutoLockManager observing process lifecycle (timeout=${timeoutMs}ms)")
    }

    fun setTimeoutMs(timeout: Long) {
        timeoutMs = timeout
    }

    override fun onStop(owner: LifecycleOwner) {
        // App went to background — start the lock timer
        lockJob?.cancel()
        lockJob = scope.launch {
            Timber.d("App backgrounded — lock timer started (${timeoutMs}ms)")
            delay(timeoutMs)
            biometricAuthManager.lockApp()
            Timber.d("Auto-lock triggered after background timeout")
        }
    }

    override fun onStart(owner: LifecycleOwner) {
        // App returned to foreground — cancel the lock timer
        lockJob?.cancel()
        lockJob = null
        Timber.d("App foregrounded — lock timer cancelled")
    }
}
