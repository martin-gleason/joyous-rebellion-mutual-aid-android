// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.entities

import kotlinx.serialization.Serializable
import java.util.UUID

/**
 * A request for a ride — posted by a community member or volunteer.
 */
@Serializable
data class RideRequest(
    @Serializable(with = UUIDSerializer::class)
    val id: UUID = UUID.randomUUID(),
    val destinationType: DestinationType,
    val pickupArea: String,
    val pickupAddress: String? = null,
    val destinationArea: String,
    val requestedTime: Long,
    val isRecurring: Boolean = false,
    val recurrencePattern: String? = null,
    @Serializable(with = NullableUUIDSerializer::class)
    val requestedBy: UUID? = null,
    @Serializable(with = NullableUUIDSerializer::class)
    val originSiteId: UUID? = null,
    val status: RideStatus = RideStatus.open,
    @Serializable(with = NullableUUIDSerializer::class)
    val claimedBy: UUID? = null,
    val createdAt: Long = System.currentTimeMillis(),
)
