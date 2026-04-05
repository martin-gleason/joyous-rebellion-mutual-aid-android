// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.domain.entities

enum class SiteType { permanent, popup, mobile }

enum class ItemCategory { clothing, food, hygiene, baby, medical, narcan, books, household, other }

enum class TransactionType { intake, distribution, transferOut, transferIn }

enum class ResourcePool { mutualAid, campaign }

enum class MARoleType { maVolunteer, maDriver, maAdmin, communityMember }
