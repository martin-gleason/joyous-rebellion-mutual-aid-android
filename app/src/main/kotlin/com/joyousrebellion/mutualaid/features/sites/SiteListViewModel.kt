// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.sites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidSite
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidSiteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SiteListViewModel @Inject constructor(
    private val siteRepository: MutualAidSiteRepository,
) : ViewModel() {

    private val _sites = MutableStateFlow<List<MutualAidSite>>(emptyList())
    val sites: StateFlow<List<MutualAidSite>> = _sites.asStateFlow()

    init {
        viewModelScope.launch {
            siteRepository.fetchAll().collect { allSites ->
                _sites.value = allSites
            }
        }
    }
}
