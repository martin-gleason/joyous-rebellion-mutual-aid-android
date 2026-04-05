// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.joyousrebellion.mutualaid.core.shared.designsystem.ChicagoFlagPalette
import com.joyousrebellion.mutualaid.core.shared.designsystem.MutualAidTheme
import com.joyousrebellion.mutualaid.features.auth.SecurityGateScreen
import dagger.hilt.android.AndroidEntryPoint

/// Single-activity host for the Compose UI.
///
/// All navigation is handled by Compose Navigation within [SecurityGateScreen].
/// The security gate ensures biometric auth before any data is accessible.
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MutualAidTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = ChicagoFlagPalette.DarkBackground,
                ) {
                    SecurityGateScreen()
                }
            }
        }
    }
}
