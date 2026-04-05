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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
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

@Composable
fun DataSharingConfigScreen(
    viewModel: DataSharingConfigViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val sharingEnabled by viewModel.sharingEnabled.collectAsState()
    val selectedCategories by viewModel.selectedCategories.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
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
                text = "Data Sharing",
                color = ChicagoFlagPalette.OffWhite,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = ChicagoFlagPalette.SurfaceDark,
            ),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Aggregate demand signals only. No individual data is ever shared.",
                    color = ChicagoFlagPalette.DisabledText,
                    fontSize = 12.sp,
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Enable Sharing",
                        color = ChicagoFlagPalette.OffWhite,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Switch(
                        checked = sharingEnabled,
                        onCheckedChange = { viewModel.toggleSharing() },
                    )
                }
            }
        }

        if (sharingEnabled) {
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "Categories to share:",
                    color = ChicagoFlagPalette.OffWhite,
                    fontWeight = FontWeight.SemiBold,
                )
                Row {
                    TextButton(onClick = { viewModel.selectAllCategories() }) {
                        Text("All", color = ChicagoFlagPalette.SkyBlue)
                    }
                    TextButton(onClick = { viewModel.clearAllCategories() }) {
                        Text("None", color = ChicagoFlagPalette.SkyBlue)
                    }
                }
            }

            ItemCategory.entries.forEach { category ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Checkbox(
                        checked = category in selectedCategories,
                        onCheckedChange = { viewModel.toggleCategory(category) },
                    )
                    Text(
                        text = category.name,
                        color = ChicagoFlagPalette.OffWhite,
                    )
                }
            }
        }
    }
}
