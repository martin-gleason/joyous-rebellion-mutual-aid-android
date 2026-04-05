// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.compliance

import androidx.lifecycle.ViewModel
import com.joyousrebellion.mutualaid.core.domain.entities.EntityType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

data class EntityRuleSet(
    val entityType: EntityType,
    val description: String,
    val rules: List<String>,
)

@HiltViewModel
class EntityNavigatorViewModel @Inject constructor() : ViewModel() {

    private val _selectedType = MutableStateFlow<EntityType?>(null)
    val selectedType: StateFlow<EntityType?> = _selectedType.asStateFlow()

    val ruleSets: List<EntityRuleSet> = listOf(
        EntityRuleSet(
            entityType = EntityType.c3,
            description = "501(c)(3) — Tax-exempt charitable organization",
            rules = listOf(
                "No political campaign intervention",
                "Limited lobbying activity",
                "Resources must serve charitable purposes",
                "Cannot transfer funds to c4/PAC for political use",
            ),
        ),
        EntityRuleSet(
            entityType = EntityType.c4,
            description = "501(c)(4) — Social welfare organization",
            rules = listOf(
                "May engage in political activities if not primary",
                "Lobbying is permitted",
                "Cannot coordinate with PAC on candidate spending",
                "Must maintain separate accounts from c3 funds",
            ),
        ),
        EntityRuleSet(
            entityType = EntityType.pac,
            description = "Political Action Committee",
            rules = listOf(
                "Can support/oppose candidates directly",
                "Must report all contributions and expenditures",
                "Cannot use c3 or mutual aid funds",
                "Contribution limits apply per election cycle",
            ),
        ),
        EntityRuleSet(
            entityType = EntityType.mutualAid,
            description = "Mutual Aid — Community direct support",
            rules = listOf(
                "Resources serve community needs directly",
                "No political campaign use of mutual aid resources",
                "Aggregate demand signals may bridge to campaign (counts only)",
                "Individual data never crosses to campaign app",
            ),
        ),
    )

    fun selectType(type: EntityType) {
        _selectedType.value = type
    }
}
