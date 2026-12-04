package io.element.android.features.preferences.impl.advanced

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.AndroidComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.v2.runAndroidComposeUiTest
import io.element.android.features.preferences.impl.R
import io.element.android.tests.testutils.EnsureNeverCalled
import io.element.android.tests.testutils.assertNoNodeWithText
import io.element.android.tests.testutils.assertNodeWithTextIsDisplayed
import io.element.android.tests.testutils.clickOn
import io.element.android.tests.testutils.ensureCalledOnce
import io.element.android.tests.testutils.robolectric.RobolectricTest
import org.junit.Test

@OptIn(ExperimentalTestApi::class)
class AdvancedSettingsViewTest : RobolectricTest() {
    @Test
    fun p05ReportProblemOnly() = runAndroidComposeUiTest {
        setView(canReportBug = true, canDeactivateAccount = false)
        assertNodeWithTextIsDisplayed(R.string.echo_preferences_report_problem)
        assertNoNodeWithText(R.string.echo_preferences_delete_account)
    }

    @Test
    fun p05DeleteAccountOnly() = runAndroidComposeUiTest {
        setView(canReportBug = false, canDeactivateAccount = true)
        assertNoNodeWithText(R.string.echo_preferences_report_problem)
        assertNodeWithTextIsDisplayed(R.string.echo_preferences_delete_account)
    }

    @Test
    fun p05BothAdvancedActions() = runAndroidComposeUiTest {
        setView(canReportBug = true, canDeactivateAccount = true)
        assertNodeWithTextIsDisplayed(R.string.echo_preferences_report_problem)
        assertNodeWithTextIsDisplayed(R.string.echo_preferences_delete_account)
    }

    @Test
    fun p06NoAdvancedActionStillHasOnePageTitle() = runAndroidComposeUiTest {
        setView(canReportBug = false, canDeactivateAccount = false)
        assertNodeWithTextIsDisplayed(R.string.echo_preferences_advanced_settings)
        assertNoNodeWithText(R.string.echo_preferences_report_problem)
        assertNoNodeWithText(R.string.echo_preferences_delete_account)
    }

    @Test
    fun p08ReportProblemCallbackIsNative() = runAndroidComposeUiTest {
        ensureCalledOnce { callback: () -> Unit ->
            setContent {
                AdvancedSettingsView(
                    canReportBug = true,
                    canDeactivateAccount = false,
                    onReportProblem = callback,
                    onDeactivateClick = EnsureNeverCalled(),
                    onBackClick = EnsureNeverCalled(),
                )
            }
            clickOn(R.string.echo_preferences_report_problem)
        }
    }

    @Test
    fun p08DeleteAccountCallbackIsNative() = runAndroidComposeUiTest {
        ensureCalledOnce { callback: () -> Unit ->
            setContent {
                AdvancedSettingsView(
                    canReportBug = false,
                    canDeactivateAccount = true,
                    onReportProblem = EnsureNeverCalled(),
                    onDeactivateClick = callback,
                    onBackClick = EnsureNeverCalled(),
                )
            }
            clickOn(R.string.echo_preferences_delete_account)
        }
    }

    private fun AndroidComposeUiTest<ComponentActivity>.setView(
        canReportBug: Boolean = false,
        canDeactivateAccount: Boolean = false,
    ) {
        setContent {
            AdvancedSettingsView(
                canReportBug = canReportBug,
                canDeactivateAccount = canDeactivateAccount,
                onReportProblem = EnsureNeverCalled(),
                onDeactivateClick = EnsureNeverCalled(),
                onBackClick = EnsureNeverCalled(),
            )
        }
    }
}
