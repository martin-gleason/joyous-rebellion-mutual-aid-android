// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.security

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import timber.log.Timber
import java.security.KeyStore
import java.util.UUID
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Manages encryption keys and secure storage for Mutual Aid on Android.
 *
 * Separate from the campaign app's KeyStoreManager — uses distinct pref file
 * and key aliases so the two apps never share secrets.
 *
 * The database encryption key is stored in Android KeyStore (hardware-backed
 * on supported devices). Other secrets use EncryptedSharedPreferences backed
 * by a MasterKey in Android KeyStore.
 */
@Singleton
class KeyStoreManager @Inject constructor(
    private val context: Context,
) {
    companion object {
        private const val KEYSTORE_PROVIDER = "AndroidKeyStore"
        private const val DB_KEY_ALIAS = "ma_database_encryption_key"
        private const val ENCRYPTED_PREFS_FILE = "ma_secure_prefs"

        // EncryptedSharedPreferences keys
        private const val PREF_DB_PASSPHRASE = "ma_db_passphrase"
        private const val PREF_DEVICE_ID = "ma_device_id"
        private const val PREF_DURESS_PIN_HASH = "ma_duress_pin_hash"
        private const val PREF_DURESS_EVENTS = "ma_duress_events"
    }

    private val encryptedPrefs by lazy {
        val masterKey = MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()

        EncryptedSharedPreferences.create(
            context,
            ENCRYPTED_PREFS_FILE,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM,
        )
    }

    // -----------------------------------------------------------------
    // Database Encryption Key
    // -----------------------------------------------------------------

    /**
     * Returns the SQLCipher passphrase, generating one on first access.
     *
     * The passphrase is a 64-character hex string (256-bit key) stored in
     * EncryptedSharedPreferences (backed by Android KeyStore MasterKey).
     */
    fun getDatabasePassphrase(): ByteArray {
        val existing = encryptedPrefs.getString(PREF_DB_PASSPHRASE, null)
        if (existing != null) {
            return existing.toByteArray(Charsets.UTF_8)
        }

        val passphrase = generateRandomHex(32)
        encryptedPrefs.edit()
            .putString(PREF_DB_PASSPHRASE, passphrase)
            .apply()
        Timber.d("Generated new database encryption passphrase")
        return passphrase.toByteArray(Charsets.UTF_8)
    }

    // -----------------------------------------------------------------
    // Device ID
    // -----------------------------------------------------------------

    /**
     * Returns a stable device UUID, generating one on first access.
     */
    fun getDeviceId(): UUID {
        val existing = encryptedPrefs.getString(PREF_DEVICE_ID, null)
        if (existing != null) {
            return UUID.fromString(existing)
        }

        val deviceId = UUID.randomUUID()
        encryptedPrefs.edit()
            .putString(PREF_DEVICE_ID, deviceId.toString())
            .apply()
        Timber.d("Generated new device ID")
        return deviceId
    }

    // -----------------------------------------------------------------
    // Duress PIN
    // -----------------------------------------------------------------

    fun storeDuressPinHash(hash: String) {
        encryptedPrefs.edit()
            .putString(PREF_DURESS_PIN_HASH, hash)
            .apply()
    }

    fun getDuressPinHash(): String? =
        encryptedPrefs.getString(PREF_DURESS_PIN_HASH, null)

    fun storeDuressEvents(eventsJson: String) {
        encryptedPrefs.edit()
            .putString(PREF_DURESS_EVENTS, eventsJson)
            .apply()
    }

    fun getDuressEvents(): String? =
        encryptedPrefs.getString(PREF_DURESS_EVENTS, null)

    // -----------------------------------------------------------------
    // Wipe (for remote wipe / duress scenarios)
    // -----------------------------------------------------------------

    /**
     * Destroys all stored keys and secrets. After this call, the database
     * cannot be opened — it is effectively wiped.
     */
    fun destroyAllKeys() {
        encryptedPrefs.edit().clear().apply()

        try {
            val keyStore = KeyStore.getInstance(KEYSTORE_PROVIDER)
            keyStore.load(null)
            if (keyStore.containsAlias(DB_KEY_ALIAS)) {
                keyStore.deleteEntry(DB_KEY_ALIAS)
            }
        } catch (e: Exception) {
            Timber.e(e, "Failed to clear KeyStore entry")
        }

        Timber.w("All encryption keys destroyed")
    }

    // -----------------------------------------------------------------
    // Helpers
    // -----------------------------------------------------------------

    private fun generateRandomHex(byteCount: Int): String {
        val bytes = ByteArray(byteCount)
        java.security.SecureRandom().nextBytes(bytes)
        return bytes.joinToString("") { "%02x".format(it) }
    }
}
