// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.repository

import com.joyousrebellion.mutualaid.core.data.dao.ComplianceLedgerDao
import com.joyousrebellion.mutualaid.core.domain.entities.ComplianceLedger
import com.joyousrebellion.mutualaid.core.domain.repository.ComplianceLedgerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RoomComplianceLedgerRepository @Inject constructor(
    private val dao: ComplianceLedgerDao,
) : ComplianceLedgerRepository {

    override suspend fun insert(entry: ComplianceLedger) =
        dao.insert(entry.toEntity())

    override suspend fun update(entry: ComplianceLedger) =
        dao.update(entry.toEntity())

    override suspend fun delete(entry: ComplianceLedger) =
        dao.delete(entry.toEntity())

    override suspend fun fetchById(id: UUID): ComplianceLedger? =
        dao.fetchById(id)?.toDomain()

    override fun fetchAll(): Flow<List<ComplianceLedger>> =
        dao.fetchAll().map { list -> list.map { it.toDomain() } }

    override fun fetchFlagged(): Flow<List<ComplianceLedger>> =
        dao.fetchFlagged().map { list -> list.map { it.toDomain() } }

    override fun fetchByPeriod(start: Long, end: Long): Flow<List<ComplianceLedger>> =
        dao.fetchByPeriod(start, end).map { list -> list.map { it.toDomain() } }

    override fun fetchByEntityType(entityType: String): Flow<List<ComplianceLedger>> =
        dao.fetchByEntityType(entityType).map { list -> list.map { it.toDomain() } }
}
