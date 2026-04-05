// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.drives

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.RideLog
import com.joyousrebellion.mutualaid.core.domain.repository.RideLogRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class DriverMileageSummary(
    val driverId: UUID,
    val totalMileage: Double,
    val rideCount: Int,
    val latestReimbursementStatus: String,
)

@HiltViewModel
class MileageReportViewModel @Inject constructor(
    private val rideLogRepository: RideLogRepository,
) : ViewModel() {

    private val _allLogs = MutableStateFlow<List<RideLog>>(emptyList())
    val allLogs: StateFlow<List<RideLog>> = _allLogs.asStateFlow()

    private val _summaries = MutableStateFlow<List<DriverMileageSummary>>(emptyList())
    val summaries: StateFlow<List<DriverMileageSummary>> = _summaries.asStateFlow()

    init {
        viewModelScope.launch {
            rideLogRepository.fetchAll().collect { logs ->
                _allLogs.value = logs
                _summaries.value = logs.groupBy { it.driverId }.map { (driverId, driverLogs) ->
                    DriverMileageSummary(
                        driverId = driverId,
                        totalMileage = driverLogs.sumOf { it.mileage },
                        rideCount = driverLogs.size,
                        latestReimbursementStatus = driverLogs
                            .maxByOrNull { it.completedAt }
                            ?.reimbursementStatus?.name ?: "N/A",
                    )
                }
            }
        }
    }
}
