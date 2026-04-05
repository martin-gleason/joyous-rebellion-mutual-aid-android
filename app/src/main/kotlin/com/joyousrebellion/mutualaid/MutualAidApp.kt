// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

/// Application entry point. Initializes Hilt DI and logging.
@HiltAndroidApp
class MutualAidApp : Application() {

    override fun onCreate() {
        super.onCreate()

        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
    }
}
