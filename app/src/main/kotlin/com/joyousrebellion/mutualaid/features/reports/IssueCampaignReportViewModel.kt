// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.reports

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.DemandSignal
import com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory
import com.joyousrebellion.mutualaid.core.domain.repository.DemandSignalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NeedsPolicyConnection(
    val category: ItemCategory,
    val totalDemand: Int,
    val policyImplication: String,
)

@HiltViewModel
class IssueCampaignReportViewModel @Inject constructor(
    private val demandSignalRepository: DemandSignalRepository,
) : ViewModel() {

    private val _signals = MutableStateFlow<List<DemandSignal>>(emptyList())
    val signals: StateFlow<List<DemandSignal>> = _signals.asStateFlow()

    private val _connections = MutableStateFlow<List<NeedsPolicyConnection>>(emptyList())
    val connections: StateFlow<List<NeedsPolicyConnection>> = _connections.asStateFlow()

    private val policyMap = mapOf(
        ItemCategory.food to "Food security and SNAP expansion",
        ItemCategory.clothing to "Emergency assistance and seasonal preparedness",
        ItemCategory.hygiene to "Public health and sanitation access",
        ItemCategory.baby to "Childcare support and family assistance",
        ItemCategory.medical to "Healthcare access and Medicaid expansion",
        ItemCategory.narcan to "Harm reduction and overdose prevention",
        ItemCategory.books to "Education access and literacy programs",
        ItemCategory.household to "Housing stability and household support",
        ItemCategory.other to "General community support services",
    )

    init {
        viewModelScope.launch {
            demandSignalRepository.fetchAll().collect { signals ->
                _signals.value = signals
                _connections.value = signals
                    .groupBy { it.category }
                    .map { (category, categorySignals) ->
                        NeedsPolicyConnection(
                            category = category,
                            totalDemand = categorySignals.sumOf { it.aggregateCount },
                            policyImplication = policyMap[category] ?: "General community need",
                        )
                    }
                    .sortedByDescending { it.totalDemand }
            }
        }
    }
}
