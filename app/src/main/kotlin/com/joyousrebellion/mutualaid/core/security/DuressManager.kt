// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.security

import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import timber.log.Timber
import java.security.MessageDigest
import java.time.Instant
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Manages the duress PIN feature for Mutual Aid.
 *
 * When a user enters the duress PIN instead of their real PIN, the app logs
 * the event and presents a sanitized view. The real database remains locked.
 *
 * Duress events are stored in EncryptedSharedPreferences (via KeyStoreManager),
 * not in the database, so they survive even if the database is wiped.
 */
@Singleton
class DuressManager @Inject constructor(
    private val keyStoreManager: KeyStoreManager,
) {
    private val json = Json { ignoreUnknownKeys = true }

    /**
     * Store a hashed duress PIN. The PIN is SHA-256 hashed before storage
     * so the plaintext is never persisted.
     */
    fun setDuressPin(pin: String) {
        val hash = hashPin(pin)
        keyStoreManager.storeDuressPinHash(hash)
        Timber.d("Duress PIN set")
    }

    /**
     * Check if the entered PIN matches the stored duress PIN hash.
     */
    fun isDuressPin(pin: String): Boolean {
        val storedHash = keyStoreManager.getDuressPinHash() ?: return false
        return hashPin(pin) == storedHash
    }

    /**
     * Check if a duress PIN has been configured.
     */
    fun hasDuressPin(): Boolean =
        keyStoreManager.getDuressPinHash() != null

    /**
     * Log a duress activation event with timestamp and optional location.
     */
    fun logDuressEvent(latitude: Double? = null, longitude: Double? = null) {
        val events = getEvents().toMutableList()
        events.add(
            DuressEvent(
                timestamp = Instant.now().toString(),
                latitude = latitude,
                longitude = longitude,
            ),
        )
        keyStoreManager.storeDuressEvents(json.encodeToString(events))
        Timber.w("Duress event logged")
    }

    /**
     * Retrieve all duress events for review.
     */
    fun getEvents(): List<DuressEvent> {
        val eventsJson = keyStoreManager.getDuressEvents() ?: return emptyList()
        return try {
            json.decodeFromString<List<DuressEvent>>(eventsJson)
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun hashPin(pin: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hash = digest.digest(pin.toByteArray(Charsets.UTF_8))
        return hash.joinToString("") { "%02x".format(it) }
    }
}

@Serializable
data class DuressEvent(
    val timestamp: String,
    val latitude: Double? = null,
    val longitude: Double? = null,
)
