#!/bin/sh

#
# Copyright (c) 2025 Element Creations Ltd.
# Copyright 2024 New Vector Ltd.
#
# SPDX-License-Identifier: AGPL-3.0-only.
# Please see LICENSE in the repository root for full details.
#

# Maestro test script adapted for Écho on talk.le-fil.net
# This script installs the Écho APK and runs the Maestro acceptance test suite

echo "=== Écho Maestro Acceptance Tests ==="
echo "Server: ${MAESTRO_HOMESERVER_URL:-https://talk.le-fil.net}"
echo "User: ${MAESTRO_USERNAME:-echo-recette}"
echo "App ID: ${MAESTRO_APP_ID}"

# Disable Chrome onboarding flow to avoid interference
echo "Disabling Chrome onboarding flow..."
adb shell am set-debug-app --persistent com.android.chrome
adb shell 'echo "chrome --disable-fre --no-default-browser-check --no-first-run" > /data/local/tmp/chrome-command-line'
adb shell am start -n com.android.chrome/com.google.android.apps.chrome.Main

# Install the APK
echo "Installing Echo APK: $1"
adb install -r "$1"
if [ $? -ne 0 ]; then
    echo "ERROR: Failed to install APK"
    exit 1
fi

# Prepare test directories
echo "Preparing test directories..."
mkdir -p ~/.maestro/tests
adb push .github/workflows/scripts/maestro/local-recording.sh /data/local/tmp/
adb shell "chmod +x /data/local/tmp/local-recording.sh"

# Start logging and screen recording
echo "Starting screen recording and logging..."
adb logcat 'org.matrix.rust.sdk:D *:S' > ~/.maestro/tests/logcat.txt &
adb shell "/data/local/tmp/local-recording.sh & echo \$! > /data/local/tmp/screenrecord_pid.txt" &

# Run the Maestro test suite
echo "Running Maestro tests..."
set +e
~/.maestro/bin/maestro test .maestro/allTests.yaml
TEST_STATUS=$?
echo "Maestro test run completed with status: $TEST_STATUS"

# Stop the screen recording
echo "Stopping screen recording..."
SCRIPT_PID=$(adb shell "cat /data/local/tmp/screenrecord_pid.txt")
adb shell "kill -2 $SCRIPT_PID"

# Wait for screen recording process to exit
SCREENRECORD_PID=$(adb shell ps | grep screenrecord | awk '{print $2}')
while [ ! -z "$SCREENRECORD_PID" ]; do
  echo "Waiting for screen recording ($SCREENRECORD_PID) to finish..."
  adb shell "kill -2 $SCREENRECORD_PID"
  sleep 1
  SCREENRECORD_PID=$(adb shell ps | grep screenrecord | awk '{print $2}')
done

# Pull test artifacts
echo "Pulling test artifacts..."
adb pull /data/local/tmp/recordings/ ~/.maestro/tests/ 2>/dev/null || true

# Report results
if [ $TEST_STATUS -eq 0 ]; then
    echo "=== ✅ Maestro Tests PASSED ==="
else
    echo "=== ❌ Maestro Tests FAILED ==="
fi

exit $TEST_STATUS
