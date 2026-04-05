// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.repository

import com.joyousrebellion.mutualaid.core.domain.entities.RideRequest
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface RideRequestRepository {
    suspend fun insert(request: RideRequest)
    suspend fun update(request: RideRequest)
    suspend fun delete(request: RideRequest)
    suspend fun fetchById(id: UUID): RideRequest?
    fun fetchAll(): Flow<List<RideRequest>>
    fun fetchOpen(): Flow<List<RideRequest>>
    fun fetchByDriver(driverId: UUID): Flow<List<RideRequest>>
    fun fetchOpenByDestination(destinationType: String): Flow<List<RideRequest>>
}
