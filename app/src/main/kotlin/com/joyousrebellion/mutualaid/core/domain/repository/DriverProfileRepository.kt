// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.repository

import com.joyousrebellion.mutualaid.core.domain.entities.DriverProfile
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface DriverProfileRepository {
    suspend fun insert(profile: DriverProfile)
    suspend fun update(profile: DriverProfile)
    suspend fun delete(profile: DriverProfile)
    suspend fun fetchByUserId(userId: UUID): DriverProfile?
    fun fetchAll(): Flow<List<DriverProfile>>
    fun fetchCleared(): Flow<List<DriverProfile>>
}
