// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.entities

import kotlinx.serialization.Serializable
import java.util.UUID

/**
 * Aggregate demand signal for campaign connection.
 *
 * COMPLIANCE: Contains aggregate counts ONLY. No individual data.
 * This is the only entity that may bridge to the campaign app.
 */
@Serializable
data class DemandSignal(
    @Serializable(with = UUIDSerializer::class)
    val id: UUID = UUID.randomUUID(),
    val category: ItemCategory,
    val subcategory: String? = null,
    val aggregateCount: Int,
    val periodStart: Long,
    val periodEnd: Long,
    val areaLabel: String? = null,
    val isPublished: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
)
