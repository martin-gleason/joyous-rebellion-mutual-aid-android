// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.sites

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidSite
import com.joyousrebellion.mutualaid.core.domain.entities.SiteType
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidSiteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class SiteFormViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val siteRepository: MutualAidSiteRepository,
) : ViewModel() {

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name.asStateFlow()

    private val _address = MutableStateFlow("")
    val address: StateFlow<String> = _address.asStateFlow()

    private val _siteType = MutableStateFlow(SiteType.permanent)
    val siteType: StateFlow<SiteType> = _siteType.asStateFlow()

    private val _isActive = MutableStateFlow(true)
    val isActive: StateFlow<Boolean> = _isActive.asStateFlow()

    private val _saved = MutableStateFlow(false)
    val saved: StateFlow<Boolean> = _saved.asStateFlow()

    private val _isEditing = MutableStateFlow(false)
    val isEditing: StateFlow<Boolean> = _isEditing.asStateFlow()

    private var existingSite: MutualAidSite? = null

    init {
        val siteIdParam = savedStateHandle.get<String>("siteId")
        if (siteIdParam != null && siteIdParam != "new") {
            viewModelScope.launch {
                val siteId = try { UUID.fromString(siteIdParam) } catch (_: Exception) { null }
                if (siteId != null) {
                    siteRepository.fetchById(siteId)?.let { site ->
                        existingSite = site
                        _isEditing.value = true
                        _name.value = site.name
                        _address.value = site.address ?: ""
                        _siteType.value = site.type
                        _isActive.value = site.isActive
                    }
                }
            }
        }
    }

    fun updateName(value: String) { _name.value = value }
    fun updateAddress(value: String) { _address.value = value }
    fun selectSiteType(type: SiteType) { _siteType.value = type }
    fun toggleActive(active: Boolean) { _isActive.value = active }

    fun save() {
        val siteName = _name.value.trim()
        if (siteName.isBlank()) return

        viewModelScope.launch {
            val existing = existingSite
            if (existing != null) {
                siteRepository.update(
                    existing.copy(
                        name = siteName,
                        address = _address.value.ifBlank { null },
                        type = _siteType.value,
                        isActive = _isActive.value,
                    ),
                )
            } else {
                siteRepository.insert(
                    MutualAidSite(
                        name = siteName,
                        address = _address.value.ifBlank { null },
                        type = _siteType.value,
                        isActive = _isActive.value,
                        createdBy = UUID.randomUUID(), // placeholder until auth provides current user
                    ),
                )
            }
            _saved.value = true
        }
    }
}
