/*
 * Copyright (c) 2025 Element Creations Ltd.
 * Copyright 2023-2025 New Vector Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 */

package io.element.android.features.login.impl.screens.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.element.android.compound.theme.ElementTheme
import io.element.android.compound.tokens.generated.CompoundIcons
import io.element.android.features.login.impl.R
import io.element.android.features.login.impl.login.LoginModeEvent
import io.element.android.features.login.impl.login.LoginModeView
import io.element.android.libraries.architecture.AsyncData
import io.element.android.libraries.designsystem.atomic.atoms.ElementLogoAtom
import io.element.android.libraries.designsystem.atomic.atoms.ElementLogoAtomSize
import io.element.android.libraries.designsystem.atomic.molecules.ButtonColumnMolecule
import io.element.android.libraries.designsystem.atomic.pages.FlowStepPage
import io.element.android.libraries.designsystem.atomic.pages.OnBoardingPage
import io.element.android.libraries.designsystem.components.BigIcon
import io.element.android.libraries.designsystem.preview.ElementPreview
import io.element.android.libraries.designsystem.preview.PreviewsDayNight
import io.element.android.libraries.designsystem.theme.components.Button
import io.element.android.libraries.designsystem.theme.components.ButtonSize
import io.element.android.libraries.designsystem.theme.components.Icon
import io.element.android.libraries.designsystem.theme.components.IconButton
import io.element.android.libraries.designsystem.theme.components.IconSource
import io.element.android.libraries.designsystem.theme.components.OutlinedButton
import io.element.android.libraries.designsystem.theme.components.Text
import io.element.android.libraries.designsystem.theme.components.TextButton
import io.element.android.libraries.matrix.api.auth.OAuthDetails
import io.element.android.libraries.permissions.api.localnetwork.LocalNetworkPermissionDialogView
import io.element.android.libraries.testtags.TestTags
import io.element.android.libraries.testtags.testTag
import io.element.android.libraries.ui.strings.CommonStrings

/**
 * Ref: https://www.figma.com/design/pDlJZGBsri47FNTXMnEdXB/Compound-Android-Templates?node-id=41-6503
 */
@Composable
fun OnBoardingView(
    state: OnBoardingState,
    onBackClick: () -> Unit,
    onDeveloperSettingsClick: () -> Unit,
    onSignInWithQrCode: () -> Unit,
    onSignIn: (mustChooseAccountProvider: Boolean) -> Unit,
    onCreateAccount: () -> Unit,
    onOAuthDetails: (OAuthDetails) -> Unit,
    onNeedLoginPassword: () -> Unit,
    onLearnMoreClick: () -> Unit,
    onReportProblem: () -> Unit,
    onOpenSupport: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val loginView = @Composable {
        LoginModeView(
            loginMode = state.loginModeState.loginMode,
            onClearError = {
                state.eventSink(OnBoardingEvent.ClearError)
            },
            onLearnMoreClick = onLearnMoreClick,
            onOAuthDetails = onOAuthDetails,
            onNeedLoginPassword = onNeedLoginPassword,
        )
        LocalNetworkPermissionDialogView(
            dialog = state.loginModeState.localNetworkPermissionDialog,
            onSubmit = {
                state.loginModeState.eventSink(LoginModeEvent.RequestLocalNetworkPermission)
            },
            onDismiss = {
                state.loginModeState.eventSink(LoginModeEvent.DismissLocalNetworkPermission)
            }
        )
    }
    val initialButtons = @Composable {
        OnBoardingButtons(
            state = state,
            onSignInWithQrCode = onSignInWithQrCode,
            onSignIn = onSignIn,
            onCreateAccount = onCreateAccount,
            onReportProblem = onReportProblem,
            onOpenSupport = onOpenSupport,
            buttonSize = ButtonSize.LargeLowPadding,
            showAboutLink = true,
        )
    }
    val buttons = @Composable {
        OnBoardingButtons(
            state = state,
            onSignInWithQrCode = onSignInWithQrCode,
            onSignIn = onSignIn,
            onCreateAccount = onCreateAccount,
            onReportProblem = onReportProblem,
            onOpenSupport = onOpenSupport,
            buttonSize = ButtonSize.Large,
            showAboutLink = false,
        )
    }

    if (state.isAddingAccount) {
        AddOtherAccountScaffold(
            modifier = modifier,
            loginView = loginView,
            buttons = buttons,
            onBackClick = onBackClick,
        )
    } else {
        AddFirstAccountScaffold(
            modifier = modifier,
            state = state,
            loginView = loginView,
            buttons = initialButtons,
            onBackClick = onBackClick,
        )
    }
}

@Composable
private fun AddFirstAccountScaffold(
    state: OnBoardingState,
    loginView: @Composable () -> Unit,
    buttons: @Composable () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OnBoardingPage(
        modifier = modifier,
        renderBackground = true,
        content = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    EchoWelcomeContent(
                        onBoardingLogoResId = state.onBoardingLogoResId,
                        buttons = buttons,
                    )
                    if (state.showBackButton) {
                        // Add icon button to "navigate back"
                        IconButton(
                            onClick = onBackClick,
                            modifier = Modifier.align(Alignment.TopEnd),
                        ) {
                            Icon(
                                imageVector = CompoundIcons.Close(),
                                contentDescription = stringResource(CommonStrings.action_cancel),
                            )
                        }
                    }
                }
                loginView()
            }
        },
    )
}

/**
 * Ref: https://www.figma.com/design/kEAcfun9iSpszeUDvdKZ6b/ER-351--Multi-account-in-EX?node-id=147-34607
 */
@Composable
private fun AddOtherAccountScaffold(
    loginView: @Composable () -> Unit,
    buttons: @Composable () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    FlowStepPage(
        modifier = modifier,
        title = stringResource(R.string.screen_onboarding_add_account_title),
        subTitle = stringResource(R.string.screen_onboarding_add_account_subtitle),
        iconStyle = BigIcon.Style.Default(CompoundIcons.Plus()),
        buttons = { buttons() },
        content = loginView,
        onBackClick = onBackClick,
    )
}

@Composable
private fun OnBoardingContent(state: OnBoardingState) {
    Box(
        modifier = Modifier.fillMaxSize(),
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = BiasAlignment(
                horizontalBias = 0f,
                verticalBias = -0.4f
            )
        ) {
            ElementLogoAtom(
                size = ElementLogoAtomSize.Large,
                modifier = Modifier.padding(top = ElementLogoAtomSize.Large.shadowRadius / 2)
            )
        }
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = BiasAlignment(
                horizontalBias = 0f,
                verticalBias = 0.6f
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalAlignment = CenterHorizontally,
            ) {
                Text(
                    text = stringResource(id = R.string.screen_onboarding_welcome_title),
                    color = ElementTheme.colors.textPrimary,
                    style = ElementTheme.typography.fontHeadingLgBold.copy(fontSize = 24.sp),
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(id = R.string.screen_onboarding_welcome_message, state.productionApplicationName),
                    color = ElementTheme.colors.textPrimary,
                    style = ElementTheme.typography.fontBodyLgRegular,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Composable
private fun OnBoardingLogo(
    onBoardingLogoResId: Int,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(id = onBoardingLogoResId),
            contentDescription = null,
            modifier = Modifier.size(130.dp),
        )
    }
}

@Composable
private fun EchoWelcomeContent(
    onBoardingLogoResId: Int?,
    buttons: @Composable () -> Unit,
) {
    Card(
        modifier = Modifier
            .widthIn(max = 420.dp)
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        shape = RoundedCornerShape(24.dp),
    ) {
        Column(
            modifier = Modifier.padding(start = 24.dp, top = 24.dp, end = 24.dp, bottom = 32.dp),
            horizontalAlignment = CenterHorizontally,
        ) {
            if (onBoardingLogoResId != null) {
                Image(
                    painter = painterResource(onBoardingLogoResId),
                    contentDescription = null,
                    modifier = Modifier.size(130.dp),
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.echo_welcome_title),
                color = ElementTheme.colors.textPrimary,
                textAlign = TextAlign.Center,
                style = ElementTheme.typography.fontHeadingSmMedium,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.echo_welcome_subtitle),
                color = ElementTheme.colors.textSecondary,
                textAlign = TextAlign.Center,
                style = ElementTheme.typography.fontBodyMdRegular,
            )
            Spacer(modifier = Modifier.height(20.dp))
            buttons()
        }
    }
}

@Composable
private fun OnBoardingButtons(
    state: OnBoardingState,
    onSignInWithQrCode: () -> Unit,
    onSignIn: (mustChooseAccountProvider: Boolean) -> Unit,
    onCreateAccount: () -> Unit,
    onReportProblem: () -> Unit,
    onOpenSupport: () -> Unit,
    buttonSize: ButtonSize,
    showAboutLink: Boolean,
) {
    val uriHandler = LocalUriHandler.current
    val isLoading by remember(state.loginModeState.loginMode) {
        derivedStateOf {
            state.loginModeState.loginMode is AsyncData.Loading
        }
    }

    ButtonColumnMolecule {
        val isFirstWelcome = showAboutLink
        if (isFirstWelcome) {
            val defaultAccountProvider = state.defaultAccountProvider
            if (defaultAccountProvider == null) {
                Button(
                    text = stringResource(id = R.string.echo_sign_in),
                    onClick = { onSignIn(state.mustChooseAccountProvider) },
                    size = buttonSize,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag(TestTags.onBoardingSignIn)
                )
            } else {
                Button(
                    text = stringResource(id = R.string.echo_sign_in),
                    showProgress = isLoading,
                    onClick = { state.eventSink(OnBoardingEvent.OnSignIn(defaultAccountProvider)) },
                    size = buttonSize,
                    enabled = state.submitEnabled || isLoading,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            if (state.canCreateAccount) {
                OutlinedButton(
                    text = stringResource(id = R.string.screen_onboarding_sign_up),
                    onClick = onCreateAccount,
                    size = buttonSize,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            if (state.canLoginWithQrCode) {
                androidx.compose.material3.TextButton(
                    onClick = onSignInWithQrCode,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp),
                ) {
                    Text(
                        text = stringResource(id = R.string.echo_sign_in_with_qr_code),
                        textAlign = TextAlign.Center,
                    )
                }
            }
        } else {
            // Keep the established add-account presentation unchanged.
            val signInButtonStringRes = if (state.canLoginWithQrCode || state.canCreateAccount) {
                R.string.screen_onboarding_sign_in_manually
            } else {
                CommonStrings.action_continue
            }
            if (state.canLoginWithQrCode) {
                Button(
                    text = stringResource(id = R.string.screen_onboarding_sign_in_with_qr_code),
                    leadingIcon = IconSource.Vector(CompoundIcons.QrCode()),
                    onClick = onSignInWithQrCode,
                    size = buttonSize,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            val defaultAccountProvider = state.defaultAccountProvider
            if (defaultAccountProvider == null) {
                Button(
                    text = stringResource(id = signInButtonStringRes),
                    onClick = { onSignIn(state.mustChooseAccountProvider) },
                    size = buttonSize,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag(TestTags.onBoardingSignIn)
                )
            } else {
                Button(
                    text = stringResource(id = R.string.echo_sign_in),
                    showProgress = isLoading,
                    onClick = { state.eventSink(OnBoardingEvent.OnSignIn(defaultAccountProvider)) },
                    size = buttonSize,
                    enabled = state.submitEnabled || isLoading,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            if (state.canCreateAccount) {
                TextButton(
                    text = stringResource(id = R.string.screen_onboarding_sign_up),
                    onClick = onCreateAccount,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
        if (showAboutLink) {
            TextButton(
                text = stringResource(id = R.string.echo_information_about_echo),
                onClick = { uriHandler.openUri("https://echo.le-fil.net/accueil/") },
                modifier = Modifier.fillMaxWidth(),
            )
            TextButton(
                text = stringResource(id = R.string.echo_support_le_fil),
                onClick = onOpenSupport,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        if (state.isAddingAccount.not()) {
            if (state.canReportBug) {
                // Add a report problem text button. Use a Text since we need a special theme here.
                Text(
                    modifier = Modifier
                        .clickable(onClick = onReportProblem)
                        .padding(16.dp),
                    text = stringResource(id = CommonStrings.common_report_a_problem),
                    style = ElementTheme.typography.fontBodyMdRegular.copy(fontSize = 14.sp),
                    color = ElementTheme.colors.textSecondary,
                )
            } else {
                Text(
                    modifier = Modifier
                        .clickable(role = Role.Button) {
                            state.eventSink(OnBoardingEvent.OnVersionClick)
                        }
                        .padding(16.dp),
                    text = stringResource(id = R.string.screen_onboarding_app_version, state.version),
                    style = ElementTheme.typography.fontBodySmRegular.copy(fontSize = 13.sp),
                    color = ElementTheme.colors.textSecondary,
                )
            }
        }
    }
}

@PreviewsDayNight
@Composable
internal fun OnBoardingViewPreview(
    @PreviewParameter(OnBoardingStatePreviewParam::class) state: OnBoardingState
) = ElementPreview {
    OnBoardingView(
        state = state,
        onBackClick = {},
        onDeveloperSettingsClick = {},
        onSignInWithQrCode = {},
        onSignIn = {},
        onCreateAccount = {},
        onReportProblem = {},
        onOAuthDetails = {},
        onNeedLoginPassword = {},
        onLearnMoreClick = {},
        onOpenSupport = {},
    )
}
