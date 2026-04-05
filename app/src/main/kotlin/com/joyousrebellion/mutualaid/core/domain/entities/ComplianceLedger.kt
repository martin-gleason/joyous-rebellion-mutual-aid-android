// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.entities

import kotlinx.serialization.Serializable
import java.util.UUID

/**
 * Tracks resource pool usage and flags potential commingling violations.
 */
@Serializable
data class ComplianceLedger(
    @Serializable(with = UUIDSerializer::class)
    val id: UUID = UUID.randomUUID(),
    val entityType: EntityType,
    val resourcePool: ResourcePool,
    @Serializable(with = NullableUUIDSerializer::class)
    val transactionId: UUID? = null,
    val amount: Double,
    val description: String,
    val isFlagged: Boolean = false,
    val flagReason: String? = null,
    val periodStart: Long,
    val periodEnd: Long,
    val createdAt: Long = System.currentTimeMillis(),
)
