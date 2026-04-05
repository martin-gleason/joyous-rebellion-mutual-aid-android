// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.compliance.services

import com.joyousrebellion.mutualaid.core.domain.entities.ComplianceLedger
import com.joyousrebellion.mutualaid.core.domain.entities.EntityType
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidTransaction
import com.joyousrebellion.mutualaid.core.domain.entities.ResourcePool
import com.joyousrebellion.mutualaid.core.domain.repository.ComplianceLedgerRepository
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidTransactionRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Scans transactions for resource pool violations and flags potential
 * commingling between mutual aid and campaign resources.
 */
@Singleton
class ComplianceService @Inject constructor(
    private val transactionRepository: MutualAidTransactionRepository,
    private val complianceLedgerRepository: ComplianceLedgerRepository,
) {

    /**
     * Scan all transactions in a period and flag any that appear to
     * mix mutual aid and campaign resource pools improperly.
     */
    suspend fun scanForViolations(periodStart: Long, periodEnd: Long): List<ComplianceLedger> {
        val transactions = transactionRepository.fetchAll().first()
        val periodTransactions = transactions.filter {
            it.timestamp in periodStart..periodEnd
        }

        val flags = mutableListOf<ComplianceLedger>()

        // Group by resource pool and check for cross-pool patterns
        val byPool = periodTransactions.groupBy { it.resourcePool }
        val campaignTransactions = byPool[ResourcePool.campaign] ?: emptyList()

        // Flag campaign pool transactions that look like mutual aid usage
        for (tx in campaignTransactions) {
            if (isSuspiciousCampaignUsage(tx)) {
                val flag = ComplianceLedger(
                    entityType = EntityType.mutualAid,
                    resourcePool = tx.resourcePool,
                    transactionId = tx.id,
                    amount = tx.quantity.toDouble(),
                    description = "Campaign pool transaction flagged: ${tx.itemCategory.name} (${tx.type.name})",
                    isFlagged = true,
                    flagReason = "Potential commingling: campaign resource used for mutual aid category",
                    periodStart = periodStart,
                    periodEnd = periodEnd,
                )
                complianceLedgerRepository.insert(flag)
                flags.add(flag)
            }
        }

        return flags
    }

    private fun isSuspiciousCampaignUsage(transaction: MutualAidTransaction): Boolean {
        // Flag campaign pool transactions for categories that are typically mutual aid only
        val mutualAidOnlyCategories = setOf(
            com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory.food,
            com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory.hygiene,
            com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory.baby,
            com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory.medical,
            com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory.narcan,
        )
        return transaction.itemCategory in mutualAidOnlyCategories
    }
}
