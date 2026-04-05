// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.settings

import androidx.lifecycle.ViewModel
import com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class DataSharingConfigViewModel @Inject constructor() : ViewModel() {

    private val _sharingEnabled = MutableStateFlow(false)
    val sharingEnabled: StateFlow<Boolean> = _sharingEnabled.asStateFlow()

    private val _selectedCategories = MutableStateFlow<Set<ItemCategory>>(emptySet())
    val selectedCategories: StateFlow<Set<ItemCategory>> = _selectedCategories.asStateFlow()

    fun toggleSharing() {
        _sharingEnabled.value = !_sharingEnabled.value
    }

    fun toggleCategory(category: ItemCategory) {
        val current = _selectedCategories.value.toMutableSet()
        if (category in current) {
            current.remove(category)
        } else {
            current.add(category)
        }
        _selectedCategories.value = current
    }

    fun selectAllCategories() {
        _selectedCategories.value = ItemCategory.entries.toSet()
    }

    fun clearAllCategories() {
        _selectedCategories.value = emptySet()
    }
}
