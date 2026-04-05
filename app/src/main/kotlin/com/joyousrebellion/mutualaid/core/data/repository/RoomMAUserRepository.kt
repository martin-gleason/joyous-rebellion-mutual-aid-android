// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.repository

import com.joyousrebellion.mutualaid.core.data.dao.MAUserDao
import com.joyousrebellion.mutualaid.core.domain.entities.MAUser
import com.joyousrebellion.mutualaid.core.domain.repository.MAUserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RoomMAUserRepository @Inject constructor(
    private val dao: MAUserDao,
) : MAUserRepository {

    override suspend fun insert(user: MAUser) =
        dao.insert(user.toEntity())

    override suspend fun update(user: MAUser) =
        dao.update(user.toEntity())

    override suspend fun delete(user: MAUser) =
        dao.delete(user.toEntity())

    override suspend fun fetchById(id: UUID): MAUser? =
        dao.fetchById(id)?.toDomain()

    override fun fetchAll(): Flow<List<MAUser>> =
        dao.fetchAll().map { list -> list.map { it.toDomain() } }

    override fun fetchActive(): Flow<List<MAUser>> =
        dao.fetchActive().map { list -> list.map { it.toDomain() } }
}
