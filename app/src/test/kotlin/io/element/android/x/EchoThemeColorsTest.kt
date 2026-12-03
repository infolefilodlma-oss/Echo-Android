package io.element.android.x

import androidx.compose.ui.graphics.Color
import com.google.common.truth.Truth.assertThat
import io.element.android.compound.theme.withEchoBranding
import io.element.android.compound.theme.withEchoConversationBranding
import io.element.android.compound.tokens.generated.compoundColorsLight
import io.element.android.compound.tokens.generated.TypographyTokens
import org.junit.Test

class EchoThemeColorsTest {
    @Test
    fun `general branding preserves the audited global palette`() {
        val result = compoundColorsLight.withEchoBranding()

        assertThat(result.bgActionPrimaryRest).isEqualTo(Color(0xFF38306B))
        assertThat(result.bgAccentRest).isEqualTo(Color(0xFF4A0050))
        assertThat(result.textActionAccent).isEqualTo(Color(0xFF4A0050))
        assertThat(result.textOnSolidPrimary).isEqualTo(Color.White)
    }

    @Test
    fun `light palette overrides only validated Echo roles`() {
        val result = compoundColorsLight.withEchoConversationBranding()

        assertThat(result.bgActionPrimaryRest).isEqualTo(Color(0xFF13016F))
        assertThat(result.bgCanvasDefault).isEqualTo(Color(0xFFFBF8FD))
        assertThat(result.bgCanvasDefaultLevel1).isEqualTo(Color.White)
        assertThat(result.bgSubtlePrimary).isEqualTo(Color(0xFFF3EFF8))
        assertThat(result.textOnSolidPrimary).isEqualTo(Color(0xFFFFFFFF))
        assertThat(result.gradientActionStop1).isEqualTo(Color(0xFF13016F))
        assertThat(result.gradientActionStop4).isEqualTo(Color(0xFF13016F))
        assertThat(result.gradientSubtleStop1).isEqualTo(Color(0xFFE9E3F3))
        assertThat(result.gradientSubtleStop3).isEqualTo(Color(0xFFFBF8FD))
        assertThat(result.bgCriticalPrimary).isEqualTo(compoundColorsLight.bgCriticalPrimary)
        assertThat(result.textCriticalPrimary).isEqualTo(compoundColorsLight.textCriticalPrimary)
        assertThat(result.borderFocused).isEqualTo(compoundColorsLight.borderFocused)
    }

    @Test
    fun `dark palette is preserved until a validated dark palette exists`() {
        val dark = compoundColorsLight.copy(isLight = false)

        val result = dark.withEchoConversationBranding()

        assertThat(result.gradientSubtleStop1).isEqualTo(Color.Transparent)
        assertThat(result.gradientSubtleStop6).isEqualTo(Color.Transparent)
        assertThat(result.gradientActionStop1).isEqualTo(Color(0xFF13016F))
        assertThat(result.bgActionPrimaryRest).isEqualTo(dark.bgActionPrimaryRest)
    }

    @Test
    fun `approved heading typography values remain scoped to headings`() {
        assertThat(TypographyTokens.fontHeadingXlRegular.fontSize.value).isEqualTo(30f)
        assertThat(TypographyTokens.fontHeadingXlRegular.lineHeight.value).isEqualTo(36f)
        assertThat(TypographyTokens.fontHeadingLgRegular.fontSize.value).isEqualTo(25f)
        assertThat(TypographyTokens.fontHeadingLgRegular.lineHeight.value).isEqualTo(30f)
        assertThat(TypographyTokens.fontHeadingMdRegular.fontSize.value).isEqualTo(20f)
        assertThat(TypographyTokens.fontHeadingMdRegular.lineHeight.value).isEqualTo(24f)
        assertThat(TypographyTokens.fontHeadingSmRegular.fontSize.value).isEqualTo(18f)
        assertThat(TypographyTokens.fontHeadingSmRegular.lineHeight.value).isEqualTo(22f)
        assertThat(TypographyTokens.fontBodyMdRegular.fontSize.value).isEqualTo(14f)
    }
}
