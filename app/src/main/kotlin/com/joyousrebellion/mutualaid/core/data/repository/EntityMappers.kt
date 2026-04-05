// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.repository

import com.joyousrebellion.mutualaid.core.data.model.MAUserEntity
import com.joyousrebellion.mutualaid.core.data.model.MutualAidItemEntity
import com.joyousrebellion.mutualaid.core.data.model.MutualAidSiteEntity
import com.joyousrebellion.mutualaid.core.data.model.MutualAidTransactionEntity
import com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory
import com.joyousrebellion.mutualaid.core.domain.entities.MARoleType
import com.joyousrebellion.mutualaid.core.domain.entities.MAUser
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidItem
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidSite
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidTransaction
import com.joyousrebellion.mutualaid.core.domain.entities.ResourcePool
import com.joyousrebellion.mutualaid.core.domain.entities.SiteType
import com.joyousrebellion.mutualaid.core.domain.entities.TransactionType

// ---------------------------------------------------------------
// MAUser <-> MAUserEntity
// ---------------------------------------------------------------

fun MAUser.toEntity() = MAUserEntity(
    id = id,
    displayName = displayName,
    maRole = maRole.name,
    isActive = isActive,
    createdAt = createdAt,
)

fun MAUserEntity.toDomain() = MAUser(
    id = id,
    displayName = displayName,
    maRole = MARoleType.valueOf(maRole),
    isActive = isActive,
    createdAt = createdAt,
)

// ---------------------------------------------------------------
// MutualAidSite <-> MutualAidSiteEntity
// ---------------------------------------------------------------

fun MutualAidSite.toEntity() = MutualAidSiteEntity(
    id = id,
    name = name,
    address = address,
    type = type.name,
    isActive = isActive,
    createdBy = createdBy,
    createdAt = createdAt,
)

fun MutualAidSiteEntity.toDomain() = MutualAidSite(
    id = id,
    name = name,
    address = address,
    type = SiteType.valueOf(type),
    isActive = isActive,
    createdBy = createdBy,
    createdAt = createdAt,
)

// ---------------------------------------------------------------
// MutualAidItem <-> MutualAidItemEntity
// ---------------------------------------------------------------

fun MutualAidItem.toEntity() = MutualAidItemEntity(
    id = id,
    siteId = siteId,
    category = category.name,
    subcategory = subcategory,
    quantityOnHand = quantityOnHand,
    lowStockThreshold = lowStockThreshold,
    lastUpdated = lastUpdated,
)

fun MutualAidItemEntity.toDomain() = MutualAidItem(
    id = id,
    siteId = siteId,
    category = ItemCategory.valueOf(category),
    subcategory = subcategory,
    quantityOnHand = quantityOnHand,
    lowStockThreshold = lowStockThreshold,
    lastUpdated = lastUpdated,
)

// ---------------------------------------------------------------
// MutualAidTransaction <-> MutualAidTransactionEntity
// ---------------------------------------------------------------

fun MutualAidTransaction.toEntity() = MutualAidTransactionEntity(
    id = id,
    type = type.name,
    siteId = siteId,
    transferSiteId = transferSiteId,
    itemCategory = itemCategory.name,
    subcategory = subcategory,
    quantity = quantity,
    resourcePool = resourcePool.name,
    loggedBy = loggedBy,
    donorName = donorName,
    timestamp = timestamp,
    notes = notes,
)

fun MutualAidTransactionEntity.toDomain() = MutualAidTransaction(
    id = id,
    type = TransactionType.valueOf(type),
    siteId = siteId,
    transferSiteId = transferSiteId,
    itemCategory = ItemCategory.valueOf(itemCategory),
    subcategory = subcategory,
    quantity = quantity,
    resourcePool = ResourcePool.valueOf(resourcePool),
    loggedBy = loggedBy,
    donorName = donorName,
    timestamp = timestamp,
    notes = notes,
)
