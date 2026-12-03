# Écho — E08-F — Guide et soutien

**État :** préparation différée `PROPOSED/PENDING`  
**Condition :** le guide n’est pas encore publié ; aucun lien vers une page inexistante ne doit être activé.

## Décisions capitalisées

| Accès | Libellé | URL contractuelle | Disponibilité |
|---|---|---|---|
| Guide | `Guide Écho` | `https://le-fil.net/guide-echo.html` | intégration après publication LWS |
| Soutien | `Soutenir Le Fil` | `https://le-fil.net/soutenir.html` | lien intégrable après contrôle d’accessibilité |

Le guide sera créé et publié ultérieurement sur LWS. Ce lot ne crée ni ne modifie de page HTML. Les points d’intégration sont distincts : l’accueil avant connexion relève du parcours signed-out/onboarding ; l’accueil authentifié relève de `features/home/impl` et les paramètres de `PreferencesRootView`.

## Différentiel technique prêt à intégrer — non appliqué

```diff
Accueil Écho
+ ajouter l’action « Guide Écho » avec l’URL contractuelle,
+ seulement après HTTP 200 et publication effective sur LWS

Paramètres / À propos
+ ajouter l’accès « Guide Écho » après vérification de disponibilité
+ conserver l’accès « Soutenir Le Fil » vers l’URL contractuelle

Ouverture externe
+ réutiliser Activity.openUrlInChromeCustomTab(...)
+ repli natif openUrlInExternalApp(...) si Custom Tab indisponible
```

Aucune URL alternative, page locale, WebView ou contenu de guide n’est introduit.

## Points d’intégration natifs

| Usage | Point existant |
|---|---|
| Ouverture Custom Tab | `libraries/androidutils/src/main/kotlin/io/element/android/libraries/androidutils/browser/ChromeCustomTab.kt` — `openUrlInChromeCustomTab` |
| Repli externe | `libraries/androidutils/src/main/kotlin/io/element/android/libraries/androidutils/system/SystemUtils.kt` — `openUrlInExternalApp` |
| Paramètres / À propos | `features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/root/PreferencesRootNode.kt`, `about/AboutNode.kt` |
| Accueil avant connexion | parcours signed-out/onboarding, point d’entrée à localiser dans le flux d’authentification ; sans modification de session |
| Accueil authentifié | `features/home/impl/src/main/kotlin/io/element/android/features/home/impl/HomeView.kt` / `HomeFlowNode.kt` |
| Paramètres authentifiés | `features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/root/PreferencesRootView.kt` / `PreferencesRootNode.kt` |
| Ressources | module de ressources du point d’entrée retenu ; aucune chaîne HTML créée dans ce lot |

## ATDD et auto-attaque

- [ ] Avant activation, vérifier la publication LWS et la réponse HTTP 200 de `guide-echo.html`.
- [ ] Vérifier que les deux URLs ouvrent le navigateur/Custom Tab natif, sans WebView.
- [ ] Vérifier retour vers Écho, clair/sombre/noir et absence de perte de session.
- [ ] Vérifier les libellés exacts `Guide Écho` et `Soutenir Le Fil` depuis accueil et paramètres.
- [ ] Vérifier absence de lien guide si la page n’est pas publiée.
- [ ] Vérifier TalkBack, focus, zones tactiles et texte à 200 %.
- [ ] Ne pas modifier licences, sécurité, confidentialité, compte ou navigation existante.

## Sauvegarde et rollback

Avant intégration, sauvegarder uniquement les ressources et points d’entrée concernés, après contrôle de disponibilité des URLs. Le rollback retire les deux entrées et restaure les ressources sans toucher aux sessions, comptes, clés, pages LWS ou configuration serveur.

**Conclusion :** décisions prêtes et capitalisées ; intégration du guide bloquée proprement jusqu’à publication LWS. Portes E06/E07 à franchir avant tout patch Android.
