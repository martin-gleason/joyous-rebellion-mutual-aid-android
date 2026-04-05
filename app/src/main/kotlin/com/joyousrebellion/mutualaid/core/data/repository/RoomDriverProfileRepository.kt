// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.repository

import com.joyousrebellion.mutualaid.core.data.dao.DriverProfileDao
import com.joyousrebellion.mutualaid.core.domain.entities.DriverProfile
import com.joyousrebellion.mutualaid.core.domain.repository.DriverProfileRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RoomDriverProfileRepository @Inject constructor(
    private val dao: DriverProfileDao,
) : DriverProfileRepository {

    override suspend fun insert(profile: DriverProfile) =
        dao.insert(profile.toEntity())

    override suspend fun update(profile: DriverProfile) =
        dao.update(profile.toEntity())

    override suspend fun delete(profile: DriverProfile) =
        dao.delete(profile.toEntity())

    override suspend fun fetchByUserId(userId: UUID): DriverProfile? =
        dao.fetchByUserId(userId)?.toDomain()

    override fun fetchAll(): Flow<List<DriverProfile>> =
        dao.fetchAll().map { list -> list.map { it.toDomain() } }

    override fun fetchCleared(): Flow<List<DriverProfile>> =
        dao.fetchCleared().map { list -> list.map { it.toDomain() } }
}
