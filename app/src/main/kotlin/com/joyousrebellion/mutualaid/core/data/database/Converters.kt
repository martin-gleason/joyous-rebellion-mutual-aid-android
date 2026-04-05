// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.data.database

import androidx.room.TypeConverter
import java.time.Instant
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.UUID

/**
 * Room TypeConverters for UUID and Date serialization.
 *
 * - UUIDs are stored as TEXT (String) in the database.
 * - Dates are stored as ISO 8601 strings for human-readable inspection
 *   and cross-platform compatibility.
 */
class Converters {

    private val isoFormatter: DateTimeFormatter =
        DateTimeFormatter.ISO_INSTANT

    // ---------------------------------------------------------------
    // UUID <-> String
    // ---------------------------------------------------------------

    @TypeConverter
    fun uuidToString(uuid: UUID?): String? = uuid?.toString()

    @TypeConverter
    fun stringToUuid(value: String?): UUID? = value?.let { UUID.fromString(it) }

    // ---------------------------------------------------------------
    // Date <-> String (ISO 8601)
    // ---------------------------------------------------------------

    @TypeConverter
    fun dateToIsoString(date: Date?): String? {
        if (date == null) return null
        return isoFormatter.format(date.toInstant())
    }

    @TypeConverter
    fun isoStringToDate(value: String?): Date? {
        if (value == null) return null
        return try {
            Date.from(Instant.parse(value))
        } catch (_: Exception) {
            null
        }
    }
}
