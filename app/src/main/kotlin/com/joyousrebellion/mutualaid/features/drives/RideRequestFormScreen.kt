// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.drives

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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.joyousrebellion.mutualaid.core.shared.designsystem.ChicagoFlagPalette

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RideRequestFormScreen(
    viewModel: RideRequestFormViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val destinationType by viewModel.destinationType.collectAsState()
    val pickupArea by viewModel.pickupArea.collectAsState()
    val pickupAddress by viewModel.pickupAddress.collectAsState()
    val destinationArea by viewModel.destinationArea.collectAsState()
    val isRecurring by viewModel.isRecurring.collectAsState()
    val recurrencePattern by viewModel.recurrencePattern.collectAsState()
    val saved by viewModel.saved.collectAsState()

    LaunchedEffect(saved) {
        if (saved) onBack()
    }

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
                text = "Request a Ride",
                color = ChicagoFlagPalette.OffWhite,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Destination type picker
        var destExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = destExpanded,
            onExpandedChange = { destExpanded = it },
        ) {
            OutlinedTextField(
                value = destinationType.name,
                onValueChange = {},
                readOnly = true,
                label = { Text("Destination Type") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = destExpanded) },
                colors = textFieldColors,
                modifier = Modifier.fillMaxWidth().menuAnchor(),
            )
            ExposedDropdownMenu(
                expanded = destExpanded,
                onDismissRequest = { destExpanded = false },
            ) {
                DestinationType.entries.forEach { type ->
                    DropdownMenuItem(
                        text = { Text(type.name) },
                        onClick = {
                            viewModel.selectDestinationType(type)
                            destExpanded = false
                        },
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = pickupArea,
            onValueChange = { viewModel.updatePickupArea(it) },
            label = { Text("Pickup Area") },
            colors = textFieldColors,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = pickupAddress,
            onValueChange = { viewModel.updatePickupAddress(it) },
            label = { Text("Pickup Address (optional)") },
            colors = textFieldColors,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = destinationArea,
            onValueChange = { viewModel.updateDestinationArea(it) },
            label = { Text("Destination Area") },
            colors = textFieldColors,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = isRecurring,
                onCheckedChange = { viewModel.toggleRecurring() },
            )
            Text("Recurring ride", color = ChicagoFlagPalette.OffWhite)
        }

        if (isRecurring) {
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = recurrencePattern,
                onValueChange = { viewModel.updateRecurrencePattern(it) },
                label = { Text("Recurrence Pattern (e.g., weekly Mon/Wed)") },
                colors = textFieldColors,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { viewModel.save() },
            modifier = Modifier.fillMaxWidth(),
            enabled = pickupArea.isNotBlank() && destinationArea.isNotBlank(),
            colors = ButtonDefaults.buttonColors(
                containerColor = ChicagoFlagPalette.SkyBlue,
            ),
        ) {
            Text("Submit Request")
        }
    }
}
