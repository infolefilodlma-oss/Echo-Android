package io.element.android.features.preferences.impl.advanced

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.bumble.appyx.core.modality.BuildContext
import com.bumble.appyx.core.node.Node
import com.bumble.appyx.core.plugin.Plugin
import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedInject
import io.element.android.annotations.ContributesNode
import io.element.android.libraries.architecture.NodeInputs
import io.element.android.libraries.architecture.callback
import io.element.android.libraries.architecture.inputs
import io.element.android.libraries.di.SessionScope

@ContributesNode(SessionScope::class)
@AssistedInject
class AdvancedSettingsNode(
    @Assisted buildContext: BuildContext,
    @Assisted plugins: List<Plugin>,
) : Node(buildContext = buildContext, plugins = plugins) {
    interface Callback : Plugin {
        fun onReportProblem()
        fun onDeactivateClick()
        fun onDone()
    }

    data class Inputs(
        val canReportBug: Boolean,
        val canDeactivateAccount: Boolean,
    ) : NodeInputs

    private val inputs = inputs<Inputs>()
    private val callback: Callback = callback()

    @Composable
    override fun View(modifier: Modifier) {
        AdvancedSettingsView(
            canReportBug = inputs.canReportBug,
            canDeactivateAccount = inputs.canDeactivateAccount,
            onReportProblem = callback::onReportProblem,
            onDeactivateClick = callback::onDeactivateClick,
            onBackClick = callback::onDone,
            modifier = modifier,
        )
    }
}
