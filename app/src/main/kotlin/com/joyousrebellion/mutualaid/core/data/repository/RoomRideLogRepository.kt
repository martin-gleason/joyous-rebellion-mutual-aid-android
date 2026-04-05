// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.repository

import com.joyousrebellion.mutualaid.core.data.dao.RideLogDao
import com.joyousrebellion.mutualaid.core.domain.entities.RideLog
import com.joyousrebellion.mutualaid.core.domain.repository.RideLogRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RoomRideLogRepository @Inject constructor(
    private val dao: RideLogDao,
) : RideLogRepository {

    override suspend fun insert(log: RideLog) =
        dao.insert(log.toEntity())

    override suspend fun update(log: RideLog) =
        dao.update(log.toEntity())

    override suspend fun delete(log: RideLog) =
        dao.delete(log.toEntity())

    override suspend fun fetchById(id: UUID): RideLog? =
        dao.fetchById(id)?.toDomain()

    override fun fetchByDriver(driverId: UUID): Flow<List<RideLog>> =
        dao.fetchByDriver(driverId).map { list -> list.map { it.toDomain() } }

    override fun fetchAll(): Flow<List<RideLog>> =
        dao.fetchAll().map { list -> list.map { it.toDomain() } }

    override suspend fun totalMileageByDriver(driverId: UUID): Double =
        dao.totalMileageByDriver(driverId)
}
