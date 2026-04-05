// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "mutual_aid_site",
    foreignKeys = [
        ForeignKey(
            entity = MAUserEntity::class,
            parentColumns = ["id"],
            childColumns = ["createdBy"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("createdBy")],
)
data class MutualAidSiteEntity(
    @PrimaryKey
    val id: UUID,
    val name: String,
    val address: String? = null,
    val type: String,
    val isActive: Boolean = true,
    val createdBy: UUID,
    val createdAt: Long = System.currentTimeMillis(),
)
