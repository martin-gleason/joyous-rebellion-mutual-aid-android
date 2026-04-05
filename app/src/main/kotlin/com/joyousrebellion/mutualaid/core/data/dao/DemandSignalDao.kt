// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.joyousrebellion.mutualaid.core.data.model.DemandSignalEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

@Dao
interface DemandSignalDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(signal: DemandSignalEntity)

    @Update
    suspend fun update(signal: DemandSignalEntity)

    @Delete
    suspend fun delete(signal: DemandSignalEntity)

    @Query("SELECT * FROM demand_signal WHERE id = :id")
    suspend fun fetchById(id: UUID): DemandSignalEntity?

    @Query("SELECT * FROM demand_signal ORDER BY createdAt DESC")
    fun fetchAll(): Flow<List<DemandSignalEntity>>

    @Query("SELECT * FROM demand_signal WHERE isPublished = 0 ORDER BY createdAt DESC")
    fun fetchUnpublished(): Flow<List<DemandSignalEntity>>

    @Query("SELECT * FROM demand_signal WHERE category = :category ORDER BY periodStart DESC")
    fun fetchByCategory(category: String): Flow<List<DemandSignalEntity>>
}
