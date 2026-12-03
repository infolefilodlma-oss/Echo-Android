package io.element.android.features.preferences.impl.advanced

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.AndroidComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runAndroidComposeUiTest
import io.element.android.features.preferences.impl.R
import io.element.android.tests.testutils.EnsureNeverCalled
import io.element.android.tests.testutils.ensureCalledOnce
import io.element.android.tests.testutils.robolectric.RobolectricTest
import org.junit.Test

@OptIn(ExperimentalTestApi::class)
class AdvancedSettingsViewTest : RobolectricTest() {
    @Test
    fun p05ReportProblemOnly() = runAndroidComposeUiTest {
        setView(canReportBug = true, canDeactivateAccount = false)
        onNodeWithText(activity!!.application.getString(R.string.echo_preferences_report_problem)).assertExists()
        onNodeWithText(activity!!.application.getString(R.string.echo_preferences_delete_account)).assertDoesNotExist()
    }

    @Test
    fun p05DeleteAccountOnly() = runAndroidComposeUiTest {
        setView(canReportBug = false, canDeactivateAccount = true)
        onNodeWithText(activity!!.application.getString(R.string.echo_preferences_report_problem)).assertDoesNotExist()
        onNodeWithText(activity!!.application.getString(R.string.echo_preferences_delete_account)).assertExists()
    }

    @Test
    fun p05BothAdvancedActions() = runAndroidComposeUiTest {
        setView(canReportBug = true, canDeactivateAccount = true)
        onNodeWithText(activity!!.application.getString(R.string.echo_preferences_report_problem)).assertExists()
        onNodeWithText(activity!!.application.getString(R.string.echo_preferences_delete_account)).assertExists()
    }

    @Test
    fun p06NoAdvancedActionStillHasOnePageTitle() = runAndroidComposeUiTest {
        setView(canReportBug = false, canDeactivateAccount = false)
        onNodeWithText(activity!!.application.getString(R.string.echo_preferences_advanced_settings)).assertExists()
        onNodeWithText(activity!!.application.getString(R.string.echo_preferences_report_problem)).assertDoesNotExist()
        onNodeWithText(activity!!.application.getString(R.string.echo_preferences_delete_account)).assertDoesNotExist()
    }

    @Test
    fun p08ReportProblemCallbackIsNative() = runAndroidComposeUiTest {
        ensureCalledOnce { callback ->
            setContent {
                AdvancedSettingsView(
                    canReportBug = true,
                    canDeactivateAccount = false,
                    onReportProblem = callback,
                    onDeactivateClick = EnsureNeverCalled(),
                    onBackClick = EnsureNeverCalled(),
                )
            }
            onNodeWithText(activity!!.application.getString(R.string.echo_preferences_report_problem)).performClick()
        }
    }

    @Test
    fun p08DeleteAccountCallbackIsNative() = runAndroidComposeUiTest {
        ensureCalledOnce { callback ->
            setContent {
                AdvancedSettingsView(
                    canReportBug = false,
                    canDeactivateAccount = true,
                    onReportProblem = EnsureNeverCalled(),
                    onDeactivateClick = callback,
                    onBackClick = EnsureNeverCalled(),
                )
            }
            onNodeWithText(activity!!.application.getString(R.string.echo_preferences_delete_account)).performClick()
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
