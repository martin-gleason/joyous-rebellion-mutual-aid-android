// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.joyousrebellion.mutualaid.core.data.model.RideRequestEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

@Dao
interface RideRequestDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(request: RideRequestEntity)

    @Update
    suspend fun update(request: RideRequestEntity)

    @Delete
    suspend fun delete(request: RideRequestEntity)

    @Query("SELECT * FROM ride_request WHERE id = :id")
    suspend fun fetchById(id: UUID): RideRequestEntity?

    @Query("SELECT * FROM ride_request ORDER BY requestedTime ASC")
    fun fetchAll(): Flow<List<RideRequestEntity>>

    @Query("SELECT * FROM ride_request WHERE status = 'open' ORDER BY requestedTime ASC")
    fun fetchOpen(): Flow<List<RideRequestEntity>>

    @Query("SELECT * FROM ride_request WHERE claimedBy = :driverId ORDER BY requestedTime DESC")
    fun fetchByDriver(driverId: UUID): Flow<List<RideRequestEntity>>

    @Query("SELECT * FROM ride_request WHERE destinationType = :destinationType AND status = 'open' ORDER BY requestedTime ASC")
    fun fetchOpenByDestination(destinationType: String): Flow<List<RideRequestEntity>>
}
