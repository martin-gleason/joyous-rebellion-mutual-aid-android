// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.joyousrebellion.mutualaid.core.shared.designsystem.ChicagoFlagPalette
import com.joyousrebellion.mutualaid.features.compliance.ComminglingFlagsScreen
import com.joyousrebellion.mutualaid.features.compliance.ComplianceReportScreen
import com.joyousrebellion.mutualaid.features.compliance.EntityNavigatorScreen
import com.joyousrebellion.mutualaid.features.compliance.ResourcePoolDashboardScreen
import com.joyousrebellion.mutualaid.features.drives.DriverDashboardScreen
import com.joyousrebellion.mutualaid.features.drives.DriverVettingScreen
import com.joyousrebellion.mutualaid.features.drives.MileageReportScreen
import com.joyousrebellion.mutualaid.features.drives.RideBoardScreen
import com.joyousrebellion.mutualaid.features.drives.RideRequestFormScreen
import com.joyousrebellion.mutualaid.features.inventory.DistributionFormScreen
import com.joyousrebellion.mutualaid.features.inventory.IntakeFormScreen
import com.joyousrebellion.mutualaid.features.inventory.InventoryDashboardScreen
import com.joyousrebellion.mutualaid.features.inventory.SiteInventoryScreen
import com.joyousrebellion.mutualaid.features.inventory.TransferFormScreen
import com.joyousrebellion.mutualaid.features.reports.GrantReportScreen
import com.joyousrebellion.mutualaid.features.reports.IssueCampaignReportScreen
import com.joyousrebellion.mutualaid.features.settings.DataSharingConfigScreen
import com.joyousrebellion.mutualaid.features.settings.DemandSignalPreviewScreen
import com.joyousrebellion.mutualaid.features.settings.MASettingsScreen
import com.joyousrebellion.mutualaid.features.sites.SiteFormScreen
import com.joyousrebellion.mutualaid.features.sites.SiteListScreen
import java.util.UUID

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    Scaffold(
        containerColor = ChicagoFlagPalette.DarkBackground,
        bottomBar = { BottomNavBar(navController) },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.Dashboard.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            // ---------------------------------------------------------------
            // Inventory (M-MA-1)
            // ---------------------------------------------------------------
            composable(Routes.Dashboard.route) {
                InventoryDashboardScreen(
                    onNavigateToIntake = { navController.navigate(Routes.IntakeForm.route) },
                    onNavigateToDistribution = { navController.navigate(Routes.DistributionForm.route) },
                )
            }

            composable(Routes.Inventory.route) {
                InventoryDashboardScreen(
                    onNavigateToIntake = { navController.navigate(Routes.IntakeForm.route) },
                    onNavigateToDistribution = { navController.navigate(Routes.DistributionForm.route) },
                )
            }

            composable(
                route = Routes.SITE_INVENTORY_PATTERN,
                arguments = listOf(navArgument("siteId") { type = NavType.StringType }),
            ) { backStackEntry ->
                val siteId = UUID.fromString(backStackEntry.arguments?.getString("siteId"))
                SiteInventoryScreen(
                    siteId = siteId,
                    onNavigateToTransfer = { navController.navigate(Routes.TransferForm(siteId).route) },
                    onBack = { navController.popBackStack() },
                )
            }

            composable(Routes.IntakeForm.route) {
                IntakeFormScreen(onBack = { navController.popBackStack() })
            }

            composable(Routes.DistributionForm.route) {
                DistributionFormScreen(onBack = { navController.popBackStack() })
            }

            composable(
                route = Routes.TRANSFER_FORM_PATTERN,
                arguments = listOf(navArgument("fromSiteId") { type = NavType.StringType }),
            ) { backStackEntry ->
                val fromSiteId = UUID.fromString(backStackEntry.arguments?.getString("fromSiteId"))
                TransferFormScreen(
                    fromSiteId = fromSiteId,
                    onBack = { navController.popBackStack() },
                )
            }

            composable(Routes.Sites.route) {
                SiteListScreen(
                    onNavigateToSite = { siteId ->
                        navController.navigate(Routes.SiteInventory(siteId).route)
                    },
                    onNavigateToAddSite = {
                        navController.navigate(Routes.SiteForm().route)
                    },
                )
            }

            composable(
                route = Routes.SITE_FORM_PATTERN,
                arguments = listOf(navArgument("siteId") { type = NavType.StringType }),
            ) {
                SiteFormScreen(onBack = { navController.popBackStack() })
            }

            composable(Routes.Settings.route) {
                MASettingsScreen(
                    onNavigateToDataSharing = { navController.navigate(Routes.DataSharingConfig.route) },
                    onNavigateToSignalPreview = { navController.navigate(Routes.DemandSignalPreview.route) },
                    onNavigateToCompliance = { navController.navigate(Routes.EntityNavigator.route) },
                    onNavigateToReports = { navController.navigate(Routes.GrantReport.route) },
                )
            }

            // ---------------------------------------------------------------
            // Drives (M-MA-2)
            // ---------------------------------------------------------------
            composable(Routes.RideBoard.route) {
                RideBoardScreen(
                    onNavigateToRequestForm = { navController.navigate(Routes.RideRequestForm.route) },
                    onNavigateToDriverDashboard = { navController.navigate(Routes.DriverDashboard.route) },
                )
            }

            composable(Routes.RideRequestForm.route) {
                RideRequestFormScreen(onBack = { navController.popBackStack() })
            }

            composable(Routes.DriverDashboard.route) {
                DriverDashboardScreen(onBack = { navController.popBackStack() })
            }

            composable(Routes.DriverVetting.route) {
                DriverVettingScreen(onBack = { navController.popBackStack() })
            }

            composable(Routes.MileageReport.route) {
                MileageReportScreen(onBack = { navController.popBackStack() })
            }

            // ---------------------------------------------------------------
            // Compliance (M-MA-3)
            // ---------------------------------------------------------------
            composable(Routes.EntityNavigator.route) {
                EntityNavigatorScreen(onBack = { navController.popBackStack() })
            }

            composable(Routes.ResourcePoolDashboard.route) {
                ResourcePoolDashboardScreen(onBack = { navController.popBackStack() })
            }

            composable(Routes.ComminglingFlags.route) {
                ComminglingFlagsScreen(onBack = { navController.popBackStack() })
            }

            composable(Routes.ComplianceReport.route) {
                ComplianceReportScreen(onBack = { navController.popBackStack() })
            }

            // ---------------------------------------------------------------
            // Reports (M-MA-3)
            // ---------------------------------------------------------------
            composable(Routes.GrantReport.route) {
                GrantReportScreen(onBack = { navController.popBackStack() })
            }

            composable(Routes.IssueCampaignReport.route) {
                IssueCampaignReportScreen(onBack = { navController.popBackStack() })
            }

            // ---------------------------------------------------------------
            // Campaign Connection (M-MA-4)
            // ---------------------------------------------------------------
            composable(Routes.DataSharingConfig.route) {
                DataSharingConfigScreen(onBack = { navController.popBackStack() })
            }

            composable(Routes.DemandSignalPreview.route) {
                DemandSignalPreviewScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}
