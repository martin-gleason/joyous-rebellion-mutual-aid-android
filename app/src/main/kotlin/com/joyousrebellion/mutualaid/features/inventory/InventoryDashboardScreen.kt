// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.inventory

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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.joyousrebellion.mutualaid.core.shared.designsystem.ChicagoFlagPalette

@Composable
fun InventoryDashboardScreen(
    viewModel: InventoryDashboardViewModel = hiltViewModel(),
    onNavigateToIntake: () -> Unit = {},
    onNavigateToDistribution: () -> Unit = {},
) {
    val categoryCounts by viewModel.categoryCounts.collectAsState()
    val lowStockItems by viewModel.lowStockItems.collectAsState()
    val recentTransactions by viewModel.recentTransactions.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Text(
                text = "Inventory Dashboard",
                color = ChicagoFlagPalette.OffWhite,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        // Action buttons
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Button(
                    onClick = onNavigateToIntake,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ChicagoFlagPalette.SkyBlue,
                    ),
                ) {
                    Text("Intake")
                }
                Button(
                    onClick = onNavigateToDistribution,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ChicagoFlagPalette.SkyBlue,
                    ),
                ) {
                    Text("Distribute")
                }
            }
        }

        // Category counts
        item {
            Text(
                text = "Items by Category",
                color = ChicagoFlagPalette.OffWhite,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
            )
        }

        if (categoryCounts.isEmpty()) {
            item {
                Text(
                    text = "No items yet. Start by recording an intake.",
                    color = ChicagoFlagPalette.DisabledText,
                    fontSize = 14.sp,
                )
            }
        } else {
            items(categoryCounts.entries.toList()) { (category, count) ->
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = ChicagoFlagPalette.SurfaceDark,
                    ),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = category.name,
                            color = ChicagoFlagPalette.OffWhite,
                        )
                        Text(
                            text = count.toString(),
                            color = ChicagoFlagPalette.SkyBlue,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }
        }

        // Low stock alerts
        if (lowStockItems.isNotEmpty()) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Low Stock Alerts",
                    color = ChicagoFlagPalette.Red,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                )
            }

            items(lowStockItems) { item ->
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = ChicagoFlagPalette.SurfaceDark,
                    ),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                    ) {
                        Text(
                            text = "${item.category.name}${item.subcategory?.let { " - $it" } ?: ""}",
                            color = ChicagoFlagPalette.OffWhite,
                        )
                        Text(
                            text = "${item.quantityOnHand} remaining (threshold: ${item.lowStockThreshold})",
                            color = ChicagoFlagPalette.Red,
                            fontSize = 12.sp,
                        )
                    }
                }
            }
        }

        // Recent transactions
        if (recentTransactions.isNotEmpty()) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Recent Transactions",
                    color = ChicagoFlagPalette.OffWhite,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                )
            }

            items(recentTransactions) { tx ->
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = ChicagoFlagPalette.SurfaceDark,
                    ),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = "${tx.type.name}: ${tx.itemCategory.name}",
                            color = ChicagoFlagPalette.OffWhite,
                        )
                        Text(
                            text = "x${tx.quantity}",
                            color = ChicagoFlagPalette.SkyBlue,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }
        }
    }
}
