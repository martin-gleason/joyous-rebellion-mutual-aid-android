// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.compliance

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
fun ComminglingFlagsScreen(
    viewModel: ComminglingFlagsViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val flaggedEntries by viewModel.flaggedEntries.collectAsState()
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
                text = "Commingling Flags",
                color = ChicagoFlagPalette.OffWhite,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (flaggedEntries.isEmpty()) {
            Text(
                text = "No commingling flags found. All clear.",
                color = ChicagoFlagPalette.DisabledText,
            )
        } else {
            Text(
                text = "${flaggedEntries.size} flagged transaction(s)",
                color = ChicagoFlagPalette.Red,
                fontWeight = FontWeight.SemiBold,
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(flaggedEntries, key = { it.id }) { entry ->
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
                            ) {
                                Text(
                                    text = "${entry.entityType.name} / ${entry.resourcePool.name}",
                                    color = ChicagoFlagPalette.Red,
                                    fontWeight = FontWeight.SemiBold,
                                )
                                Text(
                                    text = "$%.2f".format(entry.amount),
                                    color = ChicagoFlagPalette.OffWhite,
                                    fontWeight = FontWeight.Bold,
                                )
                            }
                            Text(
                                text = entry.description,
                                color = ChicagoFlagPalette.OffWhite,
                                fontSize = 14.sp,
                            )
                            if (entry.flagReason != null) {
                                Text(
                                    text = "Reason: ${entry.flagReason}",
                                    color = ChicagoFlagPalette.Red.copy(alpha = 0.8f),
                                    fontSize = 12.sp,
                                )
                            }
                            Text(
                                text = "${dateFormat.format(Date(entry.periodStart))} - ${dateFormat.format(Date(entry.periodEnd))}",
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
