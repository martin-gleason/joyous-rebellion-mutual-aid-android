// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "ride_request",
    foreignKeys = [
        ForeignKey(
            entity = MAUserEntity::class,
            parentColumns = ["id"],
            childColumns = ["requestedBy"],
            onDelete = ForeignKey.SET_NULL,
        ),
        ForeignKey(
            entity = MutualAidSiteEntity::class,
            parentColumns = ["id"],
            childColumns = ["originSiteId"],
            onDelete = ForeignKey.SET_NULL,
        ),
        ForeignKey(
            entity = MAUserEntity::class,
            parentColumns = ["id"],
            childColumns = ["claimedBy"],
            onDelete = ForeignKey.SET_NULL,
        ),
    ],
    indices = [
        Index("requestedBy"),
        Index("originSiteId"),
        Index("claimedBy"),
        Index("status"),
        Index("requestedTime"),
    ],
)
data class RideRequestEntity(
    @PrimaryKey
    val id: UUID,
    val destinationType: String,
    val pickupArea: String,
    val pickupAddress: String? = null,
    val destinationArea: String,
    val requestedTime: Long,
    val isRecurring: Boolean = false,
    val recurrencePattern: String? = null,
    val requestedBy: UUID? = null,
    val originSiteId: UUID? = null,
    val status: String,
    val claimedBy: UUID? = null,
    val createdAt: Long = System.currentTimeMillis(),
)
