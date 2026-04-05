// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.entities

import kotlinx.serialization.Serializable
import java.util.UUID

/**
 * An inventory item tracked at a mutual aid site.
 */
@Serializable
data class MutualAidItem(
    @Serializable(with = UUIDSerializer::class)
    val id: UUID = UUID.randomUUID(),
    @Serializable(with = UUIDSerializer::class)
    val siteId: UUID,
    val category: ItemCategory,
    val subcategory: String? = null,
    val quantityOnHand: Int = 0,
    val lowStockThreshold: Int = 5,
    val lastUpdated: Long = System.currentTimeMillis(),
)
