// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.joyousrebellion.mutualaid.core.data.model.RideLogEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

@Dao
interface RideLogDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(log: RideLogEntity)

    @Update
    suspend fun update(log: RideLogEntity)

    @Delete
    suspend fun delete(log: RideLogEntity)

    @Query("SELECT * FROM ride_log WHERE id = :id")
    suspend fun fetchById(id: UUID): RideLogEntity?

    @Query("SELECT * FROM ride_log WHERE driverId = :driverId ORDER BY completedAt DESC")
    fun fetchByDriver(driverId: UUID): Flow<List<RideLogEntity>>

    @Query("SELECT * FROM ride_log ORDER BY completedAt DESC")
    fun fetchAll(): Flow<List<RideLogEntity>>

    @Query("SELECT COALESCE(SUM(mileage), 0.0) FROM ride_log WHERE driverId = :driverId")
    suspend fun totalMileageByDriver(driverId: UUID): Double
}
