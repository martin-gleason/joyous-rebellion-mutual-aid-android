// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.di

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.joyousrebellion.mutualaid.core.data.dao.ComplianceLedgerDao
import com.joyousrebellion.mutualaid.core.data.dao.DemandSignalDao
import com.joyousrebellion.mutualaid.core.data.dao.DriverProfileDao
import com.joyousrebellion.mutualaid.core.data.dao.MAUserDao
import com.joyousrebellion.mutualaid.core.data.dao.MutualAidItemDao
import com.joyousrebellion.mutualaid.core.data.dao.MutualAidSiteDao
import com.joyousrebellion.mutualaid.core.data.dao.MutualAidTransactionDao
import com.joyousrebellion.mutualaid.core.data.dao.RideLogDao
import com.joyousrebellion.mutualaid.core.data.dao.RideRequestDao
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

    // ---------------------------------------------------------------
    // Migration(1, 2) — M-MA-2: Drives & Scheduling
    // ---------------------------------------------------------------
    private val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `ride_request` (
                    `id` TEXT NOT NULL PRIMARY KEY,
                    `destinationType` TEXT NOT NULL,
                    `pickupArea` TEXT NOT NULL,
                    `pickupAddress` TEXT,
                    `destinationArea` TEXT NOT NULL,
                    `requestedTime` INTEGER NOT NULL,
                    `isRecurring` INTEGER NOT NULL DEFAULT 0,
                    `recurrencePattern` TEXT,
                    `requestedBy` TEXT,
                    `originSiteId` TEXT,
                    `status` TEXT NOT NULL,
                    `claimedBy` TEXT,
                    `createdAt` INTEGER NOT NULL,
                    FOREIGN KEY(`requestedBy`) REFERENCES `ma_user`(`id`) ON DELETE SET NULL,
                    FOREIGN KEY(`originSiteId`) REFERENCES `mutual_aid_site`(`id`) ON DELETE SET NULL,
                    FOREIGN KEY(`claimedBy`) REFERENCES `ma_user`(`id`) ON DELETE SET NULL
                )
                """.trimIndent(),
            )
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_ride_request_requestedBy` ON `ride_request` (`requestedBy`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_ride_request_originSiteId` ON `ride_request` (`originSiteId`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_ride_request_claimedBy` ON `ride_request` (`claimedBy`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_ride_request_status` ON `ride_request` (`status`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_ride_request_requestedTime` ON `ride_request` (`requestedTime`)")

            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `ride_log` (
                    `id` TEXT NOT NULL PRIMARY KEY,
                    `requestId` TEXT NOT NULL,
                    `driverId` TEXT NOT NULL,
                    `mileage` REAL NOT NULL,
                    `durationMinutes` INTEGER NOT NULL,
                    `completedAt` INTEGER NOT NULL,
                    `reimbursementStatus` TEXT NOT NULL,
                    `notes` TEXT,
                    FOREIGN KEY(`requestId`) REFERENCES `ride_request`(`id`) ON DELETE CASCADE,
                    FOREIGN KEY(`driverId`) REFERENCES `ma_user`(`id`) ON DELETE CASCADE
                )
                """.trimIndent(),
            )
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_ride_log_requestId` ON `ride_log` (`requestId`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_ride_log_driverId` ON `ride_log` (`driverId`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_ride_log_completedAt` ON `ride_log` (`completedAt`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_ride_log_reimbursementStatus` ON `ride_log` (`reimbursementStatus`)")

            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `driver_profile` (
                    `userId` TEXT NOT NULL PRIMARY KEY,
                    `licenseVerified` INTEGER NOT NULL DEFAULT 0,
                    `insuranceVerified` INTEGER NOT NULL DEFAULT 0,
                    `insuranceExpiry` INTEGER,
                    `safetyStatus` TEXT NOT NULL,
                    `safetyNotes` TEXT,
                    `verifiedAt` INTEGER,
                    `verifiedBy` TEXT,
                    FOREIGN KEY(`userId`) REFERENCES `ma_user`(`id`) ON DELETE CASCADE,
                    FOREIGN KEY(`verifiedBy`) REFERENCES `ma_user`(`id`) ON DELETE SET NULL
                )
                """.trimIndent(),
            )
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_driver_profile_userId` ON `driver_profile` (`userId`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_driver_profile_verifiedBy` ON `driver_profile` (`verifiedBy`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_driver_profile_safetyStatus` ON `driver_profile` (`safetyStatus`)")
        }
    }

    // ---------------------------------------------------------------
    // Migration(2, 3) — M-MA-3: Compliance & Reporting
    // ---------------------------------------------------------------
    private val MIGRATION_2_3 = object : Migration(2, 3) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `compliance_ledger` (
                    `id` TEXT NOT NULL PRIMARY KEY,
                    `entityType` TEXT NOT NULL,
                    `resourcePool` TEXT NOT NULL,
                    `transactionId` TEXT,
                    `amount` REAL NOT NULL,
                    `description` TEXT NOT NULL,
                    `isFlagged` INTEGER NOT NULL DEFAULT 0,
                    `flagReason` TEXT,
                    `periodStart` INTEGER NOT NULL,
                    `periodEnd` INTEGER NOT NULL,
                    `createdAt` INTEGER NOT NULL
                )
                """.trimIndent(),
            )
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_compliance_ledger_entityType` ON `compliance_ledger` (`entityType`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_compliance_ledger_resourcePool` ON `compliance_ledger` (`resourcePool`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_compliance_ledger_isFlagged` ON `compliance_ledger` (`isFlagged`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_compliance_ledger_periodStart` ON `compliance_ledger` (`periodStart`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_compliance_ledger_periodEnd` ON `compliance_ledger` (`periodEnd`)")
        }
    }

    // ---------------------------------------------------------------
    // Migration(3, 4) — M-MA-4: Campaign Connection
    // ---------------------------------------------------------------
    private val MIGRATION_3_4 = object : Migration(3, 4) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `demand_signal` (
                    `id` TEXT NOT NULL PRIMARY KEY,
                    `category` TEXT NOT NULL,
                    `subcategory` TEXT,
                    `aggregateCount` INTEGER NOT NULL,
                    `periodStart` INTEGER NOT NULL,
                    `periodEnd` INTEGER NOT NULL,
                    `areaLabel` TEXT,
                    `isPublished` INTEGER NOT NULL DEFAULT 0,
                    `createdAt` INTEGER NOT NULL
                )
                """.trimIndent(),
            )
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_demand_signal_category` ON `demand_signal` (`category`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_demand_signal_periodStart` ON `demand_signal` (`periodStart`)")
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_demand_signal_isPublished` ON `demand_signal` (`isPublished`)")
        }
    }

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
            .addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4)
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

    // M-MA-2: Drives & Scheduling
    @Provides
    fun provideRideRequestDao(database: MADatabase): RideRequestDao =
        database.rideRequestDao()

    @Provides
    fun provideRideLogDao(database: MADatabase): RideLogDao =
        database.rideLogDao()

    @Provides
    fun provideDriverProfileDao(database: MADatabase): DriverProfileDao =
        database.driverProfileDao()

    // M-MA-3: Compliance & Reporting
    @Provides
    fun provideComplianceLedgerDao(database: MADatabase): ComplianceLedgerDao =
        database.complianceLedgerDao()

    // M-MA-4: Campaign Connection
    @Provides
    fun provideDemandSignalDao(database: MADatabase): DemandSignalDao =
        database.demandSignalDao()
}
