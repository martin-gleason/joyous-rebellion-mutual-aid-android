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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.joyousrebellion.mutualaid.core.domain.entities.DestinationType
import com.joyousrebellion.mutualaid.core.domain.entities.RideRequest
import com.joyousrebellion.mutualaid.core.shared.designsystem.ChicagoFlagPalette
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RideBoardScreen(
    viewModel: RideBoardViewModel = hiltViewModel(),
    onNavigateToRequestForm: () -> Unit = {},
    onNavigateToDriverDashboard: () -> Unit = {},
) {
    val requests by viewModel.requests.collectAsState()
    val selectedFilter by viewModel.selectedFilter.collectAsState()

    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = ChicagoFlagPalette.OffWhite,
        unfocusedTextColor = ChicagoFlagPalette.OffWhite,
        focusedBorderColor = ChicagoFlagPalette.SkyBlue,
        unfocusedBorderColor = ChicagoFlagPalette.DisabledText,
        focusedLabelColor = ChicagoFlagPalette.SkyBlue,
        unfocusedLabelColor = ChicagoFlagPalette.DisabledText,
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        Text(
            text = "Ride Board",
            color = ChicagoFlagPalette.OffWhite,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Button(
                onClick = onNavigateToRequestForm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = ChicagoFlagPalette.SkyBlue,
                ),
                modifier = Modifier.weight(1f),
            ) {
                Text("Request Ride")
            }
            Button(
                onClick = onNavigateToDriverDashboard,
                colors = ButtonDefaults.buttonColors(
                    containerColor = ChicagoFlagPalette.SurfaceDark,
                ),
                modifier = Modifier.weight(1f),
            ) {
                Text("My Drives", color = ChicagoFlagPalette.OffWhite)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Destination filter
        var filterExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = filterExpanded,
            onExpandedChange = { filterExpanded = it },
        ) {
            OutlinedTextField(
                value = selectedFilter?.name ?: "All destinations",
                onValueChange = {},
                readOnly = true,
                label = { Text("Filter by destination") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = filterExpanded) },
                colors = textFieldColors,
                modifier = Modifier.fillMaxWidth().menuAnchor(),
            )
            ExposedDropdownMenu(
                expanded = filterExpanded,
                onDismissRequest = { filterExpanded = false },
            ) {
                DropdownMenuItem(
                    text = { Text("All destinations") },
                    onClick = {
                        viewModel.filterByDestination(null)
                        filterExpanded = false
                    },
                )
                DestinationType.entries.forEach { type ->
                    DropdownMenuItem(
                        text = { Text(type.name) },
                        onClick = {
                            viewModel.filterByDestination(type)
                            filterExpanded = false
                        },
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (requests.isEmpty()) {
            Text(
                text = "No open ride requests.",
                color = ChicagoFlagPalette.DisabledText,
                modifier = Modifier.padding(top = 24.dp),
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(requests, key = { it.id }) { request ->
                    RideRequestCard(request = request, onClaim = {
                        // TODO: Use actual current driver ID
                    })
                }
            }
        }
    }
}

@Composable
private fun RideRequestCard(
    request: RideRequest,
    onClaim: () -> Unit,
) {
    val dateFormat = remember { SimpleDateFormat("MMM d, h:mm a", Locale.getDefault()) }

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
                    text = request.destinationType.name,
                    color = ChicagoFlagPalette.SkyBlue,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = dateFormat.format(Date(request.requestedTime)),
                    color = ChicagoFlagPalette.DisabledText,
                    fontSize = 12.sp,
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "From: ${request.pickupArea}",
                color = ChicagoFlagPalette.OffWhite,
            )
            Text(
                text = "To: ${request.destinationArea}",
                color = ChicagoFlagPalette.OffWhite,
            )

            if (request.isRecurring) {
                Text(
                    text = "Recurring: ${request.recurrencePattern ?: "Yes"}",
                    color = ChicagoFlagPalette.DisabledText,
                    fontSize = 12.sp,
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onClaim,
                colors = ButtonDefaults.buttonColors(
                    containerColor = ChicagoFlagPalette.SkyBlue,
                ),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Claim This Ride")
            }
        }
    }
}
