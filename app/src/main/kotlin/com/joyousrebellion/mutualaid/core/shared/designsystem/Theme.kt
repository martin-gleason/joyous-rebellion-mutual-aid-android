// Copyright (C) 2026 Martin Gleason & Arthur Dennis
// Licensed under AGPL-3.0-or-later

package com.joyousrebellion.mutualaid.core.shared.designsystem

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

/// Dark-first color scheme using the Chicago Flag palette.
private val DarkColorScheme = darkColorScheme(
    primary = ChicagoFlagPalette.SkyBlue,
    onPrimary = ChicagoFlagPalette.DarkBackground,
    secondary = ChicagoFlagPalette.SkyBlue,
    onSecondary = ChicagoFlagPalette.DarkBackground,
    error = ChicagoFlagPalette.Red,
    onError = ChicagoFlagPalette.OffWhite,
    background = ChicagoFlagPalette.DarkBackground,
    onBackground = ChicagoFlagPalette.OffWhite,
    surface = ChicagoFlagPalette.SurfaceDark,
    onSurface = ChicagoFlagPalette.OffWhite,
    surfaceVariant = ChicagoFlagPalette.SurfaceDark,
    onSurfaceVariant = ChicagoFlagPalette.OffWhite,
)

/// Mutual Aid Material 3 theme.
///
/// Dark mode by default. The Chicago Flag palette provides a politically
/// neutral, high-contrast design language shared with the campaign app.
@Composable
fun MutualAidTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        content = content,
    )
}
