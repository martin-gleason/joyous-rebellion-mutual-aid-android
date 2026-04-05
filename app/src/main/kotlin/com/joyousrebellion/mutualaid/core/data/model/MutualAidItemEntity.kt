// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "mutual_aid_item",
    foreignKeys = [
        ForeignKey(
            entity = MutualAidSiteEntity::class,
            parentColumns = ["id"],
            childColumns = ["siteId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [
        Index("siteId"),
        Index("category"),
    ],
)
data class MutualAidItemEntity(
    @PrimaryKey
    val id: UUID,
    val siteId: UUID,
    val category: String,
    val subcategory: String? = null,
    val quantityOnHand: Int = 0,
    val lowStockThreshold: Int = 5,
    val lastUpdated: Long = System.currentTimeMillis(),
)
