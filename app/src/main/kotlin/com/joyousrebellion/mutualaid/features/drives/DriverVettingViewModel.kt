// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.drives

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.DriverProfile
import com.joyousrebellion.mutualaid.core.domain.entities.SafetyStatus
import com.joyousrebellion.mutualaid.core.domain.repository.DriverProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class DriverVettingViewModel @Inject constructor(
    private val driverProfileRepository: DriverProfileRepository,
) : ViewModel() {

    private val _profiles = MutableStateFlow<List<DriverProfile>>(emptyList())
    val profiles: StateFlow<List<DriverProfile>> = _profiles.asStateFlow()

    init {
        viewModelScope.launch {
            driverProfileRepository.fetchAll().collect {
                _profiles.value = it
            }
        }
    }

    fun verifyLicense(profile: DriverProfile, adminId: UUID) {
        viewModelScope.launch {
            driverProfileRepository.update(
                profile.copy(
                    licenseVerified = true,
                    verifiedAt = System.currentTimeMillis(),
                    verifiedBy = adminId,
                ),
            )
        }
    }

    fun verifyInsurance(profile: DriverProfile, adminId: UUID, expiryDate: Long?) {
        viewModelScope.launch {
            driverProfileRepository.update(
                profile.copy(
                    insuranceVerified = true,
                    insuranceExpiry = expiryDate,
                    verifiedAt = System.currentTimeMillis(),
                    verifiedBy = adminId,
                ),
            )
        }
    }

    fun updateSafetyStatus(profile: DriverProfile, status: SafetyStatus, notes: String?) {
        viewModelScope.launch {
            driverProfileRepository.update(
                profile.copy(
                    safetyStatus = status,
                    safetyNotes = notes,
                ),
            )
        }
    }
}
