// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.repository

import com.joyousrebellion.mutualaid.core.domain.entities.MAUser
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface MAUserRepository {
    suspend fun insert(user: MAUser)
    suspend fun update(user: MAUser)
    suspend fun delete(user: MAUser)
    suspend fun fetchById(id: UUID): MAUser?
    fun fetchAll(): Flow<List<MAUser>>
    fun fetchActive(): Flow<List<MAUser>>
}
