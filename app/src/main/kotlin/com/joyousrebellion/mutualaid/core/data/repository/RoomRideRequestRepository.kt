// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.repository

import com.joyousrebellion.mutualaid.core.data.dao.RideRequestDao
import com.joyousrebellion.mutualaid.core.domain.entities.RideRequest
import com.joyousrebellion.mutualaid.core.domain.repository.RideRequestRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RoomRideRequestRepository @Inject constructor(
    private val dao: RideRequestDao,
) : RideRequestRepository {

    override suspend fun insert(request: RideRequest) =
        dao.insert(request.toEntity())

    override suspend fun update(request: RideRequest) =
        dao.update(request.toEntity())

    override suspend fun delete(request: RideRequest) =
        dao.delete(request.toEntity())

    override suspend fun fetchById(id: UUID): RideRequest? =
        dao.fetchById(id)?.toDomain()

    override fun fetchAll(): Flow<List<RideRequest>> =
        dao.fetchAll().map { list -> list.map { it.toDomain() } }

    override fun fetchOpen(): Flow<List<RideRequest>> =
        dao.fetchOpen().map { list -> list.map { it.toDomain() } }

    override fun fetchByDriver(driverId: UUID): Flow<List<RideRequest>> =
        dao.fetchByDriver(driverId).map { list -> list.map { it.toDomain() } }

    override fun fetchOpenByDestination(destinationType: String): Flow<List<RideRequest>> =
        dao.fetchOpenByDestination(destinationType).map { list -> list.map { it.toDomain() } }
}
