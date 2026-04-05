// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.inventory

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory
import com.joyousrebellion.mutualaid.core.shared.designsystem.ChicagoFlagPalette
import java.util.UUID

@Composable
fun SiteInventoryScreen(
    siteId: UUID,
    viewModel: SiteInventoryViewModel = hiltViewModel(),
    onNavigateToTransfer: () -> Unit = {},
    onBack: () -> Unit = {},
) {
    val items by viewModel.items.collectAsState()
    val categoryFilter by viewModel.categoryFilter.collectAsState()

    LaunchedEffect(siteId) {
        viewModel.loadSite(siteId)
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
                text = "Site Inventory",
                color = ChicagoFlagPalette.OffWhite,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        // Category filter chips
        LazyRow(
            modifier = Modifier.padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                FilterChip(
                    selected = categoryFilter == null,
                    onClick = { viewModel.setFilter(null) },
                    label = { Text("All") },
                )
            }
            items(ItemCategory.entries) { category ->
                FilterChip(
                    selected = categoryFilter == category,
                    onClick = { viewModel.setFilter(category) },
                    label = { Text(category.name) },
                )
            }
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(items) { item ->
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
                        Column {
                            Text(
                                text = item.category.name,
                                color = ChicagoFlagPalette.OffWhite,
                                fontWeight = FontWeight.SemiBold,
                            )
                            item.subcategory?.let {
                                Text(
                                    text = it,
                                    color = ChicagoFlagPalette.DisabledText,
                                    fontSize = 12.sp,
                                )
                            }
                        }
                        Text(
                            text = item.quantityOnHand.toString(),
                            color = if (item.quantityOnHand <= item.lowStockThreshold) {
                                ChicagoFlagPalette.Red
                            } else {
                                ChicagoFlagPalette.SkyBlue
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                        )
                    }
                }
            }
        }
    }
}
