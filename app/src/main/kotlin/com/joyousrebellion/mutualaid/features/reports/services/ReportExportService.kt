// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.features.reports.services

import com.joyousrebellion.mutualaid.core.domain.entities.ComplianceLedger
import com.joyousrebellion.mutualaid.core.domain.entities.DemandSignal
import com.joyousrebellion.mutualaid.core.domain.entities.RideLog
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Generates CSV exports for various report types.
 */
@Singleton
class ReportExportService @Inject constructor() {

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    fun exportComplianceLedger(entries: List<ComplianceLedger>): String {
        val header = "id,entityType,resourcePool,amount,description,isFlagged,flagReason,periodStart,periodEnd,createdAt"
        val rows = entries.map { e ->
            listOf(
                e.id,
                e.entityType.name,
                e.resourcePool.name,
                e.amount,
                "\"${e.description.replace("\"", "\"\"")}\"",
                e.isFlagged,
                "\"${(e.flagReason ?: "").replace("\"", "\"\"")}\"",
                dateFormat.format(Date(e.periodStart)),
                dateFormat.format(Date(e.periodEnd)),
                dateFormat.format(Date(e.createdAt)),
            ).joinToString(",")
        }
        return (listOf(header) + rows).joinToString("\n")
    }

    fun exportMileageReport(logs: List<RideLog>): String {
        val header = "id,requestId,driverId,mileage,durationMinutes,completedAt,reimbursementStatus,notes"
        val rows = logs.map { l ->
            listOf(
                l.id,
                l.requestId,
                l.driverId,
                l.mileage,
                l.durationMinutes,
                dateFormat.format(Date(l.completedAt)),
                l.reimbursementStatus.name,
                "\"${(l.notes ?: "").replace("\"", "\"\"")}\"",
            ).joinToString(",")
        }
        return (listOf(header) + rows).joinToString("\n")
    }

    fun exportDemandSignals(signals: List<DemandSignal>): String {
        val header = "id,category,subcategory,aggregateCount,periodStart,periodEnd,areaLabel,isPublished,createdAt"
        val rows = signals.map { s ->
            listOf(
                s.id,
                s.category.name,
                s.subcategory ?: "",
                s.aggregateCount,
                dateFormat.format(Date(s.periodStart)),
                dateFormat.format(Date(s.periodEnd)),
                s.areaLabel ?: "",
                s.isPublished,
                dateFormat.format(Date(s.createdAt)),
            ).joinToString(",")
        }
        return (listOf(header) + rows).joinToString("\n")
    }
}
