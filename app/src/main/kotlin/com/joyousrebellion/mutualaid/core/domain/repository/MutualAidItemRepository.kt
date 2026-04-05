// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.repository

import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidItem
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface MutualAidItemRepository {
    suspend fun insert(item: MutualAidItem)
    suspend fun update(item: MutualAidItem)
    suspend fun delete(item: MutualAidItem)
    suspend fun fetchById(id: UUID): MutualAidItem?
    fun fetchAll(): Flow<List<MutualAidItem>>
    fun fetchBySite(siteId: UUID): Flow<List<MutualAidItem>>
    fun fetchLowStock(): Flow<List<MutualAidItem>>
    suspend fun adjustQuantity(id: UUID, delta: Int)
}
