// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.di

import android.content.Context
import com.joyousrebellion.mutualaid.core.security.AutoLockManager
import com.joyousrebellion.mutualaid.core.security.BiometricAuthManager
import com.joyousrebellion.mutualaid.core.security.DuressManager
import com.joyousrebellion.mutualaid.core.security.KeyStoreManager
import com.joyousrebellion.mutualaid.core.security.TamperDetector
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module providing security managers.
 *
 * All security components are singletons — there is exactly one
 * BiometricAuthManager, TamperDetector, etc. for the app lifetime.
 */
@Module
@InstallIn(SingletonComponent::class)
object SecurityModule {

    @Provides
    @Singleton
    fun provideKeyStoreManager(
        @ApplicationContext context: Context,
    ): KeyStoreManager = KeyStoreManager(context)

    @Provides
    @Singleton
    fun provideTamperDetector(
        @ApplicationContext context: Context,
    ): TamperDetector = TamperDetector(context)

    @Provides
    @Singleton
    fun provideDuressManager(
        keyStoreManager: KeyStoreManager,
    ): DuressManager = DuressManager(keyStoreManager)

    @Provides
    @Singleton
    fun provideAutoLockManager(
        biometricAuthManager: BiometricAuthManager,
    ): AutoLockManager = AutoLockManager(biometricAuthManager)
}
