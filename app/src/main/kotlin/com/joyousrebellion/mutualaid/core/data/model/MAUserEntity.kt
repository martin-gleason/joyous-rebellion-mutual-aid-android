// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "user")
data class MAUserEntity(
    @PrimaryKey
    val id: UUID,
    val displayName: String,
    val maRole: String,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
)
