// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.joyousrebellion.mutualaid.core.data.dao.MAUserDao
import com.joyousrebellion.mutualaid.core.data.dao.MutualAidItemDao
import com.joyousrebellion.mutualaid.core.data.dao.MutualAidSiteDao
import com.joyousrebellion.mutualaid.core.data.dao.MutualAidTransactionDao
import com.joyousrebellion.mutualaid.core.data.model.MAUserEntity
import com.joyousrebellion.mutualaid.core.data.model.MutualAidItemEntity
import com.joyousrebellion.mutualaid.core.data.model.MutualAidSiteEntity
import com.joyousrebellion.mutualaid.core.data.model.MutualAidTransactionEntity

@Database(
    entities = [
        MAUserEntity::class,
        MutualAidSiteEntity::class,
        MutualAidItemEntity::class,
        MutualAidTransactionEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
@TypeConverters(Converters::class)
abstract class MADatabase : RoomDatabase() {
    abstract fun userDao(): MAUserDao
    abstract fun siteDao(): MutualAidSiteDao
    abstract fun itemDao(): MutualAidItemDao
    abstract fun transactionDao(): MutualAidTransactionDao
}
