/*
 * Copyright (c) 2025 Element Creations Ltd.
 * Copyright 2025 New Vector Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 */

package io.element.android.features.startchat.impl.root

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.provider.ContactsContract
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.bumble.appyx.core.lifecycle.subscribe
import com.bumble.appyx.core.modality.BuildContext
import com.bumble.appyx.core.node.Node
import com.bumble.appyx.core.plugin.Plugin
import com.bumble.appyx.core.plugin.plugins
import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedInject
import im.vector.app.features.analytics.plan.MobileScreen
import io.element.android.annotations.ContributesNode
import io.element.android.features.startchat.impl.StartChatNavigator
import io.element.android.features.startchat.impl.R
import io.element.android.libraries.androidutils.system.toast
import io.element.android.libraries.deeplink.api.usecase.InviteFriendsUseCase
import io.element.android.libraries.di.SessionScope
import io.element.android.libraries.matrix.api.core.toRoomIdOrAlias
import io.element.android.services.analytics.api.AnalyticsService

@ContributesNode(SessionScope::class)
@AssistedInject
class StartChatNode(
    @Assisted buildContext: BuildContext,
    @Assisted plugins: List<Plugin>,
    @Assisted private val contactsOnly: Boolean = false,
    private val presenter: StartChatPresenter,
    private val analyticsService: AnalyticsService,
    private val inviteFriendsUseCase: InviteFriendsUseCase,
) : Node(buildContext, plugins = plugins) {
    private companion object {
        const val ECHO_ACCESS_URL = "https://echo.le-fil.net"
    }
    private val navigator = plugins<StartChatNavigator>().first()

    init {
        lifecycle.subscribe(
            onResume = { analyticsService.screen(MobileScreen(screenName = MobileScreen.ScreenName.StartChat)) }
        )
    }

    @Composable
    override fun View(modifier: Modifier) {
        val state = presenter.present()
        val activity = requireNotNull(LocalActivity.current)
        val contactPicker = rememberLauncherForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                result.data?.data?.let { emailUri ->
                    try {
                        activity.contentResolver.query(
                            emailUri,
                            arrayOf(ContactsContract.CommonDataKinds.Email.ADDRESS),
                            null,
                            null,
                            null,
                        )?.use { cursor ->
                            if (cursor.moveToFirst()) {
                                val email = cursor.getString(0)
                                if (email.isNullOrBlank()) {
                                    activity.toast(R.string.screen_start_chat_error_contact_unreadable)
                                } else {
                                    openInvitationEmail(activity, email)
                                }
                            } else {
                                activity.toast(R.string.screen_start_chat_error_contact_unreadable)
                            }
                        }
                    } catch (_: SecurityException) {
                        activity.toast(R.string.screen_start_chat_error_contact_unreadable)
                    }
                }
            }
        }
        StartChatView(
            state = state,
            modifier = modifier,
            onCloseClick = this::navigateUp,
            onNewRoomClick = navigator::onCreateNewRoom,
            onOpenDM = {
                navigator.onRoomCreated(roomIdOrAlias = it.toRoomIdOrAlias(), serverNames = emptyList())
            },
            onInviteFriendsClick = { inviteFriendsUseCase.execute(activity) },
            onJoinByAddressClick = navigator::onShowJoinRoomByAddress,
            onMyContactsClick = {
                try {
                    contactPicker.launch(
                        Intent(
                            Intent.ACTION_PICK,
                            ContactsContract.CommonDataKinds.Email.CONTENT_URI,
                        )
                    )
                } catch (_: ActivityNotFoundException) {
                    activity.toast(io.element.android.libraries.androidutils.R.string.error_no_compatible_app_found)
                }
            },
            onInviteByEmailClick = { openInvitationEmail(activity, null) },
            onRoomDirectorySearchClick = navigator::onOpenRoomDirectory,
            contactsOnly = contactsOnly,
        )
    }

    private fun openInvitationEmail(activity: Activity, email: String?) {
        val mailto = email?.let { Uri.fromParts("mailto", it, null) } ?: Uri.parse("mailto:")
        val intent = Intent(Intent.ACTION_SENDTO, mailto).apply {
            putExtra(Intent.EXTRA_SUBJECT, activity.getString(R.string.screen_start_chat_invitation_subject))
            putExtra(
                Intent.EXTRA_TEXT,
                activity.getString(R.string.screen_start_chat_invitation_body, ECHO_ACCESS_URL),
            )
        }
        try {
            activity.startActivity(Intent.createChooser(intent, null))
        } catch (_: ActivityNotFoundException) {
            activity.toast(io.element.android.libraries.androidutils.R.string.error_no_compatible_app_found)
        }
    }
}
