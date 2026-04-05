// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.joyousrebellion.mutualaid.core.data.model.MutualAidItemEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

@Dao
interface MutualAidItemDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: MutualAidItemEntity)

    @Update
    suspend fun update(item: MutualAidItemEntity)

    @Delete
    suspend fun delete(item: MutualAidItemEntity)

    @Query("SELECT * FROM mutual_aid_item WHERE id = :id")
    suspend fun fetchById(id: UUID): MutualAidItemEntity?

    @Query("SELECT * FROM mutual_aid_item ORDER BY category ASC")
    fun fetchAll(): Flow<List<MutualAidItemEntity>>

    @Query("SELECT * FROM mutual_aid_item WHERE siteId = :siteId ORDER BY category ASC")
    fun fetchBySite(siteId: UUID): Flow<List<MutualAidItemEntity>>

    @Query("SELECT * FROM mutual_aid_item WHERE quantityOnHand <= lowStockThreshold")
    fun fetchLowStock(): Flow<List<MutualAidItemEntity>>

    @Query("UPDATE mutual_aid_item SET quantityOnHand = :newQuantity, lastUpdated = :now WHERE id = :id")
    suspend fun updateQuantity(id: UUID, newQuantity: Int, now: Long = System.currentTimeMillis())
}
