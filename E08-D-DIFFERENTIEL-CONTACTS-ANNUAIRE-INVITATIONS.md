# Écho — E08-D — Contacts, annuaire et invitations

**État :** préparation documentaire `PROPOSED/PENDING`  
**Périmètre :** parcours « Nouvelle discussion » ; aucune modification de compte, session, clé, LDAP, SSO, DNS, Agora ou Atrium.

## Contrat fonctionnel

Depuis « Nouvelle discussion », exposer trois entrées distinctes :

1. **Rechercher un correspondant dans l’annuaire Écho** — utilisateurs Matrix via `POST /_matrix/client/v3/user_directory/search`.
2. **Mes contacts** — ouverture facultative du sélecteur natif Android, uniquement après action explicite.
3. **Inviter à rejoindre Écho** — sélection d’adresses électroniques ou saisie directe, sans accès obligatoire au carnet d’adresses.

Le carnet Android reste une source ponctuelle choisie par l’utilisateur : aucune copie locale parallèle, synchronisation silencieuse ou transmission massive. Les correspondances YunoHost ne sont réutilisées que si le lien avec un MXID Matrix est démontré.

## Différentiel technique prêt à intégrer — non appliqué

```diff
features/home/impl/.../HomeView.kt / HomeFlowNode.kt
+ entrée « Nouvelle discussion » présentant trois choix
+ conserver la navigation et le thème natifs de l’accueil

libraries/matrix/api/.../MatrixClient.kt
features/invitepeople/impl/.../DefaultInvitePeoplePresenter.kt
features/startchat/impl/.../StartChatPresenter.kt
+ réutiliser `MatrixClient.searchUsers(...)` via `UserRepository` / `MatrixUserRepository`
+ cette voie correspond à `/_matrix/client/v3/user_directory/search`
+ ne pas utiliser `RoomDirectory`/`publicRooms` pour rechercher des personnes

features/createroom/impl/.../addpeople/AddPeopleView.kt
+ réutiliser InvitePeopleRenderer / InvitePeoplePresenter pour les MXID sélectionnés
+ ne pas créer de seconde logique d’invitation

nouveau raccord Android uniquement si absent après contrôle des APIs existantes
+ ACTION_PICK / Contact Picker pour une sélection ponctuelle d’e-mails
+ saisie directe d’e-mail toujours disponible sans permission Contacts

serveur Synapse
  vérifier compatibilité de l’annuaire natif et du flux d’invitation
  sans modifier Synapse, LDAP, SSO ou les comptes
```

Le point « contacts Android » reste conditionnel : il doit employer le contrat natif adapté à la version Android ciblée et demander uniquement la permission nécessaire, si le sélecteur choisi l’exige.

## Points d’intégration natifs identifiés

| Fonction | Point existant |
|---|---|
| Accès depuis l’accueil | `features/home/impl/src/main/kotlin/io/element/android/features/home/impl/HomeView.kt`, `HomeFlowNode.kt` |
| Création de discussion | `features/createroom/impl/src/main/kotlin/io/element/android/features/createroom/impl/CreateRoomFlowNode.kt` |
| Ajout de personnes | `features/createroom/impl/src/main/kotlin/io/element/android/features/createroom/impl/addpeople/AddPeopleNode.kt`, `AddPeopleView.kt` |
| Invitation Matrix | `features/invitepeople/api/` et `features/invitepeople/impl/` |
| Annuaire utilisateurs | `libraries/matrix/api/.../MatrixClient.kt` (`searchUsers`), `libraries/matrix/impl/.../RustMatrixClient.kt`, `libraries/usersearch/impl/.../MatrixUserRepository.kt`, `features/invitepeople/impl/.../DefaultInvitePeoplePresenter.kt`, `features/startchat/impl/.../StartChatPresenter.kt` |
| Création du salon | `features/createroom/impl/src/main/kotlin/io/element/android/features/createroom/impl/configureroom/ConfigureRoomPresenter.kt` |
| Invitations déjà reçues | `features/home/impl/.../RoomListPresenter.kt`, `RoomSummaryRow.kt` |

Les contributions Tchap X #118 et #150 restent des références d’adaptation. Il faut distinguer l’invitation à rejoindre Écho par e-mail, qui ne crée pas nécessairement une conversation Matrix, de l’invitation Matrix dans une conversation, qui cible des MXID via `InvitePeoplePresenter` et la création de salon. La compatibilité Tchap/Synapse reste à vérifier sur ces mécanismes existants, sans service supplémentaire.

## Compatibilités à isoler

- **Annuaire Matrix :** vérifier `POST /_matrix/client/v3/user_directory/search`, portée, pagination, erreurs et confidentialité avec Synapse actuel.
- **Carnet Android :** vérifier disponibilité du Contact Picker/ACTION_PICK et le format des e-mails sur les versions supportées.
- **Invitation externe :** vérifier que l’invitation par e-mail ne présuppose pas un compte Matrix et conserve l’inscription autonome.
- **Identités YunoHost :** marquer `NON DÉMONTRÉE` toute correspondance sans MXID prouvé ; ne pas bloquer l’annuaire Matrix ni l’invitation externe.

Une incompatibilité de l’un de ces sous-flux doit produire un état ciblé `PENDING/INCOMPATIBLE`, sans désactiver les deux autres entrées.

## ATDD et auto-attaque

- [ ] Les trois choix sont visibles et distincts depuis « Nouvelle discussion ».
- [ ] Recherche annuaire : utilisateur existant, aucun résultat, erreur, pagination et sélection.
- [ ] Contacts : aucune permission avant demande ; annulation et refus fonctionnent ; aucune copie persistante.
- [ ] Invitation : sélection d’un ou plusieurs e-mails et saisie directe sans permission Contacts.
- [ ] Adresse invalide, doublon, e-mail déjà associé et échec réseau traités sans perte de saisie.
- [ ] Une personne extérieure peut poursuivre son inscription autonome.
- [ ] Aucun transfert massif, aucune recréation d’identité, aucun changement Matrix/YunoHost.
- [ ] Conversations privées/groupes, avatars, filtres, navigation et notifications inchangés.
- [ ] Clair, sombre, noir, texte à 200 %, 320/360/390 dp, TalkBack et zones tactiles.
- [ ] Tester Synapse avec les comptes de recette, jamais avec une identité réelle non autorisée.

## Sauvegarde et rollback

Avant intégration, sauvegarder uniquement les fichiers du parcours ciblé et enregistrer le SHA de base. Le rollback restaure les points d’entrée, ressources et tests concernés ; il ne touche ni serveur, comptes, sessions, clés, carnet Android, LDAP/SSO, Agora ou Atrium.

**Conclusion :** dossier prêt pour contrôle indépendant. L’intégration est interdite avant franchissement des portes E06/E07.
