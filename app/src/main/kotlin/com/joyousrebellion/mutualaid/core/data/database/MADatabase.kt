// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.joyousrebellion.mutualaid.core.data.dao.ComplianceLedgerDao
import com.joyousrebellion.mutualaid.core.data.dao.DemandSignalDao
import com.joyousrebellion.mutualaid.core.data.dao.DriverProfileDao
import com.joyousrebellion.mutualaid.core.data.dao.MAUserDao
import com.joyousrebellion.mutualaid.core.data.dao.MutualAidItemDao
import com.joyousrebellion.mutualaid.core.data.dao.MutualAidSiteDao
import com.joyousrebellion.mutualaid.core.data.dao.MutualAidTransactionDao
import com.joyousrebellion.mutualaid.core.data.dao.RideLogDao
import com.joyousrebellion.mutualaid.core.data.dao.RideRequestDao
import com.joyousrebellion.mutualaid.core.data.model.ComplianceLedgerEntity
import com.joyousrebellion.mutualaid.core.data.model.DemandSignalEntity
import com.joyousrebellion.mutualaid.core.data.model.DriverProfileEntity
import com.joyousrebellion.mutualaid.core.data.model.MAUserEntity
import com.joyousrebellion.mutualaid.core.data.model.MutualAidItemEntity
import com.joyousrebellion.mutualaid.core.data.model.MutualAidSiteEntity
import com.joyousrebellion.mutualaid.core.data.model.MutualAidTransactionEntity
import com.joyousrebellion.mutualaid.core.data.model.RideLogEntity
import com.joyousrebellion.mutualaid.core.data.model.RideRequestEntity

@Database(
    entities = [
        MAUserEntity::class,
        MutualAidSiteEntity::class,
        MutualAidItemEntity::class,
        MutualAidTransactionEntity::class,
        // M-MA-2: Drives & Scheduling
        RideRequestEntity::class,
        RideLogEntity::class,
        DriverProfileEntity::class,
        // M-MA-3: Compliance & Reporting
        ComplianceLedgerEntity::class,
        // M-MA-4: Campaign Connection
        DemandSignalEntity::class,
    ],
    version = 4,
    exportSchema = true,
)
@TypeConverters(Converters::class)
abstract class MADatabase : RoomDatabase() {
    abstract fun userDao(): MAUserDao
    abstract fun siteDao(): MutualAidSiteDao
    abstract fun itemDao(): MutualAidItemDao
    abstract fun transactionDao(): MutualAidTransactionDao
    // M-MA-2
    abstract fun rideRequestDao(): RideRequestDao
    abstract fun rideLogDao(): RideLogDao
    abstract fun driverProfileDao(): DriverProfileDao
    // M-MA-3
    abstract fun complianceLedgerDao(): ComplianceLedgerDao
    // M-MA-4
    abstract fun demandSignalDao(): DemandSignalDao
}
