// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.drives

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.DestinationType
import com.joyousrebellion.mutualaid.core.domain.entities.RideRequest
import com.joyousrebellion.mutualaid.core.domain.repository.RideRequestRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RideRequestFormViewModel @Inject constructor(
    private val rideRequestRepository: RideRequestRepository,
) : ViewModel() {

    private val _destinationType = MutableStateFlow(DestinationType.mutualAidSite)
    val destinationType: StateFlow<DestinationType> = _destinationType.asStateFlow()

    private val _pickupArea = MutableStateFlow("")
    val pickupArea: StateFlow<String> = _pickupArea.asStateFlow()

    private val _pickupAddress = MutableStateFlow("")
    val pickupAddress: StateFlow<String> = _pickupAddress.asStateFlow()

    private val _destinationArea = MutableStateFlow("")
    val destinationArea: StateFlow<String> = _destinationArea.asStateFlow()

    private val _requestedTime = MutableStateFlow(System.currentTimeMillis())
    val requestedTime: StateFlow<Long> = _requestedTime.asStateFlow()

    private val _isRecurring = MutableStateFlow(false)
    val isRecurring: StateFlow<Boolean> = _isRecurring.asStateFlow()

    private val _recurrencePattern = MutableStateFlow("")
    val recurrencePattern: StateFlow<String> = _recurrencePattern.asStateFlow()

    private val _saved = MutableStateFlow(false)
    val saved: StateFlow<Boolean> = _saved.asStateFlow()

    fun selectDestinationType(type: DestinationType) { _destinationType.value = type }
    fun updatePickupArea(value: String) { _pickupArea.value = value }
    fun updatePickupAddress(value: String) { _pickupAddress.value = value }
    fun updateDestinationArea(value: String) { _destinationArea.value = value }
    fun updateRequestedTime(value: Long) { _requestedTime.value = value }
    fun toggleRecurring() { _isRecurring.value = !_isRecurring.value }
    fun updateRecurrencePattern(value: String) { _recurrencePattern.value = value }

    fun save() {
        if (_pickupArea.value.isBlank() || _destinationArea.value.isBlank()) return

        viewModelScope.launch {
            val request = RideRequest(
                destinationType = _destinationType.value,
                pickupArea = _pickupArea.value,
                pickupAddress = _pickupAddress.value.ifBlank { null },
                destinationArea = _destinationArea.value,
                requestedTime = _requestedTime.value,
                isRecurring = _isRecurring.value,
                recurrencePattern = _recurrencePattern.value.ifBlank { null },
            )
            rideRequestRepository.insert(request)
            _saved.value = true
        }
    }
}
