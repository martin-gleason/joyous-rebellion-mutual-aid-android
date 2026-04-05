// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.entities

import kotlinx.serialization.Serializable
import java.util.UUID

/**
 * A record of inventory movement — intake, distribution, or transfer.
 */
@Serializable
data class MutualAidTransaction(
    @Serializable(with = UUIDSerializer::class)
    val id: UUID = UUID.randomUUID(),
    val type: TransactionType,
    @Serializable(with = UUIDSerializer::class)
    val siteId: UUID,
    @Serializable(with = NullableUUIDSerializer::class)
    val transferSiteId: UUID? = null,
    val itemCategory: ItemCategory,
    val subcategory: String? = null,
    val quantity: Int,
    val resourcePool: ResourcePool,
    @Serializable(with = UUIDSerializer::class)
    val loggedBy: UUID,
    val donorName: String? = null,
    val timestamp: Long = System.currentTimeMillis(),
    val notes: String? = null,
)
