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

    // M-MA-2: Drives & Scheduling
    data object RideBoard : Routes("ride_board")
    data object RideRequestForm : Routes("ride_request_form")
    data object DriverDashboard : Routes("driver_dashboard")
    data object DriverVetting : Routes("driver_vetting")
    data object MileageReport : Routes("mileage_report")

    // M-MA-3: Compliance & Reporting
    data object EntityNavigator : Routes("entity_navigator")
    data object ResourcePoolDashboard : Routes("resource_pool_dashboard")
    data object ComminglingFlags : Routes("commingling_flags")
    data object ComplianceReport : Routes("compliance_report")
    data object GrantReport : Routes("grant_report")
    data object IssueCampaignReport : Routes("issue_campaign_report")

    // M-MA-4: Campaign Connection
    data object DataSharingConfig : Routes("data_sharing_config")
    data object DemandSignalPreview : Routes("demand_signal_preview")

    companion object {
        const val SITE_INVENTORY_PATTERN = "site_inventory/{siteId}"
        const val TRANSFER_FORM_PATTERN = "transfer_form/{fromSiteId}"
        const val SITE_FORM_PATTERN = "site_form/{siteId}"
    }
}
