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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
fun ComplianceReportScreen(
    viewModel: ComplianceReportViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val entries by viewModel.entries.collectAsState()
    val exportedCsv by viewModel.exportedCsv.collectAsState()
    val dateFormat = remember { SimpleDateFormat("MMM d, yyyy", Locale.getDefault()) }

    LaunchedEffect(Unit) {
        viewModel.loadAll()
    }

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
                text = "Compliance Report",
                color = ChicagoFlagPalette.OffWhite,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Button(
                onClick = { viewModel.exportCsv() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = ChicagoFlagPalette.SkyBlue,
                ),
            ) {
                Text("Export CSV")
            }
        }

        if (exportedCsv != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "CSV generated (${exportedCsv!!.lines().size} lines)",
                color = ChicagoFlagPalette.SkyBlue,
                fontSize = 12.sp,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "${entries.size} ledger entries",
            color = ChicagoFlagPalette.DisabledText,
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(entries, key = { it.id }) { entry ->
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = ChicagoFlagPalette.SurfaceDark,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                text = "${entry.entityType.name} / ${entry.resourcePool.name}",
                                color = if (entry.isFlagged) ChicagoFlagPalette.Red else ChicagoFlagPalette.SkyBlue,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp,
                            )
                            Text(
                                text = "$%.2f".format(entry.amount),
                                color = ChicagoFlagPalette.OffWhite,
                            )
                        }
                        Text(
                            text = entry.description,
                            color = ChicagoFlagPalette.OffWhite,
                            fontSize = 13.sp,
                        )
                        Text(
                            text = "${dateFormat.format(Date(entry.periodStart))} - ${dateFormat.format(Date(entry.periodEnd))}",
                            color = ChicagoFlagPalette.DisabledText,
                            fontSize = 11.sp,
                        )
                    }
                }
            }
        }
    }
}
