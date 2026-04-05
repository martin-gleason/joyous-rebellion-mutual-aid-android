// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.sites

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.joyousrebellion.mutualaid.core.shared.designsystem.ChicagoFlagPalette
import java.util.UUID

@Composable
fun SiteListScreen(
    viewModel: SiteListViewModel = hiltViewModel(),
    onNavigateToSite: (UUID) -> Unit = {},
    onNavigateToAddSite: () -> Unit = {},
) {
    val sites by viewModel.sites.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
        ) {
            Text(
                text = "Sites",
                color = ChicagoFlagPalette.OffWhite,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
            )

            if (sites.isEmpty()) {
                Text(
                    text = "No sites yet. Tap + to add one.",
                    color = ChicagoFlagPalette.DisabledText,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 16.dp),
                )
            } else {
                LazyColumn(
                    modifier = Modifier.padding(top = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(sites) { site ->
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = ChicagoFlagPalette.SurfaceDark,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onNavigateToSite(site.id) },
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    // Active/inactive indicator
                                    Box(
                                        modifier = Modifier
                                            .size(10.dp)
                                            .clip(CircleShape)
                                            .then(
                                                Modifier.padding(0.dp),
                                            ),
                                    ) {
                                        androidx.compose.foundation.Canvas(
                                            modifier = Modifier.fillMaxSize(),
                                        ) {
                                            drawCircle(
                                                color = if (site.isActive) {
                                                    ChicagoFlagPalette.SkyBlue
                                                } else {
                                                    ChicagoFlagPalette.DisabledText
                                                },
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.width(12.dp))

                                    Column {
                                        Text(
                                            text = site.name,
                                            color = ChicagoFlagPalette.OffWhite,
                                            fontWeight = FontWeight.SemiBold,
                                        )
                                        site.address?.let {
                                            Text(
                                                text = it,
                                                color = ChicagoFlagPalette.DisabledText,
                                                fontSize = 12.sp,
                                            )
                                        }
                                    }
                                }

                                SuggestionChip(
                                    onClick = {},
                                    label = {
                                        Text(
                                            text = site.type.name,
                                            fontSize = 12.sp,
                                        )
                                    },
                                )
                            }
                        }
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = onNavigateToAddSite,
            containerColor = ChicagoFlagPalette.SkyBlue,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
        ) {
            Icon(
                Icons.Filled.Add,
                contentDescription = "Add site",
            )
        }
    }
}
