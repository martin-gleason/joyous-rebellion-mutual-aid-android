// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.drives

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.RideLog
import com.joyousrebellion.mutualaid.core.domain.entities.RideRequest
import com.joyousrebellion.mutualaid.core.domain.repository.RideLogRepository
import com.joyousrebellion.mutualaid.core.domain.repository.RideRequestRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class DriverDashboardViewModel @Inject constructor(
    private val rideRequestRepository: RideRequestRepository,
    private val rideLogRepository: RideLogRepository,
) : ViewModel() {

    private val _claimedRides = MutableStateFlow<List<RideRequest>>(emptyList())
    val claimedRides: StateFlow<List<RideRequest>> = _claimedRides.asStateFlow()

    private val _completedLogs = MutableStateFlow<List<RideLog>>(emptyList())
    val completedLogs: StateFlow<List<RideLog>> = _completedLogs.asStateFlow()

    private val _totalMileage = MutableStateFlow(0.0)
    val totalMileage: StateFlow<Double> = _totalMileage.asStateFlow()

    // TODO: Replace with actual current user ID from auth
    private val currentDriverId: UUID = UUID.randomUUID()

    init {
        viewModelScope.launch {
            rideRequestRepository.fetchByDriver(currentDriverId).collect {
                _claimedRides.value = it
            }
        }
        viewModelScope.launch {
            rideLogRepository.fetchByDriver(currentDriverId).collect {
                _completedLogs.value = it
            }
        }
        viewModelScope.launch {
            _totalMileage.value = rideLogRepository.totalMileageByDriver(currentDriverId)
        }
    }
}
