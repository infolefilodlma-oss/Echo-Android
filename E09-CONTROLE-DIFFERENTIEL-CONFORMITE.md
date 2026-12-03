# Écho — E09 — différentiel exhaustif de conformité

Date : 2026-12-03  
Base applicative observée : `d55b3bc5a555dd8f634dc9e92dbc69b7d77ae4ee`  
APK E09.01ter distribuée : `e09.01ter`  
Méthode : analyse documentaire et statique des ressources/symboles ; aucune correction applicative, compilation ou nouvelle recette smartphone dans ce lot.

## Gouvernance et limites de preuve

Le responsable reste l'autorité de conception. ChatGPT fournit les arbitrages UX/UI, l'analyse d'architecture native et le contrôle QA indépendant. Codex n'infère pas de nouvelle décision. Une ressource modifiée n'est pas considérée comme affichée tant que le symbole de rendu et une preuve runtime ne le démontrent pas ; un test préparé n'est pas un test exécuté ; une compilation réussie n'est pas une recette réussie.

## Matrice UXA actualisée

| UXA | Spécification validée | Comportement effectivement implémenté / ressource rendue | Écart et responsable | Preuve | Critère restant |
|---|---|---|---|---|---|
| UXA-01 | Accueil « Votre messagerie Écho », connexion principale, création de compte secondaire, QR secondaire, liens utiles | `OnBoardingView.EchoWelcomeContent` rend `echo_welcome_title` = « Une messagerie ouverte à tous » et `echo_welcome_subtitle` = « Échangez librement en toute confidentialité ». `OnBoardingButtons` rend QR avant connexion manuelle, puis connexion et inscription selon l'état. | Écart smartphone confirmé : titre/hiérarchie/QR/libellés non conformes ; ressources `screen_onboarding_welcome_title` et `screen_onboarding_sign_in_*` ne pilotent pas toutes les zones observées. | `features/login/impl/src/main/kotlin/.../OnBoardingView.kt:EchoWelcomeContent, OnBoardingButtons`; `features/login/impl/src/main/res/values-fr/translations.xml:64-65`; E09 smartphone | Vérifier l'écran réellement rendu sur APK : titre, ordre, troncature QR, bouton création, logo/fond |
| UXA-02 | Heading XL 30/36, LG 25/30, MD 20/24, SM 18/22 ; corps inchangé | Tokens Compound présents dans `TypographyTokens`; test contractuel dans `EchoThemeColorsTest` | Pas d'écart statique démontré ; rendu global non mesuré | `a3f584e36b`, `TypographyTokens.kt`, `EchoThemeColorsTest.kt` | Prévisualisations 320/360/390/600 dp, 200 %, trois thèmes |
| UXA-03 | Palette Écho native, contrastes et états fonctionnels préservés | `EchoThemeColors.kt`, `withEchoBranding` et `withEchoConversationBranding` ; aucune palette nouvelle | Pas d'écart statique ; contraste runtime non prouvé | E05/E08, `EchoThemeColorsTest.kt` | Contraste visuel clair/sombre/noir |
| UXA-04 | Barre flottante réduite de 10 %, ombre 4 dp, zones tactiles 48 dp | `HomeView.HomeBottomBar` fournit `PaddingValues(vertical=5.dp)` ; toolbar native, item `IconButton` avec largeur min 56 dp ; ombre wrapper 4 dp | Mesure smartphone à confirmer ; aucun autre appel global modifié | `bfee46de31`, `HomeView.kt:HomeBottomBar`; `68babd23a2`, `HorizontalFloatingToolbar.kt` | Mesurer 58 dp, zones tactiles, destinations et thèmes |
| UXA-05 | « Guide Écho » après publication LWS | Aucun lien activé ; report maintenu | Publication LWS absente par décision | `E08-F-DIFFERENTIEL-GUIDE-SOUTIEN.md` | Publier/vérifier la page puis intégrer avant/après connexion |
| UXA-06 | « Soutenir Le Fil », URL officielle, ouverture native | Aucun emplacement ne rend ce lien dans l'APK ; la vérification précédente de l'URL a retourné HTTP 503 | Page indisponible lors du dernier contrôle ; intégration interdite | E08-F, contrôle HTTP 503 | Refaire HTTP public puis intégrer Custom Tab et tester le retour |
| UXA-07 | Explications simples sur identité/chiffrement, mécanismes natifs préservés | `df578625f2` modifie les ressources de vérification ; mécanismes/boutons natifs inchangés | Affichage runtime et récupération non prouvés | ressources onboarding/vérification, commit `df578625f2` | Autre appareil, clé de récupération, avertissements, agrandissement |
| UXA-08 | Écrans secondaires simples, bulles et sécurité natives | Bulles natives conservées ; paramètres utilisent les écrans Element existants | Les écarts de paramètres E09 montrent une adaptation insuffisante des intitulés/organisation | `PreferencesRootView`, `PreferencesAccountView`, E08-E.02 | Recette paramètres, sécurité, confidentialité, accessibilité |
| UXA-09 | Contraste, 48 dp, TalkBack, texte à 200 % | Contraintes natives et tokens présents ; pas de preuve runtime | Contrôles visuels/accessibilité non exécutés | E08-A, `a3f584e36b`, `bfee46de31` | Exécuter la matrice visuelle et TalkBack |
| UXA-10 | Annuaire Matrix, contacts facultatifs, invitations volontaires | `StartChatNode` traite ACTION_PICK et `InviteFriendsUseCase`; `StartChatView` expose les actions natives | Recette écran/erreurs/sélecteurs non prouvée | `StartChatNode.kt`, `StartChatView.kt`, `e81118c223`, `bf1f1ac958` | Sélecteur absent, annulation, erreur lecture, adresse publique |
| UXA-11 | « Se déconnecter » courant ; suppression compte avancée | `PreferencesAccountView.GeneralSection` rend `CommonStrings.action_signout`, mais la ressource FR vaut « Supprimer cet appareil ». `AdvancedAccountSection` rend `action_delete_account` directement dans la section avancée existante, avec `onDeactivateClick`. | Écart smartphone confirmé : libellé et pictogramme de déconnexion ; suppression encore visible dans l'écran courant, organisation à adapter. | `PreferencesAccountView.kt:GeneralSection, AdvancedAccountSection`; `libraries/ui-strings/src/main/res/values-fr/translations.xml:201-202`; E09 smartphone | Vérifier écran avancé Tchap compatible, ordre, icône, distinction déconnexion/suppression |
| UXA-12 | Identités YunoHost réutilisées uniquement si correspondance Matrix démontrée | Aucun rapprochement nouveau ni identité modifiée | Correspondances non démontrées dans cette phase | dossier E08-D/UXA-12 | Contrôle local lecture seule et preuves agrégées |
| UXA-13 | Fournisseur unique talk.le-fil.net, sans choix | `OnBoardingPresenter`/liens et config Écho imposent le fournisseur ; tests onboarding alignés | Smartphone montre QR prioritaire ; la causalité UX doit être confirmée sans casser QR | `3b76fb21df`, `9b22b642c4`, `05211c6fe8`, `OnBoardingPresenter.kt` | Connexion manuelle, QR, inscription, récupération, erreurs |
| UXA-14 | Connexion identifiée Écho, mentions techniques masquées | `screen_login_title_with_homeserver` = « Connexion à Écho » ; onboarding affiche toutefois des chemins natifs QR/fournisseur selon état | Parcours réel à contrôler sur APK | `values-fr/translations.xml:37`, `OnBoardingView.kt` | Titre, domaine absent, QR, récupération, thèmes |
| UXA-15 | Statistiques facultatives désactivées en public | `DefaultAnalyticsService` et `ECHO_PUBLIC_BUILD` neutralisent consentement/fournisseurs selon le différentiel E08 | Pas de preuve runtime/trace réseau | `666f2a828d`, `DefaultAnalyticsService.kt` | Installation neuve et mise à jour avec préférence antérieure |
| UXA-16 | Bruit système regroupé nativement, sécurité et événements utiles visibles | Bulles et regroupement natifs conservés ; aucune nouvelle classification | Recette événements non exécutée | E08-E.02, `MessageEventBubble.kt`, `TimelineItemEventRow.kt` | Création/nom/description/avatar, permissions, sécurité, appels, pièces jointes |

## Points techniques prioritaires pour la conception corrective

1. Accueil effectivement rendu : `OnBoardingView.EchoWelcomeContent` consomme `echo_welcome_title/subtitle`, distincts de `screen_onboarding_welcome_title/message`. `OnBoardingButtons` rend QR avant le bouton de connexion lorsque `canLoginWithQrCode` est vrai, puis `screen_onboarding_sign_in_to`, `screen_onboarding_sign_up` et le lien À propos. Toute correction doit cibler le chemin rendu, sans modifier logo/fond ni logique QR.
2. Paramètres effectivement rendus : `PreferencesRootView` délègue à `PreferencesAccountView`; `GeneralSection` utilise `CommonStrings.action_signout` et `CompoundIcons.Close`, tandis que `AdvancedAccountSection` utilise `CommonStrings.action_delete_account`, `CompoundIcons.Delete` et `onDeactivateClick`. Le FR actuel de `action_signout` est « Supprimer cet appareil ». La séparation visuelle Tchap d'un écran avancé doit être vérifiée contre les composants natifs présents avant toute réalisation ; aucune importation de contenu Tchap n'est autorisée.
3. Soutien : dernier contrôle public documenté HTTP 503 ; aucun lien ne doit être ajouté avant un HTTP 200 vérifié.

## Tests et preuves

Exécutés : inspection statique des ressources et symboles, comparaison des appels et `git diff --check` sur les précédents lots.  
Non exécutés : recette smartphone de confirmation, prévisualisations, TalkBack, tests fonctionnels E08, tests réseau, signature cryptographique et compatibilité d'installation. La fabrication GitHub E09.01ter prouve seulement la compilation et l'upload de l'artefact.

## English QA summary

The E09 smartphone evidence shows that the rendered onboarding path consumes `echo_welcome_title/subtitle`, not the separately updated `screen_onboarding_welcome_title`. The preferences screen consumes `CommonStrings.action_signout`, whose French value is still “Supprimer cet appareil”, while account deletion is rendered in `AdvancedAccountSection`. These are documented implementation facts, not new design decisions. No application fix is authorized before independent validation of this differential.

## Sauvegarde et rollback documentaire

Sauvegarde maître : `BACKUPS/ECHO-REFERENTIEL-MAITRE.md.before-e09-governance-20261203`. Aucun fichier applicatif n'est modifié. Rollback documentaire : restaurer cette sauvegarde puis resynchroniser le miroir GitHub.
