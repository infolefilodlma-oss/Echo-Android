# Écho — E08-B — Différentiel prêt à intégrer

**État :** préparation uniquement — `PROPOSED/PENDING`  
**Portes :** E06 et E07 non franchies dans ce dossier ; aucun patch Android, build ou changement de session.

## Contrat fonctionnel

### Accueil

| Élément | Cible | Protection |
|---|---|---|
| Titre | `Votre messagerie Écho` | Poppins et cible E08-A |
| Action principale | `Se connecter` | flux natif de connexion |
| Action secondaire | `Créer un compte` | inscription autonome native |
| Action secondaire complémentaire | connexion par QR code | mécanisme QR existant, sans en faire l’action principale |
| Accès informatifs | guide utilisateur, `À propos d’Écho`, soutien au Fil | destination du guide non inventée ; URL à reprendre d’une source publiée |
| Identité visuelle | logo officiel et arrière-plan existants | aucune nouvelle ressource, couleur ou surcouche |

### Connexion

| Élément | Cible | Protection |
|---|---|---|
| Fournisseur | unique : `talk.le-fil.net` | aucun sélecteur ni changement de serveur proposé |
| Titre | `Connexion à Écho` | cible Heading E08-A selon le rôle réel |
| Présentation | masquer les mentions techniques inutiles | conserver erreurs, sécurité et récupération utiles |
| Fonctionnement | réutiliser le flux Element X natif | ne pas toucher à la conservation de session |

### Confirmation d’identité

Simplifier le vocabulaire et les explications visibles, tout en conservant les choix de vérification, la clé de récupération, les avertissements, les états d’erreur, l’annulation et les mécanismes cryptographiques. Aucune déconnexion, réinitialisation ou modification de session n’est dans le périmètre.

## Différentiel technique exact — non appliqué

```diff
features/login/impl/src/main/res/values-fr/translations.xml
- screen_login_title_with_homeserver = "Connectez-vous à %1$s"
+ screen_login_title_with_homeserver = "Connexion à Écho"

+ ressource d’accueil à confirmer dans le module d’accueil :
+ titre = "Votre messagerie Écho"
+ action principale = "Se connecter"
+ action secondaire = "Créer un compte"
+ action QR = libellé secondaire du flux QR natif

features/ftue/impl/src/main/res/values-fr/translations.xml
- screen_identity_confirmation_title = "Confirmez votre identité numérique"
+ titre simplifié à valider sans changer l’action cryptographique
- screen_identity_confirmation_subtitle = formulation technique actuelle
+ explication courte, exacte et non-prometteuse
```

Le second bloc est volontairement marqué « à confirmer » : aucune ressource d’accueil équivalente n’a été inventée et aucune chaîne de confirmation n’est remplacée avant validation indépendante du libellé final. Les chaînes de sécurité et les destinations restent inchangées.

## Points d’intégration natifs

| Zone | Point existant | Usage du futur patch |
|---|---|---|
| Entrée de connexion | `features/login/impl/src/main/kotlin/io/element/android/features/login/impl/LoginFlowNode.kt` | conserver le graphe natif et le fournisseur unique |
| Formulaire | `features/login/impl/src/main/kotlin/io/element/android/features/login/impl/login/LoginModeView.kt` | conserver callbacks, erreurs, récupération et typographie locale |
| Présentation du fournisseur | `features/login/impl/src/main/kotlin/io/element/android/features/login/impl/screens/chooseaccountprovider/ChooseAccountProviderView.kt` et `ConfirmAccountProvider*` | supprimer le choix utilisateur dans le parcours Écho, sans casser la résolution native |
| QR | `features/login/impl/src/main/kotlin/io/element/android/features/login/impl/qrcode/` | garder le flux QR secondaire |
| Confirmation d’identité | `features/ftue/impl/src/main/kotlin/io/element/android/features/ftue/impl/sessionverification/choosemode/ChooseSelfVerificationModeView.kt` | modifier uniquement les chaînes/présentation, jamais les événements ni services |
| Traductions de sécurité | `features/ftue/impl/src/main/res/values-fr/translations.xml` | vocabulaire simplifié, avertissements conservés |
| Poppins / titres | `libraries/compound/src/main/kotlin/io/element/android/compound/theme/EchoTypography.kt`, `tokens/generated/TypographyTokens.kt`, `tokens/CompoundTypography.kt` | appliquer seulement les quatre cibles E08-A après franchissement des portes |

## ATDD et auto-attaque

- [ ] Accueil : titre, logo, fond, actions et ordre visuel conformes ; aucune action supprimée.
- [ ] Connexion directe : aucun choix de serveur ; `talk.le-fil.net` reste le fournisseur effectif.
- [ ] Connexion existante, inscription, récupération et QR : callbacks et destinations inchangés.
- [ ] Confirmation : parcours appareil/clé/échec/annulation toujours accessibles ; avertissements visibles.
- [ ] Session : fermeture/réouverture et conservation de session non modifiées.
- [ ] Clair, sombre, noir ; texte à 200 % ; petits écrans 320/360 dp ; contraste et absence de troncature.
- [ ] Tests de non-régression : boutons connexion/inscription, QR, récupération, erreurs réseau et retour arrière.
- [ ] Aucun domaine de guide ajouté sans URL publiée et vérifiée.

## Sauvegarde et rollback

Avant intégration : sauvegarder uniquement les ressources et fichiers ciblés, enregistrer le SHA de base et produire un diff limité aux chaînes/points approuvés. Rollback : restaurer ces fichiers à leur SHA de base ; ne pas toucher aux services cryptographiques, préférences, sessions, configuration serveur, logo ou arrière-plan.

**Conclusion :** le dossier est prêt pour contrôle indépendant de ChatGPT. L’intégration reste interdite tant que les portes E06/E07 ne sont pas franchies.
