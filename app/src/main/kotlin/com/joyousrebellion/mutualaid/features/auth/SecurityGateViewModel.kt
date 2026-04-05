// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.auth

import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.security.BiometricAuthManager
import com.joyousrebellion.mutualaid.core.security.SecurityError
import com.joyousrebellion.mutualaid.core.security.TamperDetector
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

/**
 * Security state machine for the app root.
 *
 * launching -> (tamper check) -> locked -> unlocking -> unlocked
 *                                                   -> tamperDetected
 *                                                   -> error
 */
@HiltViewModel
class SecurityGateViewModel @Inject constructor(
    private val biometricAuthManager: BiometricAuthManager,
    private val tamperDetector: TamperDetector,
) : ViewModel() {

    private val _state = MutableStateFlow<SecurityState>(SecurityState.Launching)
    val state: StateFlow<SecurityState> = _state.asStateFlow()

    init {
        performStartupChecks()
    }

    private fun performStartupChecks() {
        viewModelScope.launch {
            if (tamperDetector.isCompromised()) {
                _state.value = SecurityState.TamperDetected
                Timber.w("Tamper detected during startup — blocking access")
                return@launch
            }
            _state.value = SecurityState.Locked
        }
    }

    fun requestUnlock(activity: FragmentActivity) {
        if (_state.value != SecurityState.Locked) return

        _state.value = SecurityState.Unlocking

        viewModelScope.launch {
            biometricAuthManager.authenticate(activity)
                .onSuccess {
                    _state.value = SecurityState.Unlocked
                }
                .onFailure { error ->
                    when (error) {
                        is SecurityError.BiometricLockout -> {
                            _state.value = SecurityState.Error(error.userMessage)
                        }
                        is SecurityError.BiometricNotAvailable,
                        is SecurityError.BiometricNotEnrolled -> {
                            _state.value = SecurityState.Error(error.userMessage)
                        }
                        else -> {
                            // User cancelled or failed — return to locked
                            _state.value = SecurityState.Locked
                        }
                    }
                }
        }
    }

    fun lockApp() {
        biometricAuthManager.lockApp()
        _state.value = SecurityState.Locked
    }
}

sealed interface SecurityState {
    data object Launching : SecurityState
    data object Locked : SecurityState
    data object Unlocking : SecurityState
    data object Unlocked : SecurityState
    data object TamperDetected : SecurityState
    data class Error(val message: String) : SecurityState
}
