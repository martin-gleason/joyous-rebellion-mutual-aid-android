// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.inventory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidItem
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidSite
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidTransaction
import com.joyousrebellion.mutualaid.core.domain.entities.ResourcePool
import com.joyousrebellion.mutualaid.core.domain.entities.TransactionType
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidItemRepository
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidSiteRepository
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidTransactionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class IntakeFormViewModel @Inject constructor(
    private val siteRepository: MutualAidSiteRepository,
    private val itemRepository: MutualAidItemRepository,
    private val transactionRepository: MutualAidTransactionRepository,
) : ViewModel() {

    private val _sites = MutableStateFlow<List<MutualAidSite>>(emptyList())
    val sites: StateFlow<List<MutualAidSite>> = _sites.asStateFlow()

    private val _selectedSite = MutableStateFlow<MutualAidSite?>(null)
    val selectedSite: StateFlow<MutualAidSite?> = _selectedSite.asStateFlow()

    private val _selectedCategory = MutableStateFlow(ItemCategory.clothing)
    val selectedCategory: StateFlow<ItemCategory> = _selectedCategory.asStateFlow()

    private val _subcategory = MutableStateFlow("")
    val subcategory: StateFlow<String> = _subcategory.asStateFlow()

    private val _quantity = MutableStateFlow("")
    val quantity: StateFlow<String> = _quantity.asStateFlow()

    private val _donorName = MutableStateFlow("")
    val donorName: StateFlow<String> = _donorName.asStateFlow()

    private val _resourcePool = MutableStateFlow(ResourcePool.mutualAid)
    val resourcePool: StateFlow<ResourcePool> = _resourcePool.asStateFlow()

    private val _notes = MutableStateFlow("")
    val notes: StateFlow<String> = _notes.asStateFlow()

    private val _saved = MutableStateFlow(false)
    val saved: StateFlow<Boolean> = _saved.asStateFlow()

    init {
        viewModelScope.launch {
            siteRepository.fetchActive().collect { activeSites ->
                _sites.value = activeSites
                if (_selectedSite.value == null && activeSites.isNotEmpty()) {
                    _selectedSite.value = activeSites.first()
                }
            }
        }
    }

    fun selectSite(site: MutualAidSite) { _selectedSite.value = site }
    fun selectCategory(category: ItemCategory) { _selectedCategory.value = category }
    fun updateSubcategory(value: String) { _subcategory.value = value }
    fun updateQuantity(value: String) { _quantity.value = value.filter { it.isDigit() } }
    fun updateDonorName(value: String) { _donorName.value = value }
    fun selectResourcePool(pool: ResourcePool) { _resourcePool.value = pool }
    fun updateNotes(value: String) { _notes.value = value }

    fun save() {
        val site = _selectedSite.value ?: return
        val qty = _quantity.value.toIntOrNull() ?: return
        if (qty <= 0) return

        viewModelScope.launch {
            val transaction = MutualAidTransaction(
                type = TransactionType.intake,
                siteId = site.id,
                itemCategory = _selectedCategory.value,
                subcategory = _subcategory.value.ifBlank { null },
                quantity = qty,
                resourcePool = _resourcePool.value,
                loggedBy = site.createdBy,
                donorName = _donorName.value.ifBlank { null },
                notes = _notes.value.ifBlank { null },
            )
            transactionRepository.insert(transaction)

            // Find existing item or create one, then adjust quantity
            var items = emptyList<MutualAidItem>()
            itemRepository.fetchBySite(site.id).collect { items = it; return@collect }
            val existing = items.find {
                it.category == _selectedCategory.value &&
                    it.subcategory == _subcategory.value.ifBlank { null }
            }

            if (existing != null) {
                itemRepository.adjustQuantity(existing.id, qty)
            } else {
                itemRepository.insert(
                    MutualAidItem(
                        siteId = site.id,
                        category = _selectedCategory.value,
                        subcategory = _subcategory.value.ifBlank { null },
                        quantityOnHand = qty,
                    ),
                )
            }

            _saved.value = true
        }
    }
}
