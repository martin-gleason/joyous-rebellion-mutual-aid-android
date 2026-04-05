// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.FragmentActivity
import androidx.hilt.navigation.compose.hiltViewModel
import com.joyousrebellion.mutualaid.core.shared.designsystem.ChicagoFlagPalette
import com.joyousrebellion.mutualaid.navigation.AppNavigation

/**
 * Root security gate — nothing is accessible until authentication succeeds.
 *
 * Driven by [SecurityGateViewModel]'s state machine:
 * Launching -> Locked -> Unlocking -> Unlocked.
 *
 * After Unlocked, the main app navigation is rendered.
 */
@Composable
fun SecurityGateScreen(
    viewModel: SecurityGateViewModel = hiltViewModel(),
    onUnlocked: @Composable () -> Unit = { AppNavigation() },
) {
    val state by viewModel.state.collectAsState()
    val activity = LocalContext.current as? FragmentActivity

    when (state) {
        SecurityState.Launching -> LaunchingScreen()
        SecurityState.Locked -> LockScreen(
            onUnlockRequested = { activity?.let { viewModel.requestUnlock(it) } },
            isUnlocking = false,
        )
        SecurityState.Unlocking -> LockScreen(
            onUnlockRequested = {},
            isUnlocking = true,
        )
        SecurityState.Unlocked -> onUnlocked()
        SecurityState.TamperDetected -> TamperDetectedScreen()
        is SecurityState.Error -> ErrorScreen(
            message = (state as SecurityState.Error).message,
            onRetry = { activity?.let { viewModel.requestUnlock(it) } },
        )
    }
}

@Composable
private fun LaunchingScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(color = ChicagoFlagPalette.SkyBlue)
    }
}

@Composable
private fun LockScreen(
    onUnlockRequested: () -> Unit,
    isUnlocking: Boolean,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(
            imageVector = Icons.Filled.Lock,
            contentDescription = null,
            tint = ChicagoFlagPalette.SkyBlue,
            modifier = Modifier.height(64.dp),
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "JR Mutual Aid",
            color = ChicagoFlagPalette.OffWhite,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Authenticate to unlock your data",
            color = ChicagoFlagPalette.OffWhite.copy(alpha = 0.7f),
            fontSize = 14.sp,
        )

        Spacer(modifier = Modifier.height(32.dp))

        if (isUnlocking) {
            CircularProgressIndicator(color = ChicagoFlagPalette.SkyBlue)
        } else {
            Button(
                onClick = onUnlockRequested,
                colors = ButtonDefaults.buttonColors(
                    containerColor = ChicagoFlagPalette.SkyBlue,
                ),
            ) {
                Icon(
                    imageVector = Icons.Filled.Fingerprint,
                    contentDescription = null,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Unlock with Biometrics",
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }
    }
}

@Composable
private fun TamperDetectedScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(
            imageVector = Icons.Filled.Warning,
            contentDescription = null,
            tint = ChicagoFlagPalette.Red,
            modifier = Modifier.height(64.dp),
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "This app cannot run on this device.",
            color = ChicagoFlagPalette.OffWhite,
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun ErrorScreen(
    message: String,
    onRetry: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = message,
            color = ChicagoFlagPalette.OffWhite,
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onRetry,
            colors = ButtonDefaults.buttonColors(
                containerColor = ChicagoFlagPalette.SkyBlue,
            ),
        ) {
            Text("Try Again")
        }
    }
}
