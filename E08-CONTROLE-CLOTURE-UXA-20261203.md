# Écho — E08 — contrôle de clôture UXA-01 à UXA-16

Date : 2026-12-03  
SHA applicatif contrôlé : `bfee46de3184785f4014acbc9c5ccc62f0246bd9`  
Branche Android : `e08-integration-consolidated`

Ce rapport actualise uniquement la matrice après le contrôle précédent. Les statuts de code ne valent pas recette fonctionnelle ; aucun test n'est déclaré réussi sans preuve d'exécution.

| Exigence | État | Preuve : commit, fichier, symbole | Obstacle précis | Test restant |
|---|---|---|---|---|
| UXA-01 Accueil | intégrée partiellement | `bf8fef38fa`, onboarding/accueil et libellés | Guide non publiable avant LWS ; preuve smartphone non reprise | Accueil, connexion, création, QR, liens avant/après connexion |
| UXA-02 Typographie | intégrée | `6daa7fd468`, `TypographyTokens.kt` ; `a3f584e36b`, `EchoThemeColorsTest.kt` | Aucun obstacle de code identifié | Comparatifs 320/360/390/600 dp, 100/130/200 %, trois thèmes |
| UXA-03 Palette/contrastes | native préservée | E05 Compound/ElementTheme ; `EchoThemeColorsTest.kt` | Aucune nouvelle valeur arrêtée ; aucune couleur inventée | Contraste clair/sombre/noir et états fonctionnels |
| UXA-04 Navigation | intégrée | `68babd23a2`, `HorizontalFloatingToolbar.kt`, `expandedShadowElevation` ; `bfee46de31`, `HomeView.kt`, `HomeBottomBar` | Validation runtime non exécutée | Mesurer 58 dp, vérifier 48 dp, destinations, thèmes, texte à 200 % |
| UXA-05 Guide | différée | `E08-F-DIFFERENTIEL-GUIDE-SOUTIEN.md` | Publication LWS absente ; aucun lien vers une page inexistante | Publier/vérifier LWS puis tester accueil, paramètres et retour |
| UXA-06 Soutien | incomplète | `E08-F-DIFFERENTIEL-GUIDE-SOUTIEN.md`, URL officielle | Parcours Custom Tab et accessibilité non prouvés ici | HTTP public, Custom Tab, retour, clair/sombre |
| UXA-07 Identité/chiffrement | intégrée partiellement | `df578625f2`, ressources de confirmation d'identité | Recette cryptographique et récupération non exécutées | Vérification autre appareil/clé, avertissements, QR, récupération |
| UXA-08 Écrans/conversations | native préservée | `E08-E.02-DIFFERENTIEL-BULLES.md`, `MessageEventBubble.kt`, `TimelineItemEventRow.kt` | Aucun changement de bulles ou événements | Privé/groupe, sécurité, pièces jointes, accessibilité |
| UXA-09 Accessibilité | incomplète | `a3f584e36b`, contrat typographique ; `bfee46de31`, cible tactile documentée | Prévisualisations et mesures runtime non exécutées | 48 dp, contraste, TalkBack/focus, 200 %, 320/360/390/600 dp |
| UXA-10 Contacts/annuaire | intégrée partiellement | `e81118c223` et `bf1f1ac958`, parcours natif contacts/invitation | Compatibilité serveur et recette contacts non démontrées | Recherche Matrix, ACTION_PICK, absence de sélecteur, annulation/erreurs |
| UXA-11 Paramètres | intégrée | `53555c2575`, `PreferencesRootView.kt`/`PreferencesAccountView.kt` ; `6985208479`, déconnexion | Aucun obstacle statique identifié | Suppression protégée, confidentialité, notifications, accessibilité |
| UXA-12 Identités | différée | `E08-D-DIFFERENTIEL-CONTACTS-ANNUAIRE-INVITATIONS.md` | Correspondances Matrix/YunoHost non démontrées ; aucune modification autorisée | Contrôle local en lecture seule, résultats agrégés |
| UXA-13 Fournisseur unique | intégrée | `3b76fb21df`, `9b22b642c4`, `OnBoardingPresenter` ; `05211c6fe8`, tests | Recette connexion non exécutée | Lien stabilisé, inscription, QR, récupération, erreurs |
| UXA-14 Identité de connexion | intégrée partiellement | `bf8fef38fa`, `df578625f2`, ressources onboarding/vérification | Contrôle visuel et smartphone non exécutés | Titres, absence de domaine inutile, thèmes, texte agrandi |
| UXA-15 Statistiques | intégrée | `cabc7c6810`, `666f2a828d`, `DefaultAnalyticsService.kt`, `ECHO_PUBLIC_BUILD` | Aucun build/trace runtime exécuté | Consentement absent, SDK désactivé, préférence antérieure non réactivante |
| UXA-16 Événements/conversations | native préservée | `E08-E.02-DIFFERENTIEL-BULLES.md`, `MessageEventBubble.kt`/`TimelineItemEventRow.kt` | Aucun filtrage nouveau démontré ni introduit | Événements consultables, sécurité, messages, appels, pièces jointes |

## Contrôles effectués

- Contrôle statique du différentiel applicatif et `git diff --check` pour `bfee46de31`.
- Vérification des tokens typographiques arrêtés dans `TypographyTokens.kt`.
- Vérification des commits et points d'intégration cités.
- Aucun build, test d'exécution, émulateur, smartphone, test réseau ou prévisualisation exécuté dans ce contrôle.

## Sauvegarde et rollback

Sauvegarde ciblée du maître avant modification : `BACKUPS/ECHO-REFERENTIEL-MAITRE.md.before-e08-closure-20261203`. Rollback documentaire : restaurer cette copie puis resynchroniser le miroir. Rollback applicatif du dernier lot : `git revert bfee46de3184785f4014acbc9c5ccc62f0246bd9`.

## English summary

The controlled Android SHA is `bfee46de3184785f4014acbc9c5ccc62f0246bd9`. E08-A typography is integrated and contract-tested; E08-E reduces the home floating toolbar from 64 dp to 58 dp while preserving 48 dp touch targets and 4 dp elevation. The Guide Écho remains deferred until verified LWS publication. Runtime, visual, accessibility, smartphone and network tests are not claimed as passed because they were not executed.
