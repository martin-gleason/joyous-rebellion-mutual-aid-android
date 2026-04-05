// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.di

import com.joyousrebellion.mutualaid.core.data.repository.RoomComplianceLedgerRepository
import com.joyousrebellion.mutualaid.core.data.repository.RoomDemandSignalRepository
import com.joyousrebellion.mutualaid.core.data.repository.RoomDriverProfileRepository
import com.joyousrebellion.mutualaid.core.data.repository.RoomMAUserRepository
import com.joyousrebellion.mutualaid.core.data.repository.RoomMutualAidItemRepository
import com.joyousrebellion.mutualaid.core.data.repository.RoomMutualAidSiteRepository
import com.joyousrebellion.mutualaid.core.data.repository.RoomMutualAidTransactionRepository
import com.joyousrebellion.mutualaid.core.data.repository.RoomRideLogRepository
import com.joyousrebellion.mutualaid.core.data.repository.RoomRideRequestRepository
import com.joyousrebellion.mutualaid.core.domain.repository.ComplianceLedgerRepository
import com.joyousrebellion.mutualaid.core.domain.repository.DemandSignalRepository
import com.joyousrebellion.mutualaid.core.domain.repository.DriverProfileRepository
import com.joyousrebellion.mutualaid.core.domain.repository.MAUserRepository
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidItemRepository
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidSiteRepository
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidTransactionRepository
import com.joyousrebellion.mutualaid.core.domain.repository.RideLogRepository
import com.joyousrebellion.mutualaid.core.domain.repository.RideRequestRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module binding repository interfaces to their Room implementations.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindUserRepository(
        impl: RoomMAUserRepository,
    ): MAUserRepository

    @Binds
    @Singleton
    abstract fun bindSiteRepository(
        impl: RoomMutualAidSiteRepository,
    ): MutualAidSiteRepository

    @Binds
    @Singleton
    abstract fun bindItemRepository(
        impl: RoomMutualAidItemRepository,
    ): MutualAidItemRepository

    @Binds
    @Singleton
    abstract fun bindTransactionRepository(
        impl: RoomMutualAidTransactionRepository,
    ): MutualAidTransactionRepository

    // M-MA-2: Drives & Scheduling
    @Binds
    @Singleton
    abstract fun bindRideRequestRepository(
        impl: RoomRideRequestRepository,
    ): RideRequestRepository

    @Binds
    @Singleton
    abstract fun bindRideLogRepository(
        impl: RoomRideLogRepository,
    ): RideLogRepository

    @Binds
    @Singleton
    abstract fun bindDriverProfileRepository(
        impl: RoomDriverProfileRepository,
    ): DriverProfileRepository

    // M-MA-3: Compliance & Reporting
    @Binds
    @Singleton
    abstract fun bindComplianceLedgerRepository(
        impl: RoomComplianceLedgerRepository,
    ): ComplianceLedgerRepository

    // M-MA-4: Campaign Connection
    @Binds
    @Singleton
    abstract fun bindDemandSignalRepository(
        impl: RoomDemandSignalRepository,
    ): DemandSignalRepository
}
