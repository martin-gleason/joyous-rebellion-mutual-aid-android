// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.inventory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidItem
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidTransaction
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidItemRepository
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidTransactionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InventoryDashboardViewModel @Inject constructor(
    private val itemRepository: MutualAidItemRepository,
    private val transactionRepository: MutualAidTransactionRepository,
) : ViewModel() {

    private val _categoryCounts = MutableStateFlow<Map<ItemCategory, Int>>(emptyMap())
    val categoryCounts: StateFlow<Map<ItemCategory, Int>> = _categoryCounts.asStateFlow()

    private val _lowStockItems = MutableStateFlow<List<MutualAidItem>>(emptyList())
    val lowStockItems: StateFlow<List<MutualAidItem>> = _lowStockItems.asStateFlow()

    private val _recentTransactions = MutableStateFlow<List<MutualAidTransaction>>(emptyList())
    val recentTransactions: StateFlow<List<MutualAidTransaction>> = _recentTransactions.asStateFlow()

    init {
        viewModelScope.launch {
            itemRepository.fetchAll().collect { items ->
                _categoryCounts.value = items.groupBy { it.category }
                    .mapValues { (_, categoryItems) -> categoryItems.sumOf { it.quantityOnHand } }
            }
        }

        viewModelScope.launch {
            itemRepository.fetchLowStock().collect { items ->
                _lowStockItems.value = items
            }
        }

        viewModelScope.launch {
            transactionRepository.fetchAll().collect { transactions ->
                _recentTransactions.value = transactions.take(20)
            }
        }
    }
}
