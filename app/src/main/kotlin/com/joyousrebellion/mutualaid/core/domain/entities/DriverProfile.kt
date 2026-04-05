// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.entities

import kotlinx.serialization.Serializable
import java.util.UUID

/**
 * Verification and safety status for a mutual aid driver.
 */
@Serializable
data class DriverProfile(
    @Serializable(with = UUIDSerializer::class)
    val userId: UUID,
    val licenseVerified: Boolean = false,
    val insuranceVerified: Boolean = false,
    val insuranceExpiry: Long? = null,
    val safetyStatus: SafetyStatus = SafetyStatus.cleared,
    val safetyNotes: String? = null,
    val verifiedAt: Long? = null,
    @Serializable(with = NullableUUIDSerializer::class)
    val verifiedBy: UUID? = null,
)
