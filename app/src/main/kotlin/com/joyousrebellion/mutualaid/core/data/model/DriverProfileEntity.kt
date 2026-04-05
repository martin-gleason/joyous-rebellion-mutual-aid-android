// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "driver_profile",
    foreignKeys = [
        ForeignKey(
            entity = MAUserEntity::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE,
        ),
        ForeignKey(
            entity = MAUserEntity::class,
            parentColumns = ["id"],
            childColumns = ["verifiedBy"],
            onDelete = ForeignKey.SET_NULL,
        ),
    ],
    indices = [
        Index("userId"),
        Index("verifiedBy"),
        Index("safetyStatus"),
    ],
)
data class DriverProfileEntity(
    @PrimaryKey
    val userId: UUID,
    val licenseVerified: Boolean = false,
    val insuranceVerified: Boolean = false,
    val insuranceExpiry: Long? = null,
    val safetyStatus: String,
    val safetyNotes: String? = null,
    val verifiedAt: Long? = null,
    val verifiedBy: UUID? = null,
)
