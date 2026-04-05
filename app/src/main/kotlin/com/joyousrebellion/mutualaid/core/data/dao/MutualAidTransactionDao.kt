// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.joyousrebellion.mutualaid.core.data.model.MutualAidTransactionEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

@Dao
interface MutualAidTransactionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(transaction: MutualAidTransactionEntity)

    @Update
    suspend fun update(transaction: MutualAidTransactionEntity)

    @Delete
    suspend fun delete(transaction: MutualAidTransactionEntity)

    @Query("SELECT * FROM mutual_aid_transaction WHERE id = :id")
    suspend fun fetchById(id: UUID): MutualAidTransactionEntity?

    @Query("SELECT * FROM mutual_aid_transaction ORDER BY timestamp DESC")
    fun fetchAll(): Flow<List<MutualAidTransactionEntity>>

    @Query("SELECT * FROM mutual_aid_transaction WHERE siteId = :siteId ORDER BY timestamp DESC")
    fun fetchBySite(siteId: UUID): Flow<List<MutualAidTransactionEntity>>

    @Query("SELECT * FROM mutual_aid_transaction WHERE type = :type ORDER BY timestamp DESC")
    fun fetchByType(type: String): Flow<List<MutualAidTransactionEntity>>

    @Query("SELECT * FROM mutual_aid_transaction WHERE timestamp BETWEEN :from AND :to ORDER BY timestamp DESC")
    fun fetchByDateRange(from: Long, to: Long): Flow<List<MutualAidTransactionEntity>>

    @Query("SELECT * FROM mutual_aid_transaction WHERE resourcePool = :pool ORDER BY timestamp DESC")
    fun fetchByResourcePool(pool: String): Flow<List<MutualAidTransactionEntity>>
}
