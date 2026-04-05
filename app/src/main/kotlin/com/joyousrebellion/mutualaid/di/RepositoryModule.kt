// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.di

import com.joyousrebellion.mutualaid.core.data.repository.RoomMAUserRepository
import com.joyousrebellion.mutualaid.core.data.repository.RoomMutualAidItemRepository
import com.joyousrebellion.mutualaid.core.data.repository.RoomMutualAidSiteRepository
import com.joyousrebellion.mutualaid.core.data.repository.RoomMutualAidTransactionRepository
import com.joyousrebellion.mutualaid.core.domain.repository.MAUserRepository
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidItemRepository
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidSiteRepository
import com.joyousrebellion.mutualaid.core.domain.repository.MutualAidTransactionRepository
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
}
