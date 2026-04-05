// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.di

import android.content.Context
import androidx.room.Room
import com.joyousrebellion.mutualaid.core.data.dao.MAUserDao
import com.joyousrebellion.mutualaid.core.data.dao.MutualAidItemDao
import com.joyousrebellion.mutualaid.core.data.dao.MutualAidSiteDao
import com.joyousrebellion.mutualaid.core.data.dao.MutualAidTransactionDao
import com.joyousrebellion.mutualaid.core.data.database.MADatabase
import com.joyousrebellion.mutualaid.core.security.KeyStoreManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import net.sqlcipher.database.SupportFactory
import javax.inject.Singleton

/**
 * Hilt module providing the encrypted Room database and all DAOs.
 *
 * The database is encrypted with SQLCipher using a 256-bit passphrase
 * stored in Android KeyStore via [KeyStoreManager].
 *
 * Database name: mutual_aid.db (SEPARATE from campaign's joyous_rebellion.db)
 */
@Module
@InstallIn(SingletonComponent::class)
object MADatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context,
        keyStoreManager: KeyStoreManager,
    ): MADatabase {
        val passphrase = keyStoreManager.getDatabasePassphrase()
        val factory = SupportFactory(passphrase)

        return Room.databaseBuilder(
            context,
            MADatabase::class.java,
            "mutual_aid.db",
        )
            .openHelperFactory(factory)
            .build()
    }

    @Provides
    fun provideUserDao(database: MADatabase): MAUserDao =
        database.userDao()

    @Provides
    fun provideSiteDao(database: MADatabase): MutualAidSiteDao =
        database.siteDao()

    @Provides
    fun provideItemDao(database: MADatabase): MutualAidItemDao =
        database.itemDao()

    @Provides
    fun provideTransactionDao(database: MADatabase): MutualAidTransactionDao =
        database.transactionDao()
}
