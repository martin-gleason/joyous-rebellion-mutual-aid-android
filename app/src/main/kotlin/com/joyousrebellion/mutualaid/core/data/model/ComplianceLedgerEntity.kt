// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "compliance_ledger",
    indices = [
        Index("entityType"),
        Index("resourcePool"),
        Index("isFlagged"),
        Index("periodStart"),
        Index("periodEnd"),
    ],
)
data class ComplianceLedgerEntity(
    @PrimaryKey
    val id: UUID,
    val entityType: String,
    val resourcePool: String,
    val transactionId: UUID? = null,
    val amount: Double,
    val description: String,
    val isFlagged: Boolean = false,
    val flagReason: String? = null,
    val periodStart: Long,
    val periodEnd: Long,
    val createdAt: Long = System.currentTimeMillis(),
)
