// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.repository

import com.joyousrebellion.mutualaid.core.data.dao.MutualAidSiteDao
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidSite
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidSiteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RoomMutualAidSiteRepository @Inject constructor(
    private val dao: MutualAidSiteDao,
) : MutualAidSiteRepository {

    override suspend fun insert(site: MutualAidSite) =
        dao.insert(site.toEntity())

    override suspend fun update(site: MutualAidSite) =
        dao.update(site.toEntity())

    override suspend fun delete(site: MutualAidSite) =
        dao.delete(site.toEntity())

    override suspend fun fetchById(id: UUID): MutualAidSite? =
        dao.fetchById(id)?.toDomain()

    override fun fetchAll(): Flow<List<MutualAidSite>> =
        dao.fetchAll().map { list -> list.map { it.toDomain() } }

    override fun fetchActive(): Flow<List<MutualAidSite>> =
        dao.fetchActive().map { list -> list.map { it.toDomain() } }
}
