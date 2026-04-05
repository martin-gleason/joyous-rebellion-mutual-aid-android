// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.compliance

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.ComplianceLedger
import com.joyousrebellion.mutualaid.core.domain.entities.ResourcePool
import com.joyousrebellion.mutualaid.core.domain.repository.ComplianceLedgerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PoolSummary(
    val pool: ResourcePool,
    val totalAmount: Double,
    val entryCount: Int,
)

@HiltViewModel
class ResourcePoolDashboardViewModel @Inject constructor(
    private val complianceLedgerRepository: ComplianceLedgerRepository,
) : ViewModel() {

    private val _entries = MutableStateFlow<List<ComplianceLedger>>(emptyList())
    val entries: StateFlow<List<ComplianceLedger>> = _entries.asStateFlow()

    private val _poolSummaries = MutableStateFlow<List<PoolSummary>>(emptyList())
    val poolSummaries: StateFlow<List<PoolSummary>> = _poolSummaries.asStateFlow()

    init {
        viewModelScope.launch {
            complianceLedgerRepository.fetchAll().collect { all ->
                _entries.value = all
                _poolSummaries.value = ResourcePool.entries.map { pool ->
                    val poolEntries = all.filter { it.resourcePool == pool }
                    PoolSummary(
                        pool = pool,
                        totalAmount = poolEntries.sumOf { it.amount },
                        entryCount = poolEntries.size,
                    )
                }
            }
        }
    }
}
