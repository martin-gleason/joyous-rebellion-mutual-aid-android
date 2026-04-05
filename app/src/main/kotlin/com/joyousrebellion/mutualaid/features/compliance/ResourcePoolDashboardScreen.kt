// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.compliance

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.joyousrebellion.mutualaid.core.domain.entities.ResourcePool
import com.joyousrebellion.mutualaid.core.shared.designsystem.ChicagoFlagPalette

@Composable
fun ResourcePoolDashboardScreen(
    viewModel: ResourcePoolDashboardViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val poolSummaries by viewModel.poolSummaries.collectAsState()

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
                text = "Resource Pools",
                color = ChicagoFlagPalette.OffWhite,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        val maxAmount = poolSummaries.maxOfOrNull { it.totalAmount } ?: 1.0

        poolSummaries.forEach { summary ->
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = ChicagoFlagPalette.SurfaceDark,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = summary.pool.name,
                            color = ChicagoFlagPalette.OffWhite,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f),
                        )
                        Text(
                            text = "${summary.entryCount} entries",
                            color = ChicagoFlagPalette.DisabledText,
                            fontSize = 12.sp,
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Bar visualization
                    val fraction = if (maxAmount > 0) (summary.totalAmount / maxAmount).toFloat() else 0f
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(24.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(ChicagoFlagPalette.DarkBackground),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(fraction.coerceIn(0f, 1f))
                                .height(24.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    if (summary.pool == ResourcePool.mutualAid) {
                                        ChicagoFlagPalette.SkyBlue
                                    } else {
                                        ChicagoFlagPalette.Red.copy(alpha = 0.7f)
                                    },
                                ),
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "$%.2f".format(summary.totalAmount),
                        color = ChicagoFlagPalette.OffWhite,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    }
}
