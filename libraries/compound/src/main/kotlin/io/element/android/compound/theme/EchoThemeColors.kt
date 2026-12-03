/*
 * Copyright (c) 2026 Le Fil Écho.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 */

package io.element.android.compound.theme

import androidx.compose.ui.graphics.Color
import io.element.android.compound.tokens.generated.SemanticColors

/** Contractual Écho colors for the active native send button. */
val echoSendButtonBackground = Color(0xFF13016F)
val echoSendButtonIcon = Color(0xFFFFFFFF)

/** Preserves the validated general Echo branding used outside the authenticated conversation list. */
fun SemanticColors.withEchoBranding(): SemanticColors = if (isLight) {
    copy(
        bgActionPrimaryRest = Color(0xFF38306B),
        bgAccentRest = Color(0xFF4A0050),
        textActionAccent = Color(0xFF4A0050),
        textOnSolidPrimary = Color(0xFFFFFFFF),
    )
} else {
    this
}

/** Applies the contractual E05.10 palette to the authenticated conversation list. */
fun SemanticColors.withEchoConversationBranding(): SemanticColors = if (isLight) {
    copy(
        bgActionPrimaryRest = Color(0xFF13016F),
        bgCanvasDefault = Color(0xFFFBF8FD),
        bgCanvasDefaultLevel1 = Color(0xFFFFFFFF),
        bgSubtlePrimary = Color(0xFFF3EFF8),
        bgSubtleSecondary = Color(0xFFF3EFF8),
        gradientActionStop1 = Color(0xFF13016F),
        gradientActionStop2 = Color(0xFF13016F),
        gradientActionStop3 = Color(0xFF13016F),
        gradientActionStop4 = Color(0xFF13016F),
        textOnSolidPrimary = Color(0xFFFFFFFF),
        gradientSubtleStop1 = Color(0xFFE9E3F3),
        gradientSubtleStop2 = Color(0xFFE9E3F3),
        gradientSubtleStop3 = Color(0xFFFBF8FD),
        gradientSubtleStop4 = Color(0xFFFBF8FD),
        gradientSubtleStop5 = Color(0xFFFBF8FD),
        gradientSubtleStop6 = Color(0xFFFBF8FD),
    )
} else {
    copy(
        gradientActionStop1 = Color(0xFF13016F),
        gradientActionStop2 = Color(0xFF13016F),
        gradientActionStop3 = Color(0xFF13016F),
        gradientActionStop4 = Color(0xFF13016F),
        gradientSubtleStop1 = Color.Transparent,
        gradientSubtleStop2 = Color.Transparent,
        gradientSubtleStop3 = Color.Transparent,
        gradientSubtleStop4 = Color.Transparent,
        gradientSubtleStop5 = Color.Transparent,
        gradientSubtleStop6 = Color.Transparent,
    )
}
