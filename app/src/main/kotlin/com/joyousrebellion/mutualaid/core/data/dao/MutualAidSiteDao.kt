// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.joyousrebellion.mutualaid.core.data.model.MutualAidSiteEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

@Dao
interface MutualAidSiteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(site: MutualAidSiteEntity)

    @Update
    suspend fun update(site: MutualAidSiteEntity)

    @Delete
    suspend fun delete(site: MutualAidSiteEntity)

    @Query("SELECT * FROM mutual_aid_site WHERE id = :id")
    suspend fun fetchById(id: UUID): MutualAidSiteEntity?

    @Query("SELECT * FROM mutual_aid_site ORDER BY name ASC")
    fun fetchAll(): Flow<List<MutualAidSiteEntity>>

    @Query("SELECT * FROM mutual_aid_site WHERE isActive = 1 ORDER BY name ASC")
    fun fetchActive(): Flow<List<MutualAidSiteEntity>>
}
