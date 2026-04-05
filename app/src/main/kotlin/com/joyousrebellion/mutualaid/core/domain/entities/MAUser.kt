// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.entities

import kotlinx.serialization.Serializable
import java.util.UUID

/**
 * A user of the mutual aid app — volunteer, driver, admin, or community member.
 */
@Serializable
data class MAUser(
    @Serializable(with = UUIDSerializer::class)
    val id: UUID = UUID.randomUUID(),
    val displayName: String,
    val maRole: MARoleType,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
)
