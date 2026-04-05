// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.entities

enum class SiteType { permanent, popup, mobile }

enum class ItemCategory { clothing, food, hygiene, baby, medical, narcan, books, household, other }

enum class TransactionType { intake, distribution, transferOut, transferIn }

enum class ResourcePool { mutualAid, campaign }

enum class MARoleType { maVolunteer, maDriver, maAdmin, communityMember, itScout }

// M-MA-2: Drives & Scheduling
enum class RideStatus { open, claimed, inProgress, completed, cancelled }

enum class ReimbursementStatus { pending, submitted, approved, paid }

enum class SafetyStatus { cleared, flagged, suspended }

enum class DestinationType { mutualAidSite, medicalAppointment, governmentOffice, groceryStore, shelter, other }

// M-MA-3: Compliance & Reporting
enum class EntityType { c3, c4, pac, mutualAid }
