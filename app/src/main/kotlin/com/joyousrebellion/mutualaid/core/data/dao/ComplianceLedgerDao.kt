// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.joyousrebellion.mutualaid.core.data.model.ComplianceLedgerEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

@Dao
interface ComplianceLedgerDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: ComplianceLedgerEntity)

    @Update
    suspend fun update(entry: ComplianceLedgerEntity)

    @Delete
    suspend fun delete(entry: ComplianceLedgerEntity)

    @Query("SELECT * FROM compliance_ledger WHERE id = :id")
    suspend fun fetchById(id: UUID): ComplianceLedgerEntity?

    @Query("SELECT * FROM compliance_ledger ORDER BY createdAt DESC")
    fun fetchAll(): Flow<List<ComplianceLedgerEntity>>

    @Query("SELECT * FROM compliance_ledger WHERE isFlagged = 1 ORDER BY createdAt DESC")
    fun fetchFlagged(): Flow<List<ComplianceLedgerEntity>>

    @Query("SELECT * FROM compliance_ledger WHERE periodStart >= :start AND periodEnd <= :end ORDER BY createdAt DESC")
    fun fetchByPeriod(start: Long, end: Long): Flow<List<ComplianceLedgerEntity>>

    @Query("SELECT * FROM compliance_ledger WHERE entityType = :entityType ORDER BY createdAt DESC")
    fun fetchByEntityType(entityType: String): Flow<List<ComplianceLedgerEntity>>
}
