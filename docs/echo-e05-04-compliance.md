# Écho Android — référentiel de conformité E05.04

Ce référentiel est dérivé des acquis présents dans `/home/philippea/lefil-echo-pilotage/` et des fichiers du dépôt Android. Il distingue les contrôles statiques démontrés des validations qui nécessitent une exécution réelle de l'application.

| Exigence | Source contractuelle | Implémentation Android actuelle | Différentiel / correctif | Test associé |
|---|---|---|---|---|
| Identifiant Écho | `config.json.visual-work`, configuration Web active | `BuildTimeConfig.APPLICATION_ID = net.lefil.echo` | Aucun | Contrôle CI exact |
| Nom Écho | `config.json.visual-work` (`brand: Echo`) et acquis E03 | `APPLICATION_NAME`, noms de production et bureau, ressource de variante | Le suffixe `dbg` a été supprimé | Contrôle CI exact |
| Logo Écho | `echo-visual-reference.sha256` et `/var/www/element/img/logo-fil-echo-round-transparent.png` | Ressources du module `appicon/element` dérivées de l'original ; fond Echo ajouté | Correctif réalisé, empreinte source conservée | Contrôle CI SHA-256 et présence des mipmaps |
| Lien mobile Écho | Configuration Android existante | `ELEMENT_MOBILE_LINK_PATH = /echo/` | Aucun | Contrôle CI exact |
| Homeserver / connexion | `config.json.visual-work` (`https://talk.le-fil.net`) | `MatrixConfiguration.ECHO_HOMESERVER_URL`, consommé par `AccountProviderDataSource` comme fournisseur par défaut | Correctif réalisé ; compatibilité serveur à valider réellement | Contrôle CI exact puis connexion sur émulateur |
| Accueil, logo et arrière-plan | `config.json` active, `VALIDATIONS_ECHO.md`, logo référencé | `onboarding_logo.png` et `onboarding_bg.webp` issus des ressources Web ; textes français « Bienvenue » et « Contrôlez vos conversations. » | Correctif réalisé ; anciens PNG exclus pour éviter un doublon de ressource | Contrôles CI d'empreinte, d'absence de coexistence et capture émulateur |
| Couleurs Écho | `custom-logo.css` et `home-styles.css` actifs | `EchoThemeColors.kt` surcharge ciblée via `SemanticColors.copy()` et injection dans `MainActivity` | `#38306B` pour l'action principale, `#4A0050` pour l'accent ; thème sombre et autres tokens conservés | Tests unitaires, garde statique et capture visuelle |
| Typographie et CSS Web | `custom-logo.css.welcome-mobile-final.work` | Aucun équivalent Android démontré dans les fichiers actuels | Écart non corrigé dans cette intervention | Capture Android requise |
| Traductions et simplifications Web | surcharge `custom_translations_url` et rapports E03 | Aucune équivalence Android complète démontrée | Écart à documenter, sans suppression silencieuse | Revue écran par écran requise |
| Sécurité et chiffrement | rapports E04 et mécanismes Matrix existants | Mécanismes natifs Element X conservés | Fonctionnement réel non déduit d'une compilation | Recette avec deux comptes requise |

## Garde de publication

La compilation et les contrôles statiques ne suffisent pas à déclarer l'APK conforme. La publication comme version conforme exige en plus les captures et la recette fonctionnelle Android, notamment connexion au homeserver Écho, échanges chiffrés et vérification des parcours. Toute ligne non démontrée reste bloquante.

La recette émulateur est exécutée sur le runner GitHub Ubuntu via `ReactiveCircus/android-emulator-runner`. Elle capture uniquement l'écran réellement rendu par l'application ; l'absence d'une capture ou l'échec du démarrage bloque le job.

Références graphiques contrôlées : logo `cc9050be4eebceb80b7c52818b9dbff7b5ef69ab20d40d148f40413aec59dba2` ; arrière-plan WordPress référencé par la configuration active, SHA-256 `8414dee494e4d5ba5a2e139713ae73af9a0eaa90c5eb8675271932f9e156966e`.
