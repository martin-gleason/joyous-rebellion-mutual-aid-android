// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.repository

import com.joyousrebellion.mutualaid.core.data.dao.MutualAidTransactionDao
import com.joyousrebellion.mutualaid.core.domain.entities.MutualAidTransaction
import com.joyousrebellion.mutualaid.core.domain.entities.TransactionType
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidItemRepository
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidTransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Transaction repository that also adjusts item quantities on save.
 *
 * - intake / transferIn: adds quantity to the site's item stock.
 * - distribution / transferOut: subtracts quantity from the site's item stock.
 */
@Singleton
class RoomMutualAidTransactionRepository @Inject constructor(
    private val dao: MutualAidTransactionDao,
    private val itemRepository: MutualAidItemRepository,
) : MutualAidTransactionRepository {

    override suspend fun insert(transaction: MutualAidTransaction) {
        dao.insert(transaction.toEntity())
        adjustStockForTransaction(transaction)
    }

    override suspend fun update(transaction: MutualAidTransaction) =
        dao.update(transaction.toEntity())

    override suspend fun delete(transaction: MutualAidTransaction) =
        dao.delete(transaction.toEntity())

    override suspend fun fetchById(id: UUID): MutualAidTransaction? =
        dao.fetchById(id)?.toDomain()

    override fun fetchAll(): Flow<List<MutualAidTransaction>> =
        dao.fetchAll().map { list -> list.map { it.toDomain() } }

    override fun fetchBySite(siteId: UUID): Flow<List<MutualAidTransaction>> =
        dao.fetchBySite(siteId).map { list -> list.map { it.toDomain() } }

    override fun fetchByType(type: TransactionType): Flow<List<MutualAidTransaction>> =
        dao.fetchByType(type.name).map { list -> list.map { it.toDomain() } }

    override fun fetchByDateRange(from: Long, to: Long): Flow<List<MutualAidTransaction>> =
        dao.fetchByDateRange(from, to).map { list -> list.map { it.toDomain() } }

    /**
     * Adjust stock levels based on transaction type. Finds items at the
     * transaction's site matching the category/subcategory.
     */
    private suspend fun adjustStockForTransaction(transaction: MutualAidTransaction) {
        val delta = when (transaction.type) {
            TransactionType.intake, TransactionType.transferIn -> transaction.quantity
            TransactionType.distribution, TransactionType.transferOut -> -transaction.quantity
        }

        // Find matching item at the site by collecting the first emission
        itemRepository.fetchBySite(transaction.siteId)
            .first()
            .find { item ->
                item.category == transaction.itemCategory &&
                    item.subcategory == transaction.subcategory
            }?.let { item ->
                itemRepository.adjustQuantity(item.id, delta)
            }
    }
}
