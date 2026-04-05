// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.repository

import com.joyousrebellion.mutualaid.core.domain.entities.ComplianceLedger
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface ComplianceLedgerRepository {
    suspend fun insert(entry: ComplianceLedger)
    suspend fun update(entry: ComplianceLedger)
    suspend fun delete(entry: ComplianceLedger)
    suspend fun fetchById(id: UUID): ComplianceLedger?
    fun fetchAll(): Flow<List<ComplianceLedger>>
    fun fetchFlagged(): Flow<List<ComplianceLedger>>
    fun fetchByPeriod(start: Long, end: Long): Flow<List<ComplianceLedger>>
    fun fetchByEntityType(entityType: String): Flow<List<ComplianceLedger>>
}
