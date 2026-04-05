// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.joyousrebellion.mutualaid.core.data.model.MAUserEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

@Dao
interface MAUserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: MAUserEntity)

    @Update
    suspend fun update(user: MAUserEntity)

    @Delete
    suspend fun delete(user: MAUserEntity)

    @Query("SELECT * FROM user WHERE id = :id")
    suspend fun fetchById(id: UUID): MAUserEntity?

    @Query("SELECT * FROM user ORDER BY displayName ASC")
    fun fetchAll(): Flow<List<MAUserEntity>>

    @Query("SELECT * FROM user WHERE isActive = 1 ORDER BY displayName ASC")
    fun fetchActive(): Flow<List<MAUserEntity>>
}
