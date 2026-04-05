// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.repository

import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidTransaction
import com.joyousrebellion.mutualaid.core.domain.entities.TransactionType
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface MutualAidTransactionRepository {
    suspend fun insert(transaction: MutualAidTransaction)
    suspend fun update(transaction: MutualAidTransaction)
    suspend fun delete(transaction: MutualAidTransaction)
    suspend fun fetchById(id: UUID): MutualAidTransaction?
    fun fetchAll(): Flow<List<MutualAidTransaction>>
    fun fetchBySite(siteId: UUID): Flow<List<MutualAidTransaction>>
    fun fetchByType(type: TransactionType): Flow<List<MutualAidTransaction>>
    fun fetchByDateRange(from: Long, to: Long): Flow<List<MutualAidTransaction>>
}
