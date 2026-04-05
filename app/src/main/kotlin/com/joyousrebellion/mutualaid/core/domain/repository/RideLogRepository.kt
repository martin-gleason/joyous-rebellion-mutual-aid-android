// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.repository

import com.joyousrebellion.mutualaid.core.domain.entities.RideLog
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface RideLogRepository {
    suspend fun insert(log: RideLog)
    suspend fun update(log: RideLog)
    suspend fun delete(log: RideLog)
    suspend fun fetchById(id: UUID): RideLog?
    fun fetchByDriver(driverId: UUID): Flow<List<RideLog>>
    fun fetchAll(): Flow<List<RideLog>>
    suspend fun totalMileageByDriver(driverId: UUID): Double
}
