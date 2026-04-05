// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "ride_log",
    foreignKeys = [
        ForeignKey(
            entity = RideRequestEntity::class,
            parentColumns = ["id"],
            childColumns = ["requestId"],
            onDelete = ForeignKey.CASCADE,
        ),
        ForeignKey(
            entity = MAUserEntity::class,
            parentColumns = ["id"],
            childColumns = ["driverId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [
        Index("requestId"),
        Index("driverId"),
        Index("completedAt"),
        Index("reimbursementStatus"),
    ],
)
data class RideLogEntity(
    @PrimaryKey
    val id: UUID,
    val requestId: UUID,
    val driverId: UUID,
    val mileage: Double,
    val durationMinutes: Int,
    val completedAt: Long = System.currentTimeMillis(),
    val reimbursementStatus: String,
    val notes: String? = null,
)
