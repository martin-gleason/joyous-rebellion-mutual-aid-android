// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.settings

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
fun DemandSignalPreviewScreen(
    viewModel: DemandSignalPreviewViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val signals by viewModel.signals.collectAsState()
    val dateFormat = remember { SimpleDateFormat("MMM d, yyyy", Locale.getDefault()) }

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
                text = "Demand Signal Preview",
                color = ChicagoFlagPalette.OffWhite,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Preview aggregate data before publishing. No individual data included.",
            color = ChicagoFlagPalette.DisabledText,
            fontSize = 12.sp,
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.generatePreview() },
            colors = ButtonDefaults.buttonColors(
                containerColor = ChicagoFlagPalette.SkyBlue,
            ),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Generate Preview")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (signals.isEmpty()) {
            Text(
                text = "No signals generated yet. Tap above to generate.",
                color = ChicagoFlagPalette.DisabledText,
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(signals, key = { it.id }) { signal ->
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = ChicagoFlagPalette.SurfaceDark,
                        ),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = signal.category.name,
                                    color = ChicagoFlagPalette.SkyBlue,
                                    fontWeight = FontWeight.SemiBold,
                                )
                                Text(
                                    text = "${signal.aggregateCount} items",
                                    color = ChicagoFlagPalette.OffWhite,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                )
                            }
                            if (signal.subcategory != null) {
                                Text(
                                    text = "Sub: ${signal.subcategory}",
                                    color = ChicagoFlagPalette.DisabledText,
                                    fontSize = 12.sp,
                                )
                            }
                            Text(
                                text = "${dateFormat.format(Date(signal.periodStart))} - ${dateFormat.format(Date(signal.periodEnd))}",
                                color = ChicagoFlagPalette.DisabledText,
                                fontSize = 12.sp,
                            )
                            Text(
                                text = if (signal.isPublished) "Published" else "Draft",
                                color = if (signal.isPublished) ChicagoFlagPalette.SkyBlue else ChicagoFlagPalette.DisabledText,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { viewModel.publishAll() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = ChicagoFlagPalette.SkyBlue,
                ),
                modifier = Modifier.fillMaxWidth(),
                enabled = signals.any { !it.isPublished },
            ) {
                Text("Publish All")
            }
        }
    }
}
