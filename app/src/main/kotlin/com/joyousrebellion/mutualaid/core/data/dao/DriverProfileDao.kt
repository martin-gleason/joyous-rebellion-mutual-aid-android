// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.joyousrebellion.mutualaid.core.data.model.DriverProfileEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

@Dao
interface DriverProfileDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(profile: DriverProfileEntity)

    @Update
    suspend fun update(profile: DriverProfileEntity)

    @Delete
    suspend fun delete(profile: DriverProfileEntity)

    @Query("SELECT * FROM driver_profile WHERE userId = :userId")
    suspend fun fetchByUserId(userId: UUID): DriverProfileEntity?

    @Query("SELECT * FROM driver_profile ORDER BY userId ASC")
    fun fetchAll(): Flow<List<DriverProfileEntity>>

    @Query("SELECT * FROM driver_profile WHERE safetyStatus = 'cleared' ORDER BY userId ASC")
    fun fetchCleared(): Flow<List<DriverProfileEntity>>
}
