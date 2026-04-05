// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.drives

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.DestinationType
import com.joyousrebellion.mutualaid.core.domain.entities.RideRequest
import com.joyousrebellion.mutualaid.core.domain.entities.RideStatus
import com.joyousrebellion.mutualaid.core.domain.repository.RideRequestRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class RideBoardViewModel @Inject constructor(
    private val rideRequestRepository: RideRequestRepository,
) : ViewModel() {

    private val _requests = MutableStateFlow<List<RideRequest>>(emptyList())
    val requests: StateFlow<List<RideRequest>> = _requests.asStateFlow()

    private val _selectedFilter = MutableStateFlow<DestinationType?>(null)
    val selectedFilter: StateFlow<DestinationType?> = _selectedFilter.asStateFlow()

    init {
        viewModelScope.launch {
            rideRequestRepository.fetchOpen().collect { openRequests ->
                _requests.value = openRequests
            }
        }
    }

    fun filterByDestination(type: DestinationType?) {
        _selectedFilter.value = type
        viewModelScope.launch {
            if (type != null) {
                rideRequestRepository.fetchOpenByDestination(type.name).collect {
                    _requests.value = it
                }
            } else {
                rideRequestRepository.fetchOpen().collect {
                    _requests.value = it
                }
            }
        }
    }

    fun claimRide(request: RideRequest, driverId: UUID) {
        viewModelScope.launch {
            rideRequestRepository.update(
                request.copy(
                    status = RideStatus.claimed,
                    claimedBy = driverId,
                ),
            )
        }
    }
}
