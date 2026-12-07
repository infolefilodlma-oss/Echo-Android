# Écho — E09.03bis — RTM contractuelle UXA-01 à UXA-16

Base contrôlée : `c0eb1655418f651678dc50d5b8d1b58b9e567ed3`  
Branche : `e08-integration-consolidated`  
Méthode : traçabilité bidirectionnelle entre exigences, code rendu, tests et preuves. Aucun test Gradle, émulateur ou test smartphone n'est déclaré exécuté dans ce lot.

## Règles de preuve

`INTÉGRÉ` signifie que la réalisation est démontrée statiquement dans le chemin de rendu ou d'exécution concerné. `TEST À EXÉCUTER` signifie que le code est présent mais qu'une preuve d'exécution manque. `NON CONFORME` signifie qu'un écart contractuel reste à corriger. `ARBITRAGE REQUIS` est réservé à une décision de conception réellement absente. `REPORT AUTORISÉ` ne concerne que les reports déjà décidés.

| ID / obligations élémentaires | Référence et résultat attendu | Fichier / symbole effectivement utilisé | Réalisation et preuve | ATDD restant | Statut |
|---|---|---|---|---|---|
| UXA-01.a accueil ; UXA-01.b ordre connexion/inscription/QR ; UXA-01.c liens d'information | E08-B, E09.02bis : titre « Votre messagerie Écho », logo/fond inchangés, connexion pleine, inscription bordée, QR secondaire, À propos, Soutenir, version | `features/login/impl/.../OnBoardingView.kt` — `EchoWelcomeContent`, `OnBoardingButtons` | Chemin premier accueil distinct de l'ajout de compte ; `echo_sign_in` est utilisé pour les deux branches du fournisseur ; QR est `TextButton` sans ellipsis, min. 48 dp. Tests `OnboardingViewTest` A01–A08, commit courant | Rendu réel aux largeurs 320/360/390/600 dp, 100/130/200 %, trois thèmes ; style et lisibilité visuels | TEST À EXÉCUTER |
| UXA-02.a XL/LG/MD/SM ; UXA-02.b graisses ; UXA-02.c corps inchangé | E08-A : 30/36, 25/30, 20/24, 18/22 sp ; SemiBold/Medium ciblés | Tokens Compound / `ElementTheme` ; validations E08 antérieures | Valeurs arrêtées et préservées ; aucun token modifié dans ce lot | Prévisualisations et contrôle 200 % | TEST À EXÉCUTER |
| UXA-03.a palette ; UXA-03.b sémantique sécurité/erreur ; UXA-03.c bulles ; UXA-03.d thèmes | E05/E08-A : palette native Écho, contrastes, clair/sombre/noir | `EchoThemeColors.kt`, `withEchoBranding`, `withEchoConversationBranding`, bulles natives | Palette et couleurs fonctionnelles préservées ; aucune nouvelle couleur ajoutée | Contraste effectif et rendu visuel | TEST À EXÉCUTER |
| UXA-04.a hauteur -10 % ; UXA-04.b élévation 4 dp ; UXA-04.c zones 48 dp ; UXA-04.d destinations | E08-E : barre native allégée sans changement de navigation | `HomeView.kt` — `HomeBottomBar`; `HorizontalFloatingToolbar.kt` | Réduction et ombre validées dans les lots précédents ; aucune modification ici | Mesure sur les quatre largeurs, thèmes et texte agrandi | TEST À EXÉCUTER |
| UXA-05.a intitulé Guide Écho ; UXA-05.b URL ; UXA-05.c absence avant publication | E08-F : ne pas activer une page inexistante | Dossier E08-F ; aucun lien Guide activé | Report explicitement autorisé jusqu'à publication LWS | Vérifier publication puis intégrer accueil avant/après connexion | REPORT AUTORISÉ |
| UXA-06.a URL exacte et accueil avant connexion ; UXA-06.b paramètres, section Informations | E08-F : deux emplacements exclusivement, `https://le-fil.net/soutenir.html`, Custom Tab et retour natif | `OnBoardingNode.kt`, `PreferencesRootNode.kt` — `openUrlInChromeCustomTab` | Les deux intégrations existantes sont conservées ; aucun accès dans le menu des conversations | Tester les deux clics, URL et retour vers Écho ; aucun test réseau exécuté ici | TEST À EXÉCUTER |
| UXA-07.a titre ; UXA-07.b explication | E08-B : « Vérifiez votre identité » et explication validée | ressources `ftue`/`verifysession` — `screen_identity_confirmation_title` et texte associé | Textes contractuels présents dans les ressources effectivement utilisées | Vérifier le rendu des deux textes | INTÉGRÉ |
| UXA-07.c autre appareil ; UXA-07.d clé de récupération ; UXA-07.e avertissements | E08-B : actions et conséquences conservées, sans modification cryptographique | écrans natifs de vérification/récupération | Mécanismes et avertissements conservés ; preuve d'exécution absente | Vérifier les trois parcours sans action destructive | TEST À EXÉCUTER |
| UXA-08.a profil ; UXA-08.b paramètres et écrans avancés | E08-C : organisation et séparation des actions | `PreferencesRootView.kt`, `PreferencesAccountView.kt`, `AdvancedSettingsView.kt` | Sections, navigation et séparation déconnexion/suppression présentes dans le code rendu | Recette visuelle et navigation | TEST À EXÉCUTER |
| UXA-08.c groupes/pièces jointes/vocaux/appels ; UXA-08.d erreurs/états vides/légal | E06/E07 et décisions E08 | écrans natifs concernés | Préservation native constatée statiquement, satisfaction fonctionnelle non démontrée | Recette fonctionnelle ciblée | TEST À EXÉCUTER |
| UXA-09.a contraste ; UXA-09.b 48 dp ; UXA-09.c 200 % ; UXA-09.d ordre TalkBack | UXA-03/E08-A | composants Compound/Compose natifs ; tests onboarding et préférences | Contraintes statiques préparées ; aucune capture, TalkBack ou mesure runtime exécutée | Exécuter la matrice accessibilité | TEST À EXÉCUTER |
| UXA-10.a recherche annuaire ; UXA-10.b Mes contacts ; UXA-10.c invitation directe ; UXA-10.d partage volontaire | E08-D : Matrix `user_directory/search`, ACTION_PICK/Contact Picker, `mailto`/InviteFriendsUseCase | `StartChatNode.kt`, `StartChatView.kt`, `MatrixClient.searchUsers`, `DefaultInvitePeoplePresenter`, `InviteFriendsUseCase` | Trois entrées et mécanismes natifs présents dans le chemin de rendu ; aucune synchronisation massive ni identité modifiée | Tester les trois parcours et le partage volontaire | INTÉGRÉ |
| UXA-10.e erreurs, annulation et adresse publique | E08-D : gestion native sans transfert massif | `StartChatNode.kt`, présentateurs de contacts/invitation | Code de raccord présent ; preuve runtime et vérification de l'adresse publique absentes | Tester absence de sélecteur, annulation, erreur de lecture et adresse | TEST À EXÉCUTER |
| UXA-11.a section Mon compte ; UXA-11.b déconnexion ; UXA-11.c avancé ; UXA-11.d suppression ; UXA-11.e réglages conditionnels | E09.02bis : ordre exact, suppression hors page principale, protections natives | `PreferencesRootView.kt`, `PreferencesAccountView.kt`, `AdvancedSettingsView.kt`, `PreferencesRootNode.kt` | `onSignOutClick`/`startSignOutFlow`, `AdvancedSettingsNode`, `startAccountDeactivationFlow`, quatre combinaisons testées statiquement dans `AdvancedSettingsViewTest` | Exécuter rendu, navigation/backstack et callbacks sans déconnexion/suppression réelle | TEST À EXÉCUTER |
| UXA-12.a correspondance démontrée ; UXA-12.b aucune migration | E08-D/UXA-12 | aucun code d'identité ajouté | Aucun compte, LDAP, SSO ou identité modifié ; aucune correspondance nouvelle fabriquée | Contrôle lecture seule séparé avec preuves agrégées | REPORT AUTORISÉ |
| UXA-13.a fournisseur talk.le-fil.net ; UXA-13.b aucun choix de serveur | E08-B, Tchap #105 et configuration Écho | `OnBoardingPresenter`, `ECHO_HOMESERVER_URL`, mécanisme de restriction fournisseur | Configuration et restriction présentes ; preuve runtime absente | Vérifier absence du choix de serveur dans le parcours Écho | INTÉGRÉ |
| UXA-13.c QR ; UXA-13.d inscription/récupération/erreurs | E08-B : chemins natifs préservés | `OnBoardingView`, `LoginFlowNode` | Callbacks et chemins conservés statiquement | Exécuter les parcours sans modifier compte/session | TEST À EXÉCUTER |
| UXA-14.a titre ; UXA-14.b logo ; UXA-14.c mentions techniques | E08-B : « Connexion à Écho », logo officiel, mentions inutiles masquées | login resources, `LoginFlowNode`, `OnBoardingView` | Ressources et composants ciblés conformes statiquement | Vérifier l'écran effectivement rendu | INTÉGRÉ |
| UXA-14.d session, récupération et protections | E08-B : mécanismes natifs inchangés | `LoginFlowNode`, parcours de récupération | Aucun mécanisme de session modifié ; preuve fonctionnelle absente | Tester connexion/récupération et erreurs | TEST À EXÉCUTER |
| UXA-15.a fournisseur facultatif désactivé ; UXA-15.b consentement absent ; UXA-15.c préférence antérieure inopérante | E08-C.02 : `ECHO_PUBLIC_BUILD` | `DefaultAnalyticsService.kt`, configuration publique, workflow | Désactivation publique et protections existantes préservées ; aucun fournisseur Matrix/notification modifié | Exécuter test public Debug et installation avec préférence antérieure | TEST À EXÉCUTER |
| UXA-16.a / T01 classification typée exacte | E09.04 : quatre types Matrix exclusivement | `TimelineItemContentStateFactory.kt:toGroupableStateEvent` | Test T01 avec quatre variantes et un état sécurité | JUnit XML T01 | TEST À EXÉCUTER |
| UXA-16.b / T02 singleton repliable | E09.04 : `GroupedEvents` singleton consultable | `TimelineItemGrouper.kt:addGroup`, `TimelineItemGroupedEventsRow.kt` | Test T02 vérifie le groupe singleton ; rendu Compose encore à contrôler | JUnit XML T02 + contrôle UI | TEST À EXÉCUTER |
| UXA-16.c / T03 consécutifs ; T04 séparation message | E09.04 : catégories homogènes, séparation par message | `TimelineItemGrouper.kt:group` | Tests T03/T04 avec identifiants distincts | JUnit XML T03/T04 | TEST À EXÉCUTER |
| UXA-16.d / T05 permissions et sécurité ; T06 arrivées/départs | E08-E : événements non ciblés natifs et visibles | `Groupability.kt:canBeGrouped`, `TimelineItemGrouper.kt` | Tests T05/T06 ; `Groupability.kt` restauré au comportement natif | JUnit XML T05/T06 | TEST À EXÉCUTER |
| UXA-16.e / T07 dépliage/repliage ; T11 recomposition/défilement | E09.04 : contenu, ordre et état conservés | `TimelineItemGroupedEventsRow.kt:isExpanded` et état du grouper | Tests T07/T11 couvrent modèle/identité ; contrôle Compose/rendu requis séparément | JUnit XML et rendu Compose | TEST À EXÉCUTER |
| UXA-16.f / T08 pagination ; T09 inconnus/erreurs | E09.04 : identifiants stables, aucune perte/duplication, fallback natif | `TimelineItemGrouper.kt:getOrPutGroupId`, `TimelineItemContentStateFactory.kt` | Tests T08/T09 avec catégories nulles et IDs distincts | JUnit XML T08/T09 | TEST À EXÉCUTER |
| UXA-16.g / T10 messages, bulles, appels, pièces jointes | E09.04 : aucune régression hors événements ciblés | `TimelineItemRow.kt`, `MessageEventBubble.kt`, `Groupability.kt` | Test T10 vérifie le passage natif des messages ; rendu conversationnel non exécuté | JUnit XML T10 + recette UI | TEST À EXÉCUTER |
| UXA-16.h / T12 accessibilité | E09.04 : contrôle de repli accessible | `TimelineItemGroupedEventsRow.kt` — contrôle d'expansion | Aucun test instrumenté/TalkBack disponible dans ce lot ; ne pas déclarer réussi | Recette smartphone avec TalkBack, 100–200 % ; contrôle externe explicitement requis | TEST À EXÉCUTER |

## Corrections réalisées dans E09.03bis

- `OnBoardingView.kt` : la ressource `echo_sign_in` est rendue dans les deux branches du premier accueil ; la présentation de l'ajout de compte conserve son ancien chemin et son ancien libellé.
- `OnboardingViewTest.kt` : A08 vérifie `echo_sign_in`; A02–A05 vérifient l'ordre vertical effectif via les positions sémantiques, et non la seule présence.
- Les accès « Soutenir Le Fil » restent limités à `OnBoardingNode.kt` avant connexion et `PreferencesRootNode.kt` après connexion, dans Informations. Aucun accès n'est ajouté au menu des conversations.
- UXA-07, UXA-08, UXA-10, UXA-13 et UXA-14 sont décomposées : une réalisation statique intégrée n'est pas transformée en succès de recette ; les obligations sans preuve d'exécution restent `TEST À EXÉCUTER`.
- UXA-16 reçoit désormais une adaptation native ciblée ; ses tests T01–T12 restent distingués entre préparés et exécutés.

## E09.04 — réalisation UXA-16

Le type `OtherState` est conservé jusqu'à `TimelineItemContentStateFactory`, où seules les quatre variantes contractuelles produisent `GroupableStateEvent`. Les autres `StateContent` restent sans catégorie. `TimelineItemGrouper` sépare les catégories ciblées des groupes ordinaires et clôture le groupe sur changement de catégorie. Le registre machine-readable `tools/echo/contract-obligations.json` et le verrou `tools/echo/verify-contract-lock.py` exigent une preuve JUnit réelle pour T01–T11 ; T12 reste explicitement externe et non déclaré réussi. Les tests de modèle ne remplacent pas la recette Compose/smartphone du repliage et de l'accessibilité.

## Contrôles de ce lot

### E09.10.01 — Firebase Android (préparation CI)

Le workflow `echo-android-apk.yml` vérifie désormais, uniquement sur le runner GitHub, la présence du secret `FIREBASE_ECHO_GOOGLE_SERVICES_JSON_BASE64`, puis décode le document dans un fichier temporaire non suivi. L’`applicationId` effectif de `gplayDebug` est `net.lefil.echo.debug`; `tools/echo/generate-firebase-resources.py` sélectionne exactement ce client, refuse un document absent, le projet `vector-alpha` ou le Sender ID `912726360885`, et génère uniquement les valeurs présentes et nécessaires pour `humhub-lefil` / `914666467884`. Les ressources main/debug/nightly/release sont remplacées temporairement afin d’éviter une surcharge résiduelle. Le document secret n'est ni affiché ni enregistré dans Git. Les tests CLI associés sont exécutés localement ; la correspondance avec le secret réel et la compilation restent à prouver par un run CI unique. Les notifications ne sont pas déclarées fonctionnelles sans preuve de réception en arrière-plan, application fermée et écran verrouillé.

À exécuter avant commit : `bash tools/echo/verify-compliance.sh`, validation XML par Python `ElementTree`, vérification YAML du workflow, contrôle des imports/symboles/appelants et `git diff --check`. Aucun Gradle, émulateur, test Compose/Robolectric, test réseau, capture, test TalkBack ou recette smartphone n'est déclaré exécuté.

## E09.10.02 — Livraison de recette Android

Le protocole maître contrôlé est v2.3, blob `6efe6b2b52aa112a82d897ffae52c2739af9aea6`. Le workflow d'inspection ne reconstruit pas l'application : il réutilise exclusivement le run `47770119812` et l'artefact `16039331207` du commit candidat `8bce8c0282ac4ef010c98952d8c6a07317b09b0f`.

Le run final `47783902584` est PASS. `apksigner` retourne 0 pour les deux APK ; les certificats SHA-256 sont identiques (`b0b051dc565c812fe17f6f3e945b4d79047123ab0da61286769eb2949197130e`). Le package et le versionCode contrôlés sont `net.lefil.echo.debug` et `202611022`. L'APK exact a été publié en préversion `e09.10.02-firebase-20261207`, sans remplacer `Latest` ni modifier les anciennes releases.

Empreinte SHA-256 de l'APK publié et téléchargé : `fa19b5002ba88d46008e403b90c679996902a8f60a307b5385b9ff88a6b24151`. L'URL publique vérifiée sans authentification, après redirections HTTP 200, est : `https://github.com/infolefilodlma-oss/Echo-Android/releases/download/e09.10.02-firebase-20261207/Echo.apk`.

La publication et l'intégrité sont PASS. La réception effective des notifications en arrière-plan, application fermée normalement et écran verrouillé reste TEST À EXÉCUTER ; les notifications ne sont donc pas déclarées fonctionnelles.

## Rollback

Sauvegarde ciblée hors arborescence applicative : `/home/philippea/echo-e09-02ter-backup-ba7cedce1a`. Le rollback applicatif consiste à revenir au commit parent de ce lot, sans toucher aux comptes, sessions, données, clés, serveurs ou configurations externes.

## E09 — reprise consolidée du 7 décembre

La branche dédiée `e09/contacts-native` conserve `ec7180617b`, qui retire la route Contacts personnalisée. Le commit `155427e596` supprime ensuite les références résiduelles `contactsOnly`, `navigateToContacts`, `onContactsClick` et `onMyContactsClick`, ainsi que le test et les chaînes de cette action. La recherche native Matrix `UserListView` est conservée.

La PR n°7 a déclenché les contrôles CI existants. Les contrôles shell, documentation, patterns interdits et zizmor sont PASS. `Runs unit tests` et `Validate` sont NON VÉRIFIÉS : le checkout Git LFS échoue avant les tests sur des objets absents du serveur (`404`, run `47793166284` et `47793166491`). Aucun test interrompu n'est déclaré réussi.

### Révision du protocole et incident Git LFS — run 47793166491

Le protocole maître v2.4 a été contrôlé depuis le commit `eaf70ff7709538b72e991d0f08218b3dcf757e24`, blob `af54b8abaa52b9b57900cebc70f7264a4d1731a1`, puis synchronisé sur le VPS. La copie `/etc/lefil/PROTOCOLE-MODIFICATIONS.md` est `root:root`, mode `0644`, SHA-256 `b2aed0f007f255032e7dd25ddbc4fc6fd37f654e1cc3d8873901e5edcb3a8022`. La copie précédente v2.2 est sauvegardée sous `/etc/lefil/PROTOCOLE-MODIFICATIONS.md.bak-20261207-v22`.

Le journal complet du job `146540231587` a été extrait sans relancer le run. Il signale `4 194` objets SHA-256 uniques absents du stockage LFS GitHub, correspondant à `4 577` pointeurs/fichiers de la branche. La correspondance exhaustive hash/taille/chemin a été générée dans `/tmp/echo-e09-missing-lfs-map.tsv`; la liste exhaustive des hashes est dans `/tmp/echo-e09-missing-lfs-47793166491.txt`.

Le dépôt local ne contient aucun cache LFS (`.git/lfs` vide) et l'outil `git-lfs` n'est pas installé dans l'environnement d'intervention. Un sondage authentifié de l'endpoint LFS GitHub retourne HTTP 200 mais une erreur 404 par objet pour les objets testés ; aucun objet n'a donc été restauré ni poussé. Les pointeurs Git, l'historique, la branche `e09/contacts-native`, la PR n°7 et les ressources n'ont pas été modifiés.

Le clone amont Element X a été inspecté à la référence `8ef70888aeb5ca8eb94071ee3ce29490e4c494d7`. `4 505` chemins manquants existent dans son arbre, mais aucune restauration n'est autorisée sans obtenir puis vérifier le contenu binaire exact (taille et SHA-256) ; la seule présence du chemin ne démontre pas l'équivalence du contenu LFS. La restauration et la relance des contrôles CI restent donc `NON VÉRIFIÉES`/bloquées. Aucun remplacement inventé, désactivation LFS, contournement CI ou build n'a été effectué.

E09.09 reste techniquement présent : les créations DM et salons passent `isEncryped = false`/`isEncrypted = false` par défaut, tandis que les salons chiffrés existants et les mécanismes de clés ne sont pas effacés. La recette PC/Android, la réception de notifications sur appareil réel et l'anomalie de salons doublés restent NON VÉRIFIÉES. Aucune suppression, purge, réinitialisation de session ou nouvelle fabrication n'a été effectuée.

### E09.09 — consolidation serveur et API Matrix

Le VPS charge Synapse depuis `/etc/matrix-synapse/homeserver.yaml` et `/etc/matrix-synapse/conf.d/*.yaml`. Le drop-in `/etc/matrix-synapse/conf.d/e2ee_default_off.yaml` contient désormais `encryption_enabled_by_default_for_room_type: "off"` et `extra_well_known_client_content` avec `io.element.e2ee.default: false`. La sauvegarde est `/etc/matrix-synapse/conf.d/e2ee_default_off.yaml.backup-20261207-e09-09`. Synapse a été redémarré et reste `active`.

La réponse `.well-known` est effectivement servie par Nginx via `/etc/nginx/conf.d/talk.le-fil.net.d/synapse.conf.inc`, sauvegardé sous `/etc/nginx/conf.d/talk.le-fil.net.d/synapse.conf.inc.backup-20261207-e09-09`. Après `nginx -t` PASS et rechargement, la réponse conserve les propriétés existantes et expose `io.element.e2ee: {"default": false}` ; l'ancienne clé `im.vector.riot.e2ee` est absente.

Tests API réalisés avec deux comptes de recette existants, sans consigner de secret :

- groupe privé non chiffré créé : PASS ; `m.room.encryption` absent (HTTP 404) ;
- échange A→B et B→A : PASS ; deux messages retrouvés via l'API `/messages` ;
- salon dédié de chiffrement volontaire : PASS ; état absent avant activation (HTTP 404), puis événement `m.room.encryption` volontaire avec `m.megolm.v1.aes-sha2`, confirmé par lecture API.

Ces preuves sont des tests API, pas une recette d'interface PC/Android. La recette réelle des applications, des redémarrages et de la conservation d'affichage reste à exécuter séparément. Aucun salon, message, compte ou clé existant n'a été supprimé et aucun APK n'a été fabriqué.

### E09.11 — diagnostic des salons en double

Le même compte de recette a été interrogé par `/_matrix/client/v3/sync?timeout=0` après les tests E09.09 : 7 salons joints, 0 invitation, 0 doublon de `room_id`. L'API Matrix ne démontre donc pas deux entrées distinctes pour un même salon ; aucune suppression, fusion ou purge n'est justifiée.

La source Android est `features/home/impl/datasource/RoomListDataSource.kt`. Elle consomme `RoomListService.createRoomList(Source.All)`, associe les éléments par `roomId` via `MutableListDiffCache`, détecte les répétitions et émet `distinctBy { it.roomId }` en cas de doublon. Les tests ciblés existants couvrent la répétition d'un même `room_id` et l'interleaving changement de date/synchronisation : `RoomListDataSourceTest` lignes 115 et 150. La cause d'une éventuelle duplication visuelle PC/Android n'est pas démontrée par l'API ni par le code inspecté ; aucune modification fonctionnelle n'est appliquée dans ce lot.

Résultat : cohérence API `PASS`; garde-fou et tests source `PASS` (preuve statique); reproduction interface Android et comparaison visuelle PC/Android `NON VÉRIFIÉES`. Une recette appareil est requise avant toute correction supplémentaire afin de distinguer un même `room_id` répété de deux salons légitimes portant le même nom.

### E09.05 / E09.08 — accès Contacts natif et noms

La décision du programme au commit `dade2e7d026aeb9f3d348af0f801768de0dbc7fe` confirme l'accès Contacts natif, sans réintroduire l'ancien module personnalisé. Android possède déjà le parcours `StartChatNode` → `StartChatPresenter` → `UserListView` → `UserRepository`/`/_matrix/client/v3/user_directory/search`; les lignes de résultat utilisent `MatrixUserRow`, qui conserve le nom Matrix et l'identifiant technique pour distinguer les homonymes. `DefaultStartDMAction` conserve la création DM sans chiffrement imposé.

Le bouton d'accès permanent existant qui ouvrait ce parcours est désormais libellé `Contacts` dans `HomeView.kt`, sans changement de callback, de stockage ou de navigation. La recherche native Web Element reste inchangée et ses mécanismes d'annuaire/recherche natifs sont conservés. Aucun carnet parallèle ni module Contacts personnalisé n'a été ajouté.

Le contrôle de présence du libellé et le diff source sont PASS. Le test Gradle ciblé `:features:home:impl:testDebugUnitTest` a été lancé, mais aucun rapport exploitable n'a été produit par l'environnement local : résultat `NON VÉRIFIÉ`. Aucun APK intermédiaire n'a été fabriqué. La recherche par nom, la sélection et la recette PC/Android réelle restent à valider sur interfaces.

La PR Tchap #103 consultée remplace le test de build par `showMatrixId`; Écho reprend ce mécanisme avec `FeatureFlags.ShowMatrixId`, désactivé par défaut, propagé au room list et à sa recherche. Les suggestions affichent le nom enregistré ; `RoomDetailsView` conserve l'identifiant uniquement en recours lorsque le nom est absent. Les identifiants restent internes aux objets Matrix et callbacks. La source Tchap Web consultée confirme `searchUserDirectory` et la protection contre les résultats obsolètes ; la source Web Écho n'est pas présente dans ce checkout et aucun artefact généré n'a été modifié.

Preuves après correction : `git diff --check` PASS ; périmètre code limité aux surfaces noms/Contacts ; aucun changement de stockage, chiffrement, notifications ou sessions. Le test Gradle ciblé reste en cours au moment de cette consignation. Recette authentifiée PC/Android, permissions d'annuaire, homonymes et unicité de création DM : NON VÉRIFIÉS sans interface et sans build APK intermédiaire.

