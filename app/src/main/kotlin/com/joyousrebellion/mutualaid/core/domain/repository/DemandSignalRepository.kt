// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.repository

import com.joyousrebellion.mutualaid.core.domain.entities.DemandSignal
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface DemandSignalRepository {
    suspend fun insert(signal: DemandSignal)
    suspend fun update(signal: DemandSignal)
    suspend fun delete(signal: DemandSignal)
    suspend fun fetchById(id: UUID): DemandSignal?
    fun fetchAll(): Flow<List<DemandSignal>>
    fun fetchUnpublished(): Flow<List<DemandSignal>>
    fun fetchByCategory(category: String): Flow<List<DemandSignal>>
}
