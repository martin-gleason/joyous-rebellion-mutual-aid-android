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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.joyousrebellion.mutualaid.core.domain.entities.ItemCategory
import com.joyousrebellion.mutualaid.core.domain.entities.ResourcePool
import com.joyousrebellion.mutualaid.core.shared.designsystem.ChicagoFlagPalette

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IntakeFormScreen(
    viewModel: IntakeFormViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val sites by viewModel.sites.collectAsState()
    val selectedSite by viewModel.selectedSite.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val subcategory by viewModel.subcategory.collectAsState()
    val quantity by viewModel.quantity.collectAsState()
    val donorName by viewModel.donorName.collectAsState()
    val resourcePool by viewModel.resourcePool.collectAsState()
    val notes by viewModel.notes.collectAsState()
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
                text = "Record Intake",
                color = ChicagoFlagPalette.OffWhite,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Site picker
        var siteExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = siteExpanded,
            onExpandedChange = { siteExpanded = it },
        ) {
            OutlinedTextField(
                value = selectedSite?.name ?: "Select site",
                onValueChange = {},
                readOnly = true,
                label = { Text("Site") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = siteExpanded) },
                colors = textFieldColors,
                modifier = Modifier.fillMaxWidth().menuAnchor(),
            )
            ExposedDropdownMenu(
                expanded = siteExpanded,
                onDismissRequest = { siteExpanded = false },
            ) {
                sites.forEach { site ->
                    DropdownMenuItem(
                        text = { Text(site.name) },
                        onClick = {
                            viewModel.selectSite(site)
                            siteExpanded = false
                        },
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Category picker
        var categoryExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = categoryExpanded,
            onExpandedChange = { categoryExpanded = it },
        ) {
            OutlinedTextField(
                value = selectedCategory.name,
                onValueChange = {},
                readOnly = true,
                label = { Text("Category") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
                colors = textFieldColors,
                modifier = Modifier.fillMaxWidth().menuAnchor(),
            )
            ExposedDropdownMenu(
                expanded = categoryExpanded,
                onDismissRequest = { categoryExpanded = false },
            ) {
                ItemCategory.entries.forEach { category ->
                    DropdownMenuItem(
                        text = { Text(category.name) },
                        onClick = {
                            viewModel.selectCategory(category)
                            categoryExpanded = false
                        },
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = subcategory,
            onValueChange = { viewModel.updateSubcategory(it) },
            label = { Text("Subcategory") },
            colors = textFieldColors,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = quantity,
            onValueChange = { viewModel.updateQuantity(it) },
            label = { Text("Quantity") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = textFieldColors,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = donorName,
            onValueChange = { viewModel.updateDonorName(it) },
            label = { Text("Donor Name (optional)") },
            colors = textFieldColors,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Resource pool picker
        var poolExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = poolExpanded,
            onExpandedChange = { poolExpanded = it },
        ) {
            OutlinedTextField(
                value = resourcePool.name,
                onValueChange = {},
                readOnly = true,
                label = { Text("Resource Pool") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = poolExpanded) },
                colors = textFieldColors,
                modifier = Modifier.fillMaxWidth().menuAnchor(),
            )
            ExposedDropdownMenu(
                expanded = poolExpanded,
                onDismissRequest = { poolExpanded = false },
            ) {
                ResourcePool.entries.forEach { pool ->
                    DropdownMenuItem(
                        text = { Text(pool.name) },
                        onClick = {
                            viewModel.selectResourcePool(pool)
                            poolExpanded = false
                        },
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = notes,
            onValueChange = { viewModel.updateNotes(it) },
            label = { Text("Notes") },
            colors = textFieldColors,
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Button(
                onClick = onBack,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ChicagoFlagPalette.SurfaceDark,
                ),
            ) {
                Text("Cancel", color = ChicagoFlagPalette.OffWhite)
            }
            Button(
                onClick = { viewModel.save() },
                modifier = Modifier.weight(1f),
                enabled = selectedSite != null && quantity.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ChicagoFlagPalette.SkyBlue,
                ),
            ) {
                Text("Save Intake")
            }
        }
    }
}
