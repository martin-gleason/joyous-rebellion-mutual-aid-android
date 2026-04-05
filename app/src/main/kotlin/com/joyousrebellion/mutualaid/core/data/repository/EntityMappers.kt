// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.repository

import com.joyousrebellion.mutualaid.core.data.model.ComplianceLedgerEntity
import com.joyousrebellion.mutualaid.core.data.model.DemandSignalEntity
import com.joyousrebellion.mutualaid.core.data.model.DriverProfileEntity
import com.joyousrebellion.mutualaid.core.data.model.MAUserEntity
import com.joyousrebellion.mutualaid.core.data.model.MutualAidItemEntity
import com.joyousrebellion.mutualaid.core.data.model.MutualAidSiteEntity
import com.joyousrebellion.mutualaid.core.data.model.MutualAidTransactionEntity
import com.joyousrebellion.mutualaid.core.data.model.RideLogEntity
import com.joyousrebellion.mutualaid.core.data.model.RideRequestEntity
import com.joyousrebellion.mutualaid.core.domain.entities.ComplianceLedger
import com.joyousrebellion.mutualaid.core.domain.entities.DemandSignal
import com.joyousrebellion.mutualaid.core.domain.entities.DestinationType
import com.joyousrebellion.mutualaid.core.domain.entities.DriverProfile
import com.joyousrebellion.mutualaid.core.domain.entities.EntityType
import com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory
import com.joyousrebellion.mutualaid.core.domain.entities.MARoleType
import com.joyousrebellion.mutualaid.core.domain.entities.MAUser
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidItem
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidSite
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidTransaction
import com.joyousrebellion.mutualaid.core.domain.entities.ReimbursementStatus
import com.joyousrebellion.mutualaid.core.domain.entities.ResourcePool
import com.joyousrebellion.mutualaid.core.domain.entities.RideLog
import com.joyousrebellion.mutualaid.core.domain.entities.RideRequest
import com.joyousrebellion.mutualaid.core.domain.entities.RideStatus
import com.joyousrebellion.mutualaid.core.domain.entities.SafetyStatus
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

// ---------------------------------------------------------------
// RideRequest <-> RideRequestEntity
// ---------------------------------------------------------------

fun RideRequest.toEntity() = RideRequestEntity(
    id = id,
    destinationType = destinationType.name,
    pickupArea = pickupArea,
    pickupAddress = pickupAddress,
    destinationArea = destinationArea,
    requestedTime = requestedTime,
    isRecurring = isRecurring,
    recurrencePattern = recurrencePattern,
    requestedBy = requestedBy,
    originSiteId = originSiteId,
    status = status.name,
    claimedBy = claimedBy,
    createdAt = createdAt,
)

fun RideRequestEntity.toDomain() = RideRequest(
    id = id,
    destinationType = DestinationType.valueOf(destinationType),
    pickupArea = pickupArea,
    pickupAddress = pickupAddress,
    destinationArea = destinationArea,
    requestedTime = requestedTime,
    isRecurring = isRecurring,
    recurrencePattern = recurrencePattern,
    requestedBy = requestedBy,
    originSiteId = originSiteId,
    status = RideStatus.valueOf(status),
    claimedBy = claimedBy,
    createdAt = createdAt,
)

// ---------------------------------------------------------------
// RideLog <-> RideLogEntity
// ---------------------------------------------------------------

fun RideLog.toEntity() = RideLogEntity(
    id = id,
    requestId = requestId,
    driverId = driverId,
    mileage = mileage,
    durationMinutes = durationMinutes,
    completedAt = completedAt,
    reimbursementStatus = reimbursementStatus.name,
    notes = notes,
)

fun RideLogEntity.toDomain() = RideLog(
    id = id,
    requestId = requestId,
    driverId = driverId,
    mileage = mileage,
    durationMinutes = durationMinutes,
    completedAt = completedAt,
    reimbursementStatus = ReimbursementStatus.valueOf(reimbursementStatus),
    notes = notes,
)

// ---------------------------------------------------------------
// DriverProfile <-> DriverProfileEntity
// ---------------------------------------------------------------

fun DriverProfile.toEntity() = DriverProfileEntity(
    userId = userId,
    licenseVerified = licenseVerified,
    insuranceVerified = insuranceVerified,
    insuranceExpiry = insuranceExpiry,
    safetyStatus = safetyStatus.name,
    safetyNotes = safetyNotes,
    verifiedAt = verifiedAt,
    verifiedBy = verifiedBy,
)

fun DriverProfileEntity.toDomain() = DriverProfile(
    userId = userId,
    licenseVerified = licenseVerified,
    insuranceVerified = insuranceVerified,
    insuranceExpiry = insuranceExpiry,
    safetyStatus = SafetyStatus.valueOf(safetyStatus),
    safetyNotes = safetyNotes,
    verifiedAt = verifiedAt,
    verifiedBy = verifiedBy,
)

// ---------------------------------------------------------------
// ComplianceLedger <-> ComplianceLedgerEntity
// ---------------------------------------------------------------

fun ComplianceLedger.toEntity() = ComplianceLedgerEntity(
    id = id,
    entityType = entityType.name,
    resourcePool = resourcePool.name,
    transactionId = transactionId,
    amount = amount,
    description = description,
    isFlagged = isFlagged,
    flagReason = flagReason,
    periodStart = periodStart,
    periodEnd = periodEnd,
    createdAt = createdAt,
)

fun ComplianceLedgerEntity.toDomain() = ComplianceLedger(
    id = id,
    entityType = EntityType.valueOf(entityType),
    resourcePool = ResourcePool.valueOf(resourcePool),
    transactionId = transactionId,
    amount = amount,
    description = description,
    isFlagged = isFlagged,
    flagReason = flagReason,
    periodStart = periodStart,
    periodEnd = periodEnd,
    createdAt = createdAt,
)

// ---------------------------------------------------------------
// DemandSignal <-> DemandSignalEntity
// ---------------------------------------------------------------

fun DemandSignal.toEntity() = DemandSignalEntity(
    id = id,
    category = category.name,
    subcategory = subcategory,
    aggregateCount = aggregateCount,
    periodStart = periodStart,
    periodEnd = periodEnd,
    areaLabel = areaLabel,
    isPublished = isPublished,
    createdAt = createdAt,
)

fun DemandSignalEntity.toDomain() = DemandSignal(
    id = id,
    category = ItemCategory.valueOf(category),
    subcategory = subcategory,
    aggregateCount = aggregateCount,
    periodStart = periodStart,
    periodEnd = periodEnd,
    areaLabel = areaLabel,
    isPublished = isPublished,
    createdAt = createdAt,
)
