# AGENTS.md — Element X Android

## Priorité contractuelle Écho

Pour toute intervention Écho, lire en priorité le programme directeur
`/home/philippea/lefil-echo-pilotage/ECHO-PLAN-AMELIORATION-UX-UI-ANDROID.md`, version 1.0, section 17.
Il commande l’ordre des travaux, leur périmètre et leurs conditions de clôture. Toute modification doit être rattachée à une exigence identifiée de ce programme.
La maintenance évolutive est obligatoirement incrémentale ; aucune extension de périmètre n’est autorisée sans autorisation explicite.

## Contrat permanent — fabrication et livraison Android Écho

- Écho est maintenu par mises à jour incrémentales de la version publique fonctionnelle. Référence au 5 décembre 2026 : 1.0.1, commit `5b4527dcd39e83b9128c49c2d39d897ce133578a`. Actualiser cette référence uniquement après validation d'une nouvelle version publique.
- Réutiliser les composants, dépendances et workflows existants. Vérifier les déclarations réelles des symboles introduits (notamment CompoundIcons) et le différentiel avant fabrication.
- Fabrication, compilation Gradle, tests de fabrication, signature et distribution APK exclusivement via GitHub Actions et GitHub Releases, selon la procédure existante. Aucun SDK, Gradle, émulateur, compilation ou distribution APK sur le VPS.
- Utiliser le workflow existant Echo Android APK. Ne pas créer de chaîne parallèle ni modifier le circuit de publication sans autorisation explicite.
- Mise à jour de l'application installée : conserver applicationId `net.lefil.echo.debug`, certificat de signature, sessions et données ; versionCode strictement supérieur à la version publique de référence. Vérifier les métadonnées et le certificat des APK avant livraison. Ne jamais demander une désinstallation.
- Une validation technique préalable ne vaut pas compilation APK. Exiger la réussite de la fabrication complète, un APK ARM64 vérifié, son empreinte et un lien GitHub direct utilisable sur smartphone. Distinguer compatibilité technique et recette réelle sur appareil.
- Ne pas remplacer Latest avant recette fonctionnelle et validation de publication. Préserver la version publique opérationnelle et son circuit de téléchargement.
- Rapporter PASS/FAIL/BLOCKED par critère, avec commit, run, artefact et preuves. En cas d'échec, corriger la cause démontrée dans le périmètre autorisé ; aucune refonte ni intervention PC, Synapse, LDAP ou DNS.
- Ces règles sont impératives pour Codex et Claude Code (CLAUDE.md importe AGENTS.md). Toute contradiction avec une instruction générique de build local est résolue en faveur de ce contrat Écho.


> **Repo:** `element-hq/element-x-android` — Android Matrix client (Compose UI + `matrix-rust-sdk`).

---

## Strong Conventions

PRs must meet these rules.

### Code Style

- Style enforced by **Editor config** (`.editorconfig`).
- Set "Hard wrap at" to 160 chars in Android Studio.

### PII & Logging

- We use **Timber** for logging. Never use `android.util.Log`.
- **Never log secrets, passwords, keys, or user content** (e.g. message bodies).
- Matrix IDs (User IDs, Room IDs, Event IDs) are safe to log.

### Strings & Localisation

- Default localisation: `en` (en-GB strings), shared with Element X iOS via [Localazy](https://localazy.com/p/element).
- **Never edit `localazy.xml`** — it is auto-generated and overwritten.
- New English strings go in **`temporary.xml`**. The core team imports these to Localazy.
- **Key naming**:
  - Cross-screen verbs: `action_` (e.g., `action_copy`).
  - Common nouns/other: `common_` (e.g., `common_error`).
  - Accessibility: `a11y_`.
  - Screen-specific: `screen_<name>_<key>` (e.g., `screen_onboarding_welcome_title`).
  - Errors: `error_` prefix.
  - Platform-specific: `_ios` or `_android` suffix.
  - Placeholders: Use numbered form `%1$s`, `%2$d`.

### Previews

- Create previews for **all main states** of a Composable.
- Use `@PreviewsDayNight` for consistency.
- Use `PreviewParameterProvider` (e.g., `FooStatePreviewParam`) to provide states. Always add new states to existing providers at the end of the sequence.
- Wrap previews in `ElementPreview { ... }`.
- When writing tests, never try to record the screenshots, the CI will do it.

---

## Pull Request Guidelines

- Sentence-style titles (no conventional commits).
- Exactly one `pr-` label (see `.github/release.yml`).
- Title = changelog entry — descriptive, no "Fixes #…".
- Leave description template for the developer. Redirect them to the [contributing etiquette](CONTRIBUTING.md#etiquette).
- Screenshots/videos for visual changes.
- 500 additions max into production code. Test code can be larger — split large changes.
- Commits need a title and description; no tiny or massive commits.
- No history rewrites.
- When creating a pull request and if changes contain new or update(s) of the Composable Previews, add the label "Record-Screenshots" to the PR so that the CI will record the screenshots.

---

## Project Structure

### Build System

Common Gradle tasks:
- Build: `./gradlew assembleDebug`
- Unit Tests: `./gradlew test`
- Lint: `./gradlew lint`
- Format: `./gradlew ktlintFormat`
- Update Docs TOC: `./gradlew generateDocsToc`

### Gradle Modules

Features follow a 3-module structure:
- `features/foo/api`: Public interfaces and data classes.
- `features/foo/impl`: Internal implementation, Presenter, and View.
- `features/foo/test`: Test fakes and utilities.

---

## Architecture: Appyx + Molecule

We use [Appyx](https://bumble-tech.github.io/appyx/) for navigation and [Molecule](https://github.com/cashapp/molecule) for Presenters.

### Files Per Screen (`Foo`)

| File | Purpose |
| :--- | :--- |
| `FooNode.kt` | Appyx Node: Handles navigation and wires the Presenter to the View. |
| `FooPresenter.kt` | A `@Composable` function that produces `FooState` from `FooEvent`s. |
| `FooView.kt` | Stateless Composable rendering the UI from `FooState`. |
| `FooState.kt` | Data class representing the immutable UI state. |
| `FooEvent.kt` | Sealed interface for UI actions sent to the Presenter. |
| `FooStatePreviewParam.kt` | Provides sample states for Previews and Screenshot tests. |
| `FooPresenterTest.kt` | Unit tests for the Presenter logic using Turbine. |

---

## Dependency Injection (Metro)

- We use [Metro](https://zacsweers.github.io/metro/) for DI.
- Inject via constructor parameters using `@Inject`.
- Use `@AssistedInject` and `@AssistedFactory` for components requiring runtime arguments (like Navigators or IDs).
- Use `@ContributesBinding(AppScope::class)` for singleton-like services.
- Use `@ContributesNode(RoomScope::class)` for Appyx Nodes.

---

## Compound Design System

Always prefer Compound components and tokens from `libraries/compound/` module.

- **Colours**: `ElementTheme.colors.textPrimary`, `ElementTheme.colors.bgCanvasDefault`.
- **Typography**: `ElementTheme.typography.fontBodyMdRegular`.
- **Icons**: Use `CompoundIcons.IconName()` (e.g., `CompoundIcons.UserProfileSolid()`).

---

## The Rust SDK Layer

We wrap the `matrix-rust-sdk` to isolate the UI from the underlying SDK.
- Naming: SDK `Room` → `JoinedRoom` or `RoomInfo`.
- Type Mapping: Map Rust SDK types to Kotlin data classes in the `api` module to avoid leaking `MatrixRustSDK` into the UI.
- Always follow Kotlin naming conventions (e.g., `userId` instead of `userID`).
