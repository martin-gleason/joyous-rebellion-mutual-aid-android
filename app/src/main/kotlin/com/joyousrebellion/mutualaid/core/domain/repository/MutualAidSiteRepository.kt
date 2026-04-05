// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.repository

import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidSite
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface MutualAidSiteRepository {
    suspend fun insert(site: MutualAidSite)
    suspend fun update(site: MutualAidSite)
    suspend fun delete(site: MutualAidSite)
    suspend fun fetchById(id: UUID): MutualAidSite?
    fun fetchAll(): Flow<List<MutualAidSite>>
    fun fetchActive(): Flow<List<MutualAidSite>>
}
