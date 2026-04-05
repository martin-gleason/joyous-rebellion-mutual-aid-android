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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.joyousrebellion.mutualaid.core.shared.designsystem.ChicagoFlagPalette
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DriverDashboardScreen(
    viewModel: DriverDashboardViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val claimedRides by viewModel.claimedRides.collectAsState()
    val completedLogs by viewModel.completedLogs.collectAsState()
    val totalMileage by viewModel.totalMileage.collectAsState()
    val dateFormat = remember { SimpleDateFormat("MMM d, h:mm a", Locale.getDefault()) }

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
                text = "Driver Dashboard",
                color = ChicagoFlagPalette.OffWhite,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mileage summary
        Card(
            colors = CardDefaults.cardColors(
                containerColor = ChicagoFlagPalette.SurfaceDark,
            ),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Total Mileage",
                    color = ChicagoFlagPalette.DisabledText,
                    fontSize = 12.sp,
                )
                Text(
                    text = "%.1f miles".format(totalMileage),
                    color = ChicagoFlagPalette.SkyBlue,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Claimed Rides (${claimedRides.size})",
            color = ChicagoFlagPalette.OffWhite,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f),
        ) {
            items(claimedRides, key = { it.id }) { ride ->
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = ChicagoFlagPalette.SurfaceDark,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "${ride.pickupArea} -> ${ride.destinationArea}",
                            color = ChicagoFlagPalette.OffWhite,
                        )
                        Text(
                            text = "${ride.destinationType.name} | ${dateFormat.format(Date(ride.requestedTime))}",
                            color = ChicagoFlagPalette.DisabledText,
                            fontSize = 12.sp,
                        )
                        Text(
                            text = ride.status.name,
                            color = ChicagoFlagPalette.SkyBlue,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }
            }

            if (completedLogs.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Completed (${completedLogs.size})",
                        color = ChicagoFlagPalette.OffWhite,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
                items(completedLogs, key = { it.id }) { log ->
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = ChicagoFlagPalette.SurfaceDark,
                        ),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "%.1f mi | %d min".format(log.mileage, log.durationMinutes),
                                color = ChicagoFlagPalette.OffWhite,
                            )
                            Text(
                                text = "Reimbursement: ${log.reimbursementStatus.name}",
                                color = ChicagoFlagPalette.DisabledText,
                                fontSize = 12.sp,
                            )
                        }
                    }
                }
            }
        }
    }
}
