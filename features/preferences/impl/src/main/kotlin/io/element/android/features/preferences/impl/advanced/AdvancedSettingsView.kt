package io.element.android.features.preferences.impl.advanced

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.element.android.compound.tokens.generated.CompoundIcons
import io.element.android.features.preferences.impl.R
import io.element.android.libraries.designsystem.components.list.ListItemContent
import io.element.android.libraries.designsystem.components.preferences.PreferenceCategory
import io.element.android.libraries.designsystem.components.preferences.PreferencePage
import io.element.android.libraries.designsystem.theme.components.IconSource
import io.element.android.libraries.designsystem.theme.components.ListItem
import io.element.android.libraries.designsystem.theme.components.ListItemStyle
import io.element.android.libraries.designsystem.theme.components.Text
import io.element.android.libraries.ui.strings.CommonStrings

@Composable
fun AdvancedSettingsView(
    canReportBug: Boolean,
    canDeactivateAccount: Boolean,
    onReportProblem: () -> Unit,
    onDeactivateClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PreferencePage(
        modifier = modifier,
        title = stringResource(R.string.echo_preferences_advanced_settings),
        onBackClick = onBackClick,
    ) {
        PreferenceCategory(title = stringResource(R.string.echo_preferences_advanced_settings)) {
            if (canReportBug) {
                ListItem(
                    content = { Text(stringResource(CommonStrings.common_report_a_problem)) },
                    leadingContent = ListItemContent.Icon(IconSource.Vector(CompoundIcons.ChatProblem())),
                    onClick = onReportProblem,
                )
            }
            if (canDeactivateAccount) {
                ListItem(
                    content = { Text(stringResource(CommonStrings.action_delete_account)) },
                    leadingContent = ListItemContent.Icon(IconSource.Vector(CompoundIcons.Delete())),
                    style = ListItemStyle.Destructive,
                    onClick = onDeactivateClick,
                )
            }
        }
    }
}
