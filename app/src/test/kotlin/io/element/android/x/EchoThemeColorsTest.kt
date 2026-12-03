package io.element.android.x

import androidx.compose.ui.graphics.Color
import com.google.common.truth.Truth.assertThat
import io.element.android.compound.tokens.generated.compoundColorsLight
import org.junit.Test

class EchoThemeColorsTest {
    @Test
    fun `light palette overrides only validated Echo roles`() {
        val result = compoundColorsLight.withEchoBranding()

        assertThat(result.bgActionPrimaryRest).isEqualTo(Color(0xFF4A0050))
        assertThat(result.bgAccentRest).isEqualTo(Color(0xFF4A0050))
        assertThat(result.textActionAccent).isEqualTo(Color(0xFF4A0050))
        assertThat(result.textOnSolidPrimary).isEqualTo(Color(0xFFFFFFFF))
        assertThat(result.bgCriticalPrimary).isEqualTo(compoundColorsLight.bgCriticalPrimary)
        assertThat(result.textCriticalPrimary).isEqualTo(compoundColorsLight.textCriticalPrimary)
        assertThat(result.borderFocused).isEqualTo(compoundColorsLight.borderFocused)
    }

    @Test
    fun `dark palette is preserved until a validated dark palette exists`() {
        val dark = compoundColorsLight.copy(isLight = false)

        assertThat(dark.withEchoBranding()).isEqualTo(dark)
    }
}
