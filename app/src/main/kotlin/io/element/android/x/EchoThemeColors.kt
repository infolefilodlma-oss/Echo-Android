/*
 * Copyright (c) 2026 Le Fil Écho.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 */

package io.element.android.x

import androidx.compose.ui.graphics.Color
import io.element.android.compound.tokens.generated.SemanticColors

/** Applies only the validated Echo light palette; all other tokens are preserved. */
internal fun SemanticColors.withEchoBranding(): SemanticColors = if (isLight) {
    copy(
        bgActionPrimaryRest = Color(0xFF38306B),
        bgAccentRest = Color(0xFF4A0050),
        textActionAccent = Color(0xFF4A0050),
        textOnSolidPrimary = Color(0xFFFFFFFF),
        gradientActionStop1 = Color(0xFF4A0050),
        gradientActionStop2 = Color(0xFF4A0050),
        gradientActionStop3 = Color(0xFF4A0050),
        gradientActionStop4 = Color(0xFF4A0050),
        gradientSubtleStop1 = Color(0xFF4A0050).copy(alpha = 0.08f),
        gradientSubtleStop2 = Color(0xFF4A0050).copy(alpha = 0.06f),
        gradientSubtleStop3 = Color(0xFF4A0050).copy(alpha = 0.04f),
        gradientSubtleStop4 = Color(0xFF4A0050).copy(alpha = 0.02f),
        gradientSubtleStop5 = Color(0xFF4A0050).copy(alpha = 0.01f),
        gradientSubtleStop6 = Color.Transparent,
    )
} else {
    copy(
        gradientSubtleStop1 = Color.Transparent,
        gradientSubtleStop2 = Color.Transparent,
        gradientSubtleStop3 = Color.Transparent,
        gradientSubtleStop4 = Color.Transparent,
        gradientSubtleStop5 = Color.Transparent,
        gradientSubtleStop6 = Color.Transparent,
    )
}
