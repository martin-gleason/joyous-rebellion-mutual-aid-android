// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.inventory

import androidx.lifecycle.SavedStateHandle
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
class TransferFormViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val siteRepository: MutualAidSiteRepository,
    private val itemRepository: MutualAidItemRepository,
    private val transactionRepository: MutualAidTransactionRepository,
) : ViewModel() {

    private val _sites = MutableStateFlow<List<MutualAidSite>>(emptyList())
    val sites: StateFlow<List<MutualAidSite>> = _sites.asStateFlow()

    private val _fromSite = MutableStateFlow<MutualAidSite?>(null)
    val fromSite: StateFlow<MutualAidSite?> = _fromSite.asStateFlow()

    private val _toSite = MutableStateFlow<MutualAidSite?>(null)
    val toSite: StateFlow<MutualAidSite?> = _toSite.asStateFlow()

    private val _selectedCategory = MutableStateFlow(ItemCategory.clothing)
    val selectedCategory: StateFlow<ItemCategory> = _selectedCategory.asStateFlow()

    private val _quantity = MutableStateFlow("")
    val quantity: StateFlow<String> = _quantity.asStateFlow()

    private val _notes = MutableStateFlow("")
    val notes: StateFlow<String> = _notes.asStateFlow()

    private val _saved = MutableStateFlow(false)
    val saved: StateFlow<Boolean> = _saved.asStateFlow()

    private val fromSiteId: UUID? = savedStateHandle.get<String>("fromSiteId")?.let {
        try { UUID.fromString(it) } catch (_: Exception) { null }
    }

    init {
        viewModelScope.launch {
            siteRepository.fetchActive().collect { activeSites ->
                _sites.value = activeSites
                if (_fromSite.value == null && fromSiteId != null) {
                    _fromSite.value = activeSites.find { it.id == fromSiteId }
                }
            }
        }
    }

    fun selectFromSite(site: MutualAidSite) { _fromSite.value = site }
    fun selectToSite(site: MutualAidSite) { _toSite.value = site }
    fun selectCategory(category: ItemCategory) { _selectedCategory.value = category }
    fun updateQuantity(value: String) { _quantity.value = value.filter { it.isDigit() } }
    fun updateNotes(value: String) { _notes.value = value }

    fun save() {
        val from = _fromSite.value ?: return
        val to = _toSite.value ?: return
        if (from.id == to.id) return
        val qty = _quantity.value.toIntOrNull() ?: return
        if (qty <= 0) return

        viewModelScope.launch {
            // Transfer out from source site
            transactionRepository.insert(
                MutualAidTransaction(
                    type = TransactionType.transferOut,
                    siteId = from.id,
                    transferSiteId = to.id,
                    itemCategory = _selectedCategory.value,
                    quantity = qty,
                    resourcePool = ResourcePool.mutualAid,
                    loggedBy = from.createdBy,
                    notes = _notes.value.ifBlank { null },
                ),
            )

            // Transfer in to destination site
            transactionRepository.insert(
                MutualAidTransaction(
                    type = TransactionType.transferIn,
                    siteId = to.id,
                    transferSiteId = from.id,
                    itemCategory = _selectedCategory.value,
                    quantity = qty,
                    resourcePool = ResourcePool.mutualAid,
                    loggedBy = from.createdBy,
                    notes = _notes.value.ifBlank { null },
                ),
            )

            // Adjust item quantities at both sites
            var fromItems = emptyList<MutualAidItem>()
            itemRepository.fetchBySite(from.id).collect { fromItems = it; return@collect }
            val fromItem = fromItems.find { it.category == _selectedCategory.value }
            if (fromItem != null) {
                itemRepository.adjustQuantity(fromItem.id, -qty)
            }

            var toItems = emptyList<MutualAidItem>()
            itemRepository.fetchBySite(to.id).collect { toItems = it; return@collect }
            val toItem = toItems.find { it.category == _selectedCategory.value }
            if (toItem != null) {
                itemRepository.adjustQuantity(toItem.id, qty)
            } else {
                itemRepository.insert(
                    MutualAidItem(
                        siteId = to.id,
                        category = _selectedCategory.value,
                        quantityOnHand = qty,
                    ),
                )
            }

            _saved.value = true
        }
    }
}
