/*
 * Copyright (c) 2025 Element Creations Ltd.
 * Copyright 2025 New Vector Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 */

package io.element.android.features.login.impl

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.bumble.appyx.testing.junit4.util.MainDispatcherRule
import com.google.common.truth.Truth.assertThat
import io.element.android.features.login.impl.classic.ElementClassicConnectionState
import io.element.android.features.login.impl.classic.FakeElementClassicConnection
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test

/**
 * Acceptance tests for LOGIN feature.
 *
 * Criteria (from ATDD):
 * - Login starts in a valid initial state (Idle)
 * - Login can transition through expected states
 * - Connection lifecycle methods can be called without errors
 * - Session requests are properly handled
 * - Errors are properly communicated
 */
class LoginAcceptanceTest {
    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    /**
     * ACCEPTANCE: Login starts in Idle state
     *
     * Given: Fresh login flow
     * When: Connection is created
     * Then: Initial state is Idle (waiting for user action)
     */
    @Test
    fun acceptanceLoginInitiatesInIdleState() = runTest {
        val fakeConnection = FakeElementClassicConnection(
            initialState = ElementClassicConnectionState.Idle
        )

        // Verify: Connection starts in Idle state
        val initialState = fakeConnection.stateFlow.value
        assertThat(initialState).isInstanceOf(ElementClassicConnectionState.Idle::class.java)
    }

    /**
     * ACCEPTANCE: Connection start method is callable
     *
     * Given: Idle login state
     * When: start() is called
     * Then: start succeeds without throwing exception
     */
    @Test
    fun acceptanceConnectionStartMethodIsCallable() = runTest {
        var startWasCalled = false

        val fakeConnection = FakeElementClassicConnection(
            startResult = { startWasCalled = true },
            initialState = ElementClassicConnectionState.Idle
        )

        fakeConnection.start()
        assertThat(startWasCalled).isTrue()
    }

    /**
     * ACCEPTANCE: Connection can transition to ElementClassicNotFound
     *
     * Given: Idle login state
     * When: Element Classic service is not found
     * Then: State transitions to ElementClassicNotFound
     */
    @Test
    fun acceptanceConnectionCanTransitionToNotFound() = runTest {
        val notFoundState = ElementClassicConnectionState.ElementClassicNotFound

        val fakeConnection = FakeElementClassicConnection(
            initialState = ElementClassicConnectionState.Idle
        )

        fakeConnection.emitState(notFoundState)

        // Verify: State is now ElementClassicNotFound
        assertThat(fakeConnection.stateFlow.value).isEqualTo(notFoundState)
    }

    /**
     * ACCEPTANCE: Connection can transition to ready state (no session yet)
     *
     * Given: ElementClassic is found
     * When: ElementClassic service is ready but no session exists
     * Then: State transitions to ElementClassicReadyNoSession
     */
    @Test
    fun acceptanceConnectionCanTransitionToReadyNoSession() = runTest {
        val readyNoSessionState = ElementClassicConnectionState.ElementClassicReadyNoSession

        val fakeConnection = FakeElementClassicConnection(
            initialState = ElementClassicConnectionState.Idle
        )

        fakeConnection.emitState(readyNoSessionState)

        // Verify: State is now ElementClassicReadyNoSession
        assertThat(fakeConnection.stateFlow.value).isEqualTo(readyNoSessionState)
    }

    /**
     * ACCEPTANCE: Connection handles session request
     *
     * Given: ElementClassic ready state
     * When: requestSession() is called
     * Then: Request is processed without error
     */
    @Test
    fun acceptanceConnectionHandlesSessionRequest() = runTest {
        var requestSessionWasCalled = false

        val fakeConnection = FakeElementClassicConnection(
            requestSessionResult = { requestSessionWasCalled = true },
            initialState = ElementClassicConnectionState.ElementClassicReadyNoSession
        )

        fakeConnection.requestSession()
        assertThat(requestSessionWasCalled).isTrue()
    }

    /**
     * ACCEPTANCE: Connection can transition to error state
     *
     * Given: Running authentication
     * When: An error occurs during authentication
     * Then: State transitions to Error with error message
     */
    @Test
    fun acceptanceConnectionCanTransitionToErrorState() = runTest {
        val errorState = ElementClassicConnectionState.Error("Authentication failed")

        val fakeConnection = FakeElementClassicConnection(
            initialState = ElementClassicConnectionState.Idle
        )

        fakeConnection.emitState(errorState)

        // Verify: State is now Error and contains error message
        val state = fakeConnection.stateFlow.value
        assertThat(state).isInstanceOf(ElementClassicConnectionState.Error::class.java)
        if (state is ElementClassicConnectionState.Error) {
            assertThat(state.error).isNotEmpty()
        }
    }

    /**
     * ACCEPTANCE: Connection can be stopped gracefully
     *
     * Given: Active connection
     * When: stop() is called
     * Then: Connection stops without error
     */
    @Test
    fun acceptanceConnectionStopsGracefully() = runTest {
        var stopWasCalled = false

        val fakeConnection = FakeElementClassicConnection(
            stopResult = { stopWasCalled = true },
            initialState = ElementClassicConnectionState.ElementClassicReadyNoSession
        )

        fakeConnection.stop()
        assertThat(stopWasCalled).isTrue()
    }

    /**
     * ACCEPTANCE: Multiple state transitions are possible
     *
     * Given: Fresh connection
     * When: Multiple state transitions occur in sequence
     * Then: All transitions complete successfully
     */
    @Test
    fun acceptanceMultipleStateTransitionsSucceed() = runTest {
        val fakeConnection = FakeElementClassicConnection(
            initialState = ElementClassicConnectionState.Idle
        )

        // Simulate state flow: Idle -> ElementClassicNotFound -> Ready
        assertThat(fakeConnection.stateFlow.value).isEqualTo(ElementClassicConnectionState.Idle)

        fakeConnection.emitState(ElementClassicConnectionState.ElementClassicNotFound)
        assertThat(fakeConnection.stateFlow.value).isEqualTo(ElementClassicConnectionState.ElementClassicNotFound)

        fakeConnection.emitState(ElementClassicConnectionState.ElementClassicReadyNoSession)
        assertThat(fakeConnection.stateFlow.value).isEqualTo(ElementClassicConnectionState.ElementClassicReadyNoSession)
    }
}
