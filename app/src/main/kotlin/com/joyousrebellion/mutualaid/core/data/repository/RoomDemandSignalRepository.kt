// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.repository

import com.joyousrebellion.mutualaid.core.data.dao.DemandSignalDao
import com.joyousrebellion.mutualaid.core.domain.entities.DemandSignal
import com.joyousrebellion.mutualaid.core.domain.repository.DemandSignalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RoomDemandSignalRepository @Inject constructor(
    private val dao: DemandSignalDao,
) : DemandSignalRepository {

    override suspend fun insert(signal: DemandSignal) =
        dao.insert(signal.toEntity())

    override suspend fun update(signal: DemandSignal) =
        dao.update(signal.toEntity())

    override suspend fun delete(signal: DemandSignal) =
        dao.delete(signal.toEntity())

    override suspend fun fetchById(id: UUID): DemandSignal? =
        dao.fetchById(id)?.toDomain()

    override fun fetchAll(): Flow<List<DemandSignal>> =
        dao.fetchAll().map { list -> list.map { it.toDomain() } }

    override fun fetchUnpublished(): Flow<List<DemandSignal>> =
        dao.fetchUnpublished().map { list -> list.map { it.toDomain() } }

    override fun fetchByCategory(category: String): Flow<List<DemandSignal>> =
        dao.fetchByCategory(category).map { list -> list.map { it.toDomain() } }
}
