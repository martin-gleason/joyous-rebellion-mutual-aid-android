// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.compliance

import androidx.compose.foundation.clickable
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.joyousrebellion.mutualaid.core.shared.designsystem.ChicagoFlagPalette

@Composable
fun EntityNavigatorScreen(
    viewModel: EntityNavigatorViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val selectedType by viewModel.selectedType.collectAsState()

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
                text = "Entity Navigator",
                color = ChicagoFlagPalette.OffWhite,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Select an organization type to view compliance rules:",
            color = ChicagoFlagPalette.DisabledText,
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(viewModel.ruleSets) { ruleSet ->
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (selectedType == ruleSet.entityType) {
                            ChicagoFlagPalette.SkyBlue.copy(alpha = 0.15f)
                        } else {
                            ChicagoFlagPalette.SurfaceDark
                        },
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.selectType(ruleSet.entityType) },
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = ruleSet.entityType.name,
                            color = ChicagoFlagPalette.SkyBlue,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                        )
                        Text(
                            text = ruleSet.description,
                            color = ChicagoFlagPalette.OffWhite,
                            fontSize = 14.sp,
                        )

                        if (selectedType == ruleSet.entityType) {
                            Spacer(modifier = Modifier.height(8.dp))
                            ruleSet.rules.forEach { rule ->
                                Text(
                                    text = "- $rule",
                                    color = ChicagoFlagPalette.OffWhite,
                                    fontSize = 13.sp,
                                    modifier = Modifier.padding(start = 8.dp, top = 4.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
