// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "demand_signal",
    indices = [
        Index("category"),
        Index("periodStart"),
        Index("isPublished"),
    ],
)
data class DemandSignalEntity(
    @PrimaryKey
    val id: UUID,
    val category: String,
    val subcategory: String? = null,
    val aggregateCount: Int,
    val periodStart: Long,
    val periodEnd: Long,
    val areaLabel: String? = null,
    val isPublished: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
)
