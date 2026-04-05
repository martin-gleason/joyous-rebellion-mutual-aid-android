// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.entities

import kotlinx.serialization.Serializable
import java.util.UUID

/**
 * A completed ride record — mileage, duration, and reimbursement tracking.
 */
@Serializable
data class RideLog(
    @Serializable(with = UUIDSerializer::class)
    val id: UUID = UUID.randomUUID(),
    @Serializable(with = UUIDSerializer::class)
    val requestId: UUID,
    @Serializable(with = UUIDSerializer::class)
    val driverId: UUID,
    val mileage: Double,
    val durationMinutes: Int,
    val completedAt: Long = System.currentTimeMillis(),
    val reimbursementStatus: ReimbursementStatus = ReimbursementStatus.pending,
    val notes: String? = null,
)
