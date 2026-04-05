// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.reports

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidTransaction
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidTransactionRepository
import com.joyousrebellion.mutualaid.features.reports.services.ReportExportService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ImpactMetric(
    val category: ItemCategory,
    val totalDistributed: Int,
    val totalIntake: Int,
)

@HiltViewModel
class GrantReportViewModel @Inject constructor(
    private val transactionRepository: MutualAidTransactionRepository,
    private val reportExportService: ReportExportService,
) : ViewModel() {

    private val _transactions = MutableStateFlow<List<MutualAidTransaction>>(emptyList())
    val transactions: StateFlow<List<MutualAidTransaction>> = _transactions.asStateFlow()

    private val _metrics = MutableStateFlow<List<ImpactMetric>>(emptyList())
    val metrics: StateFlow<List<ImpactMetric>> = _metrics.asStateFlow()

    init {
        viewModelScope.launch {
            transactionRepository.fetchAll().collect { all ->
                _transactions.value = all
                _metrics.value = ItemCategory.entries.map { category ->
                    val categoryTx = all.filter { it.itemCategory == category }
                    ImpactMetric(
                        category = category,
                        totalDistributed = categoryTx
                            .filter { it.type == com.joyousrebellion.mutualaid.core.domain.entities.TransactionType.distribution }
                            .sumOf { it.quantity },
                        totalIntake = categoryTx
                            .filter { it.type == com.joyousrebellion.mutualaid.core.domain.entities.TransactionType.intake }
                            .sumOf { it.quantity },
                    )
                }.filter { it.totalDistributed > 0 || it.totalIntake > 0 }
            }
        }
    }
}
