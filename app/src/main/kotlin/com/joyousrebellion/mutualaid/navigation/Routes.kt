// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.navigation

import java.util.UUID

sealed class Routes(val route: String) {
    data object Dashboard : Routes("dashboard")
    data object Inventory : Routes("inventory")
    data object Sites : Routes("sites")
    data object Settings : Routes("settings")
    data object IntakeForm : Routes("intake_form")
    data object DistributionForm : Routes("distribution_form")

    data class SiteInventory(val siteId: UUID) : Routes("site_inventory/${siteId}")
    data class TransferForm(val fromSiteId: UUID) : Routes("transfer_form/${fromSiteId}")
    data class SiteForm(val siteId: UUID? = null) : Routes("site_form/${siteId ?: "new"}")

    companion object {
        const val SITE_INVENTORY_PATTERN = "site_inventory/{siteId}"
        const val TRANSFER_FORM_PATTERN = "transfer_form/{fromSiteId}"
        const val SITE_FORM_PATTERN = "site_form/{siteId}"
    }
}
