# Écho — E08-C — Profil et paramètres

**État :** préparation documentaire `PROPOSED/PENDING`  
**Périmètre :** interface publique des paramètres, sans changement de compte, session, clé ou identité YunoHost.

## Contrat d’interface

| Zone | Cible | Protection |
|---|---|---|
| Action courante | `Se déconnecter` | callback natif `onSignOutClick` |
| Suppression | paramètres avancés uniquement | `onDeactivateClick`, confirmation et garde-fous natifs conservés |
| Identité | `Réseau Le Fil` | affichage seulement ; MXID et identifiants Matrix inchangés |
| Développeur | invisible en version publique | mécanisme `developerMode` conservé pour les builds de développement |
| Expérimental | invisible du parcours grand public | flags et réglages natifs non supprimés |
| Confidentialité/sécurité/notifications | accessibles et inchangées | aucune suppression de réglage fonctionnel |
| Légal/licences | conservé | destinations et contenu juridique inchangés |
| Statistiques facultatives | préparer la suppression de la sollicitation | vérifier d’abord le mécanisme analytics natif ; ne pas désactiver à l’aveugle |

## Libellés français ciblés

| Ressource actuelle | Cible E08-C | Action |
|---|---|---|
| `CommonStrings.action_signout` | `Se déconnecter` | conserver ; placer comme action courante distincte |
| `CommonStrings.action_delete_account` | `Supprimer le compte` | conserver ; déplacer dans l’espace avancé |
| `CommonStrings.common_developer_options` | inchangé mais non exposé au public | préserver en développement |
| `R.string.screen_labs_title` | `Fonctionnalités en test` | conserver cette formulation déjà capitalisée, hors parcours public |
| `CommonStrings.common_analytics` | à retirer du parcours public après vérification | ne pas modifier le service avant preuve de mécanisme |
| identité affichée | `Réseau Le Fil` | ressource/point d’affichage à localiser avant patch ; aucun MXID concerné |

## Différentiel technique prêt à intégrer — non appliqué

```diff
features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/account/PreferencesAccountView.kt
 
  // action courante
  onSignOutClick -> CommonStrings.action_signout ("Se déconnecter")
 
- action_delete_account dans GeneralSection publique
+ action_delete_account dans une section avancée dédiée
+ conserver onDeactivateClick et la navigation native de désactivation

features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/root/PreferencesRootView.kt
 
- exposer analytics/labs/developer sans condition publique
+ developer : uniquement state.showDeveloperSettings / developerMode
+ labs : uniquement selon la configuration publique autorisée
+ analytics : masqué seulement après vérification du mécanisme analytics natif

features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/about/ElementLegal.kt
 
  conserver Copyright, AcceptableUsePolicy et PrivacyPolicy,
  leurs destinations et leur ordre jusqu'à arbitrage documentaire explicite

features/analytics/api/src/main/res/values-fr/translations.xml
 
  screen_analytics_settings_share_data : ne pas modifier avant preuve
  du chemin de collecte et de la sollicitation effectivement affichée
```

Le déplacement de la suppression est une décision de structure d’écran à réaliser uniquement avec les callbacks et la navigation existants. Il ne doit jamais être remplacé par une suppression directe ni confondu avec la déconnexion.

## Points d’intégration natifs

| Fonction | Fichier / symbole |
|---|---|
| Racine des paramètres | `features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/root/PreferencesRootView.kt` / `PreferencesRootNode.kt` |
| Compte, déconnexion, suppression | `features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/account/PreferencesAccountView.kt` |
| Navigation et callbacks | `features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/PreferencesFlowNode.kt` |
| Options développeur | `features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/developer/` et `libraries/preferences/api/.../AppPreferencesStore.kt` |
| Fonctionnalités en test | `features/preferences/impl/src/main/res/values-fr/translations.xml`, `FeatureFlags.kt` |
| Légal / licences | `features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/about/AboutView.kt`, `ElementLegal.kt` |
| Statistiques | `features/analytics/api/src/main/res/values-fr/translations.xml` et module analytics ; mécanisme effectif à vérifier avant suppression |
| Typographie | tokens Compound E08-A, sans réduction globale des corps ni messages |

## ATDD et auto-attaque

- [ ] `Se déconnecter` est visible et déclenche uniquement le mécanisme natif.
- [ ] `Supprimer le compte` n’est pas présenté comme une déconnexion ; confirmation, avertissement et parcours natifs restent obligatoires.
- [ ] Les identifiants Matrix affichés techniquement restent exacts et non modifiés.
- [ ] `Réseau Le Fil` est uniquement une identité de présentation.
- [ ] Options développeur absentes en public, disponibles en développement ; fonctionnalités expérimentales non supprimées du code.
- [ ] Confidentialité, chiffrement, sauvegarde, notifications, accessibilité et informations légales restent accessibles.
- [ ] Aucun événement analytics facultatif n’est supprimé avant identification de la collecte et test ciblé.
- [ ] Clair, sombre, noir ; texte à 200 % ; 320/360/390 dp ; contraste, focus et TalkBack.
- [ ] Rejouer les tests existants de `PreferencesRootView`, `PreferencesAccountView` et `AboutView`.

## Sauvegarde et rollback

Avant intégration, sauvegarder exclusivement les ressources et vues ciblées, puis enregistrer le SHA de base. Le rollback restaure `PreferencesRootView.kt`, `PreferencesAccountView.kt`, les ressources françaises et les éventuels tests à leur état initial ; il ne touche ni comptes, ni sessions, ni clés, ni LDAP/SSO/YunoHost.

**Conclusion :** dossier prêt pour contrôle indépendant. Intégration interdite avant franchissement des portes E06/E07.
