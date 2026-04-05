// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.reports.services

import com.joyousrebellion.mutualaid.core.domain.entities.DemandSignal
import com.joyousrebellion.mutualaid.core.domain.repository.DemandSignalRepository
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidTransactionRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Generates aggregate demand signals from transaction data.
 *
 * COMPLIANCE: Produces aggregate counts ONLY. No individual-level data
 * is ever included in a DemandSignal.
 */
@Singleton
class DemandSignalGenerator @Inject constructor(
    private val transactionRepository: MutualAidTransactionRepository,
    private val demandSignalRepository: DemandSignalRepository,
) {

    /**
     * Aggregate all distribution transactions in the given period by
     * category and optional subcategory, producing DemandSignal records.
     */
    suspend fun generateSignals(periodStart: Long, periodEnd: Long): List<DemandSignal> {
        val transactions = transactionRepository.fetchAll().first()
        val periodTransactions = transactions.filter {
            it.timestamp in periodStart..periodEnd &&
                it.type == com.joyousrebellion.mutualaid.core.domain.entities.TransactionType.distribution
        }

        val grouped = periodTransactions.groupBy { it.itemCategory }
        val signals = grouped.map { (category, txList) ->
            DemandSignal(
                category = category,
                aggregateCount = txList.sumOf { it.quantity },
                periodStart = periodStart,
                periodEnd = periodEnd,
            )
        }

        // Persist all generated signals
        signals.forEach { signal ->
            demandSignalRepository.insert(signal)
        }

        return signals
    }
}
