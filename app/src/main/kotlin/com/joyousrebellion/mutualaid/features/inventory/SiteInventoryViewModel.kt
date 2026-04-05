// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.inventory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidItem
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidItemRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class SiteInventoryViewModel @Inject constructor(
    private val itemRepository: MutualAidItemRepository,
) : ViewModel() {

    private val _items = MutableStateFlow<List<MutualAidItem>>(emptyList())
    val items: StateFlow<List<MutualAidItem>> = _items.asStateFlow()

    private val _categoryFilter = MutableStateFlow<ItemCategory?>(null)
    val categoryFilter: StateFlow<ItemCategory?> = _categoryFilter.asStateFlow()

    private var allItems: List<MutualAidItem> = emptyList()

    fun loadSite(siteId: UUID) {
        viewModelScope.launch {
            itemRepository.fetchBySite(siteId).collect { items ->
                allItems = items
                applyFilter()
            }
        }
    }

    fun setFilter(category: ItemCategory?) {
        _categoryFilter.value = category
        applyFilter()
    }

    private fun applyFilter() {
        val filter = _categoryFilter.value
        _items.value = if (filter != null) {
            allItems.filter { it.category == filter }
        } else {
            allItems
        }
    }
}
