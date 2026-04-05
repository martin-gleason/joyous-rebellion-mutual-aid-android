// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.DemandSignal
import com.joyousrebellion.mutualaid.core.domain.repository.DemandSignalRepository
import com.joyousrebellion.mutualaid.features.reports.services.DemandSignalGenerator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DemandSignalPreviewViewModel @Inject constructor(
    private val demandSignalGenerator: DemandSignalGenerator,
    private val demandSignalRepository: DemandSignalRepository,
) : ViewModel() {

    private val _signals = MutableStateFlow<List<DemandSignal>>(emptyList())
    val signals: StateFlow<List<DemandSignal>> = _signals.asStateFlow()

    init {
        viewModelScope.launch {
            demandSignalRepository.fetchUnpublished().collect {
                _signals.value = it
            }
        }
    }

    fun generatePreview() {
        viewModelScope.launch {
            // Generate signals for the last 30 days
            val now = System.currentTimeMillis()
            val thirtyDaysAgo = now - (30L * 24 * 60 * 60 * 1000)
            val generated = demandSignalGenerator.generateSignals(thirtyDaysAgo, now)
            _signals.value = generated
        }
    }

    fun publishAll() {
        viewModelScope.launch {
            _signals.value.filter { !it.isPublished }.forEach { signal ->
                demandSignalRepository.update(signal.copy(isPublished = true))
            }
            // Refresh
            demandSignalRepository.fetchUnpublished().collect {
                _signals.value = it
            }
        }
    }
}
