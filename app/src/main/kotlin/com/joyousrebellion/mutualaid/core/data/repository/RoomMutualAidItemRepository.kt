// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.repository

import com.joyousrebellion.mutualaid.core.data.dao.MutualAidItemDao
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidItem
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidItemRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RoomMutualAidItemRepository @Inject constructor(
    private val dao: MutualAidItemDao,
) : MutualAidItemRepository {

    override suspend fun insert(item: MutualAidItem) =
        dao.insert(item.toEntity())

    override suspend fun update(item: MutualAidItem) =
        dao.update(item.toEntity())

    override suspend fun delete(item: MutualAidItem) =
        dao.delete(item.toEntity())

    override suspend fun fetchById(id: UUID): MutualAidItem? =
        dao.fetchById(id)?.toDomain()

    override fun fetchAll(): Flow<List<MutualAidItem>> =
        dao.fetchAll().map { list -> list.map { it.toDomain() } }

    override fun fetchBySite(siteId: UUID): Flow<List<MutualAidItem>> =
        dao.fetchBySite(siteId).map { list -> list.map { it.toDomain() } }

    override fun fetchLowStock(): Flow<List<MutualAidItem>> =
        dao.fetchLowStock().map { list -> list.map { it.toDomain() } }

    override suspend fun adjustQuantity(id: UUID, delta: Int) {
        val existing = dao.fetchById(id) ?: return
        val newQuantity = (existing.quantityOnHand + delta).coerceAtLeast(0)
        dao.updateQuantity(id, newQuantity)
    }
}
