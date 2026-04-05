// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "mutual_aid_transaction",
    foreignKeys = [
        ForeignKey(
            entity = MutualAidSiteEntity::class,
            parentColumns = ["id"],
            childColumns = ["siteId"],
            onDelete = ForeignKey.CASCADE,
        ),
        ForeignKey(
            entity = MAUserEntity::class,
            parentColumns = ["id"],
            childColumns = ["loggedBy"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [
        Index("siteId"),
        Index("loggedBy"),
        Index("type"),
        Index("timestamp"),
        Index("resourcePool"),
    ],
)
data class MutualAidTransactionEntity(
    @PrimaryKey
    val id: UUID,
    val type: String,
    val siteId: UUID,
    val transferSiteId: UUID? = null,
    val itemCategory: String,
    val subcategory: String? = null,
    val quantity: Int,
    val resourcePool: String,
    val loggedBy: UUID,
    val donorName: String? = null,
    val timestamp: Long = System.currentTimeMillis(),
    val notes: String? = null,
)
