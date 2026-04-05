// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.compliance

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.ComplianceLedger
import com.joyousrebellion.mutualaid.core.domain.repository.ComplianceLedgerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ComminglingFlagsViewModel @Inject constructor(
    private val complianceLedgerRepository: ComplianceLedgerRepository,
) : ViewModel() {

    private val _flaggedEntries = MutableStateFlow<List<ComplianceLedger>>(emptyList())
    val flaggedEntries: StateFlow<List<ComplianceLedger>> = _flaggedEntries.asStateFlow()

    init {
        viewModelScope.launch {
            complianceLedgerRepository.fetchFlagged().collect {
                _flaggedEntries.value = it
            }
        }
    }
}
