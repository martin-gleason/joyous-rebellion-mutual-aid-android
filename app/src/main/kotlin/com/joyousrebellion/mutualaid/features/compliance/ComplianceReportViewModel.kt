// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.compliance

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.ComplianceLedger
import com.joyousrebellion.mutualaid.core.domain.repository.ComplianceLedgerRepository
import com.joyousrebellion.mutualaid.features.reports.services.ReportExportService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ComplianceReportViewModel @Inject constructor(
    private val complianceLedgerRepository: ComplianceLedgerRepository,
    private val reportExportService: ReportExportService,
) : ViewModel() {

    private val _entries = MutableStateFlow<List<ComplianceLedger>>(emptyList())
    val entries: StateFlow<List<ComplianceLedger>> = _entries.asStateFlow()

    private val _periodStart = MutableStateFlow(0L)
    val periodStart: StateFlow<Long> = _periodStart.asStateFlow()

    private val _periodEnd = MutableStateFlow(System.currentTimeMillis())
    val periodEnd: StateFlow<Long> = _periodEnd.asStateFlow()

    private val _exportedCsv = MutableStateFlow<String?>(null)
    val exportedCsv: StateFlow<String?> = _exportedCsv.asStateFlow()

    fun setPeriod(start: Long, end: Long) {
        _periodStart.value = start
        _periodEnd.value = end
        viewModelScope.launch {
            complianceLedgerRepository.fetchByPeriod(start, end).collect {
                _entries.value = it
            }
        }
    }

    fun loadAll() {
        viewModelScope.launch {
            complianceLedgerRepository.fetchAll().collect {
                _entries.value = it
            }
        }
    }

    fun exportCsv() {
        val csv = reportExportService.exportComplianceLedger(_entries.value)
        _exportedCsv.value = csv
    }
}
