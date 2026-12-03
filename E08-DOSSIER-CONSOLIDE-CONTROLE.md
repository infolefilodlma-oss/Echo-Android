# Écho — E08 — Dossier consolidé avant contrôle indépendant

**État général :** préparation documentaire `PROPOSED/PENDING`  
**Base documentaire :** programme directeur v1.0, section 17 ; UXA-01 à UXA-16 applicables selon chaque lot.  
**Règle commune :** aucun code Android, compte, session, clé, serveur, LDAP/SSO, DNS, Agora ou Atrium n’est modifié par cette consolidation.

## 1. Décisions arrêtées

### E08-A — Socle visuel

- Décisions de conception arrêtées : XL `30/36`, LG `25/30`, MD `20/24`, SM `18/22 sp`.
- SemiBold pour les titres concernés, Medium localement pour les intitulés secondaires.
- Poppins, corps, messages, noms, aperçus et horaires conservés.
- Palette, composants et espacements Compound conservés ; intégration et recette clair/sombre/noir, texte à 200 % et absence de troncature restent à effectuer.

### E08-B — Accueil et connexion

- Accueil : « Votre messagerie Écho », logo/fond existants, « Se connecter », « Créer un compte », QR secondaire, guide/À propos/soutien.
- Connexion : fournisseur unique `talk.le-fil.net`, aucun choix de serveur, titre « Connexion à Écho ».
- Confirmation d’identité : vocabulaire simplifié, cryptographie, récupération, avertissements et session préservés.

### E08-C — Profil et paramètres

- « Se déconnecter » reste une action courante distincte de « Supprimer le compte ».
- Suppression déplacée dans l’avancé avec protections natives.
- Présentation « Réseau Le Fil », sans modification des MXID.
- Options développeur/expérimentales masquées au public, conservées en développement.
- Analytics facultatif à vérifier avant toute suppression de sollicitation.
- Sécurité, confidentialité, notifications, accessibilité, licences et juridique conservés.

### E08-D — Contacts, annuaire et invitations

Depuis « Nouvelle discussion » : rechercher dans l’annuaire Matrix, ouvrir facultativement les contacts Android, ou inviter par e-mail sélectionné/saisi directement. Aucun carnet parallèle, transfert massif ou recréation d’identité. Les identités YunoHost ne sont réutilisées qu’avec correspondance Matrix démontrée.

### E08-E — Conversations et navigation

- Barre flottante : réduction visuelle de 10 %, élévation divisée par deux si définie, sans changer destinations, position, couleurs ou états ; cibles tactiles >=48 dp.
- Événements création/nom/description/avatar : regroupement replié par défaut, consultable.
- Arrivées/départs, permissions, messages, dates, appels, pièces jointes et sécurité conservés ; non-chiffré toujours visible.
- Blocage restant : le groupement natif actuel agrège largement les événements d’état et doit classifier précisément les quatre catégories avant intégration.

### E08-E.02 — Bulles, décision finale

Acquis `VALIDATED`, sans changement : sortants à droite, entrants à gauche, DM/groupes, largeur `0.78f`, rayon `12.dp`, couleurs `messageFromMeBackground`/`messageFromOtherBackground`. La proposition `18 dp` est annulée définitivement.

### E08-F — Guide et soutien

- « Guide Écho » : `https://le-fil.net/guide-echo.html`.
- « Soutenir Le Fil » : `https://le-fil.net/soutenir.html`.
- Accès prévu depuis accueil et paramètres, ouverture Custom Tab/navigateur natif.
- Le guide sera publié ultérieurement sur LWS ; aucun lien guide ne doit être activé avant HTTP 200.

## 2. Différentiel technique et points d’intégration

| Lot | Fichiers/composants natifs | Modification préparée |
|---|---|---|
| A | `EchoTypography.kt`, `TypographyTokens.kt`, `CompoundTypography.kt`, `ElementTheme.kt` | tokens de titres uniquement ; corps/messages inchangés |
| B | `HomeView.kt`, `HomeFlowNode.kt`, `LoginFlowNode.kt`, `LoginModeView.kt`, ressources login/FTUE | libellés, entrée fournisseur fixe, présentation locale ; callbacks/sécurité inchangés |
| C | `PreferencesRootView.kt`, `PreferencesAccountView.kt`, `PreferencesFlowNode.kt`, `ElementLegal.kt`, `AppPreferencesStore.kt` | structure/libellés et flags natifs ; analytics à démontrer |
| D | `RoomDirectoryPresenter/View`, `CreateRoomFlowNode`, `AddPeopleView`, `InvitePeoplePresenter/Renderer` | trois entrées, annuaire Matrix, sélecteur Android ponctuel, e-mail direct |
| E | `HorizontalFloatingToolbar.kt`, `TimelineItemRow.kt`, `Groupability.kt` | toolbar/padding à mesurer ; classification locale des quatre événements à démontrer |
| E.02 | `MessageEventBubble.kt`, `TimelineItemEventRow.kt`, `BubbleState.kt` | aucun patch : mécanisme natif figé |
| F | `ChromeCustomTab.kt`, `SystemUtils.kt`, nœuds Home/Preferences | URLs après publication, ouverture externe native |

Réalisations natives réutilisées : Compound/Compose, Element X, Matrix room directory, `InvitePeoplePresenter`, `openUrlInChromeCustomTab`, `openUrlInExternalApp`, `developerMode`, `MessageEventBubble`.

## 3. ATDD commun

- [ ] Portes E06/E07 franchies avant tout patch Android.
- [ ] Clair, sombre, noir ; 320/360/390/600 dp ; texte jusqu’à 200 %.
- [ ] Contraste, TalkBack, focus, labels, zones tactiles >=48 dp.
- [ ] Aucune régression de session, inscription, récupération, sécurité, chiffrement ou navigation.
- [ ] Tests ciblés par lot et preuve indépendante avant statut `VERIFIED`.
- [ ] Messages, événements Matrix et données serveur jamais supprimés ou réécrits.

## 4. Sauvegarde et rollback

Pour chaque lot : enregistrer le SHA de base, sauvegarder uniquement les fichiers ciblés, produire un diff minimal et associer les tests. Le rollback restaure les fichiers concernés à leur SHA d’origine ; il ne touche ni comptes, sessions, clés, serveur, LDAP/SSO, DNS, Agora ou Atrium. E08-E.02 ne nécessite aucun rollback applicatif, car aucun patch n’est proposé.

## 5. Dépendances et blocages

| Élément | État |
|---|---|
| E06/E07 | portes préalables à franchir |
| Guide LWS | publication et HTTP 200 requis avant activation |
| Annuaire Synapse | compatibilité de recherche/pagination/portée à démontrer |
| Contact Picker | API/version Android et permission à confirmer |
| Analytics | mécanisme effectif à identifier avant retrait |
| Groupement E08-E | classification précise des quatre événements à démontrer |
| Bulles E08-E.02 | `VALIDATED`, aucune étude ni modification supplémentaire |

## 6. Références des dossiers détaillés sur le VPS maître

- `/home/philippea/lefil-echo-pilotage/E08-A-02-COMPARATIFS-VISUELS.md`
- `/home/philippea/lefil-echo-pilotage/E08-B-DIFFERENTIEL-ACCUEIL-CONNEXION.md`
- `/home/philippea/lefil-echo-pilotage/E08-C-DIFFERENTIEL-PROFIL-PARAMETRES.md`
- `/home/philippea/lefil-echo-pilotage/E08-D-DIFFERENTIEL-CONTACTS-ANNUAIRE-INVITATIONS.md`
- `/home/philippea/lefil-echo-pilotage/E08-E-DIFFERENTIEL-CONVERSATIONS-NAVIGATION.md`
- `/home/philippea/lefil-echo-pilotage/E08-E.02-DIFFERENTIEL-BULLES.md`
- `/home/philippea/lefil-echo-pilotage/E08-F-DIFFERENTIEL-GUIDE-SOUTIEN.md`

Le présent fichier est le point d’entrée du contrôle indépendant ; les dossiers détaillés restent les sources de granularité sur le VPS maître.
