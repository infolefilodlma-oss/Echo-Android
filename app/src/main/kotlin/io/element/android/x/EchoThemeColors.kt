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
    )
} else {
    this
}
