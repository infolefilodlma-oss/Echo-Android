#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/../.." && pwd -P)"
cd -- "$ROOT"

fail() { printf 'ÉCHO compliance check failed: %s\n' "$1" >&2; exit 1; }

grep -Fq 'const val APPLICATION_ID = "net.lefil.echo"' plugins/src/main/kotlin/config/BuildTimeConfig.kt || fail 'application id'
grep -Fq 'const val APPLICATION_NAME = "Écho"' plugins/src/main/kotlin/config/BuildTimeConfig.kt || fail 'build-time name'
grep -Fq 'const val ELEMENT_MOBILE_LINK_PATH: String = "/echo/"' plugins/src/main/kotlin/config/BuildTimeConfig.kt || fail 'mobile link path'
grep -Fq 'const val ECHO_HOMESERVER_URL: String = "https://talk.le-fil.net"' appconfig/src/main/kotlin/io/element/android/appconfig/MatrixConfiguration.kt || fail 'Echo homeserver'
grep -Fq 'const val PRODUCTION_APPLICATION_NAME: String = "Écho"' appconfig/src/main/kotlin/io/element/android/appconfig/ApplicationConfig.kt || fail 'production name'
grep -Fq 'const val DESKTOP_APPLICATION_NAME: String = "Écho"' appconfig/src/main/kotlin/io/element/android/appconfig/ApplicationConfig.kt || fail 'desktop name'
grep -Fq 'resValue("string", "app_name", baseAppName)' app/build.gradle.kts || fail 'debug app name'
if grep -Fq 'baseAppName dbg' app/build.gradle.kts; then fail 'debug suffix remains'; fi
grep -Fq 'const val CAN_CREATE_ACCOUNT = true' appconfig/src/main/kotlin/io/element/android/appconfig/OnBoardingConfig.kt || fail 'account creation setting'
grep -Fq 'screen_onboarding_welcome_title">"Votre messagerie Écho"' features/login/impl/src/main/res/values-fr/translations.xml || fail 'French onboarding title'
grep -Fq 'echo_welcome_title">"Votre messagerie Écho"' features/login/impl/src/main/res/values-fr/translations.xml || fail 'French rendered Echo welcome title'
grep -Fq 'screen_onboarding_welcome_message">"Contrôlez vos conversations."' features/login/impl/src/main/res/values-fr/translations.xml || fail 'French onboarding message'
echo_colors='libraries/compound/src/main/kotlin/io/element/android/compound/theme/EchoThemeColors.kt'
grep -Fq 'bgActionPrimaryRest = Color(0xFF38306B)' "$echo_colors" || fail 'Echo primary action color'
grep -Fq 'bgAccentRest = Color(0xFF4A0050)' "$echo_colors" || fail 'Echo accent color'
grep -Fq 'textActionAccent = Color(0xFF4A0050)' "$echo_colors" || fail 'Echo accent text color'
grep -Fq 'textOnSolidPrimary = Color(0xFFFFFFFF)' "$echo_colors" || fail 'Echo solid text color'
grep -Fq 'if (isLight)' "$echo_colors" || fail 'Echo light/dark branching'
grep -Fq 'bgActionPrimaryRest = Color(0xFF13016F)' "$echo_colors" || fail 'Echo conversation action color'
grep -Fq 'bgCanvasDefault = Color(0xFFFBF8FD)' "$echo_colors" || fail 'Echo conversation lavender canvas'
grep -Fq 'bgSubtlePrimary = Color(0xFFF3EFF8)' "$echo_colors" || fail 'Echo conversation secondary surface'
grep -Fq 'gradientSubtleStop1 = Color(0xFFE9E3F3)' "$echo_colors" || fail 'Echo conversation decorative gradient'
grep -Fq 'fun SemanticColors.withEchoConversationBranding()' "$echo_colors" || fail 'Echo conversation scope'
grep -Fq 'echoSendButtonBackground = Color(0xFF13016F)' "$echo_colors" || fail 'Echo send button background'
grep -Fq 'echoSendButtonIcon = Color(0xFFFFFFFF)' "$echo_colors" || fail 'Echo send button icon'
send_button='libraries/textcomposer/impl/src/main/kotlin/io/element/android/libraries/textcomposer/components/SendButtonIcon.kt'
grep -Fq 'echoSendButtonBackground' "$send_button" || fail 'Echo send button background integration'
grep -Fq 'echoSendButtonIcon' "$send_button" || fail 'Echo send button icon integration'
if grep -Fq 'bgAccentRest' "$send_button"; then fail 'send button uses global accent'; fi
grep -Fq 'withEchoConversationBranding' features/home/impl/src/main/kotlin/io/element/android/features/home/impl/HomeFlowNode.kt || fail 'Echo conversation branding integration'
grep -Fq 'compoundLight = colors.light.withEchoBranding()' app/src/main/kotlin/io/element/android/x/MainActivity.kt || fail 'Echo light colors not injected'
grep -Fq 'compoundDark = colors.dark.withEchoBranding()' app/src/main/kotlin/io/element/android/x/MainActivity.kt || fail 'Echo dark colors not injected'
test "$(sha256sum features/login/impl/src/main/res/drawable-nodpi/onboarding_logo.png | cut -d' ' -f1)" = '5b9814842b2b3425f45a032b1cf057d9318cc1d8084c4addee13fed49d6bc17f' || fail 'Echo official logo checksum'
test "$(sha256sum libraries/designsystem/src/main/res/drawable/onboarding_bg.webp | cut -d' ' -f1)" = '8414dee494e4d5ba5a2e139713ae73af9a0eaa90c5eb8675271932f9e156966e' || fail 'Echo official background checksum'
grep -Fq 'screen_onboarding_welcome_title">"Votre messagerie Écho"' features/login/impl/src/main/res/values-fr/translations.xml || fail 'Echo welcome title'
grep -Fq 'echo_welcome_title">"Votre messagerie Écho"' features/login/impl/src/main/res/values-fr/translations.xml || fail 'Echo rendered welcome title'
grep -Fq 'echo_welcome_subtitle">"Échangez librement en toute confidentialité"' features/login/impl/src/main/res/values-fr/translations.xml || fail 'Echo rendered welcome subtitle'
grep -Fq 'echo_sign_in_with_qr_code">"Connexion par QR code"' features/login/impl/src/main/res/values-fr/translations.xml || fail 'Echo QR label'
grep -Fq 'onOpenAdvancedSettings = onOpenAdvancedSettings' features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/root/PreferencesRootView.kt || fail 'Echo advanced settings wiring'
grep -Fq 'echo_preferences_information' features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/root/PreferencesRootView.kt || fail 'Echo information section'
grep -Fq 'echo_support_le_fil' features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/root/PreferencesRootView.kt || fail 'Echo preferences support link'
grep -Fq 'echo_preferences_my_account' features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/account/PreferencesAccountView.kt || fail 'Echo account section'
grep -Fq 'echo_preferences_app_settings' features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/root/PreferencesRootView.kt || fail 'Echo app settings section'
if grep -Fq 'PreferenceCategory(title = stringResource(R.string.echo_preferences_advanced_settings))' features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/advanced/AdvancedSettingsView.kt; then fail 'advanced title duplicated'; fi
grep -Fq 'echo_support_le_fil' features/login/impl/src/main/kotlin/io/element/android/features/login/impl/screens/onboarding/OnBoardingView.kt || fail 'Echo onboarding support link'
grep -Fq 'https://le-fil.net/soutenir.html' features/login/impl/src/main/kotlin/io/element/android/features/login/impl/screens/onboarding/OnBoardingNode.kt || fail 'Echo onboarding support URL'
grep -Fq 'echo_action_sign_out' features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/account/PreferencesAccountView.kt || fail 'Echo sign out resource'
grep -Fq 'NavTarget.AdvancedSettings' features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/PreferencesFlowNode.kt || fail 'Echo advanced settings navigation'
grep -Fq 'echo_information_infomaniak' features/login/impl/src/main/res/values-fr/translations.xml || fail 'Echo information entries'

logo='appicon/element/src/main/res/drawable-nodpi/ic_launcher_background_echo.png'
[ -f "$logo" ] || fail 'Echo logo missing'
[ "$(sha256sum -- "$logo" | awk '{print $1}')" = 'cc9050be4eebceb80b7c52818b9dbff7b5ef69ab20d40d148f40413aec59dba2' ] || fail 'Echo logo checksum'
[ -f features/login/impl/src/main/res/drawable-nodpi/onboarding_logo.png ] || fail 'onboarding logo missing'
[ "$(sha256sum -- features/login/impl/src/main/res/drawable-nodpi/onboarding_logo.png | awk '{print $1}')" = '5b9814842b2b3425f45a032b1cf057d9318cc1d8084c4addee13fed49d6bc17f' ] || fail 'onboarding logo checksum'
[ "$(sha256sum -- libraries/designsystem/src/main/res/drawable/onboarding_bg.webp | awk '{print $1}')" = '8414dee494e4d5ba5a2e139713ae73af9a0eaa90c5eb8675271932f9e156966e' ] || fail 'onboarding background checksum'
[ "$(sha256sum -- libraries/designsystem/src/main/res/drawable-night/onboarding_bg.webp | awk '{print $1}')" = '8414dee494e4d5ba5a2e139713ae73af9a0eaa90c5eb8675271932f9e156966e' ] || fail 'night onboarding background checksum'
[ ! -e libraries/designsystem/src/main/res/drawable/onboarding_bg.png ] || fail 'day PNG/WebP onboarding background coexist'
[ ! -e libraries/designsystem/src/main/res/drawable-night/onboarding_bg.png ] || fail 'night PNG/WebP onboarding background coexist'

for variant in debug release nightly; do
  grep -Fq '@drawable/ic_launcher_background_echo' "appicon/element/src/$variant/res/drawable/ic_launcher_background.xml" || fail "launcher background $variant"
done
for density in mdpi hdpi xhdpi xxhdpi xxxhdpi; do
  for asset in ic_launcher.webp ic_launcher_round.webp ic_launcher_foreground.webp ic_launcher_monochrome.webp; do
    [ -f "appicon/element/src/main/res/mipmap-$density/$asset" ] || fail "missing $density/$asset"
  done
done
[ -f appicon/element/src/main/ic_launcher-playstore.png ] || fail 'play store icon missing'
printf '%s\n' 'ÉCHO compliance static checks: PASS'
