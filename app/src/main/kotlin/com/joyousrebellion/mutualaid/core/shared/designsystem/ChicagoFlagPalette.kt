// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.shared.designsystem

import androidx.compose.ui.graphics.Color

/// Chicago Flag-inspired color palette, adapted for WCAG AA accessibility.
///
/// Dark mode is the default. All colors meet minimum contrast ratios
/// against the dark background.
object ChicagoFlagPalette {
    /// Primary accent — interactive elements, selected states.
    val SkyBlue = Color(0xFFB3DDF2)

    /// Alerts, hostile sentiment — used sparingly.
    val Red = Color(0xFFCE1126)

    /// Text and borders on dark backgrounds.
    val OffWhite = Color(0xFFF5F5F0)

    /// Primary background — warm neutral, not pure black.
    val DarkBackground = Color(0xFF1C1C1E)

    /// Secondary background — slightly lighter for cards and surfaces.
    val SurfaceDark = Color(0xFF2C2C2E)

    /// Disabled/inactive text.
    val DisabledText = Color(0xFF8E8E93)
}
