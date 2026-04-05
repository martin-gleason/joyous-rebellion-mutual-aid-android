// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.drives

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.joyousrebellion.mutualaid.core.domain.entities.DriverProfile
import com.joyousrebellion.mutualaid.core.shared.designsystem.ChicagoFlagPalette
import java.util.UUID

@Composable
fun DriverVettingScreen(
    viewModel: DriverVettingViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val profiles by viewModel.profiles.collectAsState()

    // TODO: Replace with actual admin user ID from auth
    val adminId = UUID.randomUUID()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = ChicagoFlagPalette.OffWhite,
                )
            }
            Text(
                text = "Driver Vetting",
                color = ChicagoFlagPalette.OffWhite,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (profiles.isEmpty()) {
            Text(
                text = "No driver profiles found.",
                color = ChicagoFlagPalette.DisabledText,
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(profiles, key = { it.userId }) { profile ->
                    DriverProfileCard(
                        profile = profile,
                        onVerifyLicense = { viewModel.verifyLicense(profile, adminId) },
                        onVerifyInsurance = { viewModel.verifyInsurance(profile, adminId, null) },
                    )
                }
            }
        }
    }
}

@Composable
private fun DriverProfileCard(
    profile: DriverProfile,
    onVerifyLicense: () -> Unit,
    onVerifyInsurance: () -> Unit,
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = ChicagoFlagPalette.SurfaceDark,
        ),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Driver: ${profile.userId}",
                color = ChicagoFlagPalette.OffWhite,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "License: ${if (profile.licenseVerified) "Verified" else "Unverified"}",
                color = if (profile.licenseVerified) ChicagoFlagPalette.SkyBlue else ChicagoFlagPalette.Red,
                fontSize = 14.sp,
            )
            Text(
                text = "Insurance: ${if (profile.insuranceVerified) "Verified" else "Unverified"}",
                color = if (profile.insuranceVerified) ChicagoFlagPalette.SkyBlue else ChicagoFlagPalette.Red,
                fontSize = 14.sp,
            )
            Text(
                text = "Safety: ${profile.safetyStatus.name}",
                color = when (profile.safetyStatus) {
                    com.joyousrebellion.mutualaid.core.domain.entities.SafetyStatus.cleared -> ChicagoFlagPalette.SkyBlue
                    com.joyousrebellion.mutualaid.core.domain.entities.SafetyStatus.flagged -> ChicagoFlagPalette.Red
                    com.joyousrebellion.mutualaid.core.domain.entities.SafetyStatus.suspended -> ChicagoFlagPalette.Red
                },
                fontSize = 14.sp,
            )

            if (profile.safetyNotes != null) {
                Text(
                    text = "Notes: ${profile.safetyNotes}",
                    color = ChicagoFlagPalette.DisabledText,
                    fontSize = 12.sp,
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (!profile.licenseVerified) {
                    Button(
                        onClick = onVerifyLicense,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ChicagoFlagPalette.SkyBlue,
                        ),
                    ) {
                        Text("Verify License")
                    }
                }
                if (!profile.insuranceVerified) {
                    Button(
                        onClick = onVerifyInsurance,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ChicagoFlagPalette.SkyBlue,
                        ),
                    ) {
                        Text("Verify Insurance")
                    }
                }
            }
        }
    }
}
