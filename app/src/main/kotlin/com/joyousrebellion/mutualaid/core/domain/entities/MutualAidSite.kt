// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.entities

import kotlinx.serialization.Serializable
import java.util.Date
import java.util.UUID

/**
 * A physical or mobile mutual aid distribution site.
 */
@Serializable
data class MutualAidSite(
    @Serializable(with = UUIDSerializer::class)
    val id: UUID = UUID.randomUUID(),
    val name: String,
    val address: String? = null,
    val type: SiteType,
    val isActive: Boolean = true,
    @Serializable(with = UUIDSerializer::class)
    val createdBy: UUID,
    val createdAt: Long = System.currentTimeMillis(),
)
