// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.joyousrebellion.mutualaid.core.shared.designsystem.ChicagoFlagPalette

@Composable
fun MASettingsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        Text(
            text = "Settings",
            color = ChicagoFlagPalette.OffWhite,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
        )

        Spacer(modifier = Modifier.height(24.dp))

        // User info section
        Card(
            colors = CardDefaults.cardColors(
                containerColor = ChicagoFlagPalette.SurfaceDark,
            ),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Display Name",
                    color = ChicagoFlagPalette.DisabledText,
                    fontSize = 12.sp,
                )
                Text(
                    text = "Anonymous Volunteer",
                    color = ChicagoFlagPalette.OffWhite,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Role",
                    color = ChicagoFlagPalette.DisabledText,
                    fontSize = 12.sp,
                )
                Text(
                    text = "MA Volunteer",
                    color = ChicagoFlagPalette.OffWhite,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        HorizontalDivider(color = ChicagoFlagPalette.SurfaceDark)

        Spacer(modifier = Modifier.height(24.dp))

        // About section
        Card(
            colors = CardDefaults.cardColors(
                containerColor = ChicagoFlagPalette.SurfaceDark,
            ),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "About",
                    color = ChicagoFlagPalette.OffWhite,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "JR Mutual Aid",
                    color = ChicagoFlagPalette.OffWhite,
                    fontSize = 16.sp,
                )
                Text(
                    text = "Version 0.3.3",
                    color = ChicagoFlagPalette.DisabledText,
                    fontSize = 14.sp,
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Licensed under AGPL-3.0-or-later",
                    color = ChicagoFlagPalette.DisabledText,
                    fontSize = 14.sp,
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Copyright (C) 2026 Martin Gleason & Arthur Dennis",
                    color = ChicagoFlagPalette.DisabledText,
                    fontSize = 14.sp,
                )
            }
        }
    }
}
