# Écho — E08-A.02 — Comparatifs visuels typographiques

**Statut :** décisions de conception arrêtées — intégration et recette à effectuer, sans modification Android
**Périmètre :** accueil, connexion, liste des conversations, conversation ouverte, paramètres  
**Date :** 2026-12-03

## Décision provisoire

Les quatre valeurs proposées sont retenues comme cibles de comparaison. Les textes courants, les aperçus de conversation et la taille des messages restent inchangés.

| Rôle Compound | Valeur actuelle | Cible provisoire | Protection |
|---|---:|---:|---|
| Heading XL | 34/41 sp | **30/36 sp** | Poppins, cible SemiBold |
| Heading LG | 28/34 sp | **25/30 sp** | Poppins, cible SemiBold |
| Heading MD | 22/27 sp | **20/24 sp** | Poppins, cible SemiBold |
| Heading SM | 20/25 sp | **18/22 sp** | Poppins, cible SemiBold |
| Body LG/MD/SM/XS | inchangé | inchangé | messages, noms, aperçus, dates |

Notation : `taille/hauteur de ligne`, en sp.

Les intitulés secondaires concernés pourront employer la variante Medium. Cette intention reste locale aux rôles concernés : aucune substitution globale des graisses n’est proposée.

## Différentiel technique prêt à intégrer

Ce différentiel est une spécification de contrôle, pas un patch appliqué.

```diff
 libraries/compound/src/main/kotlin/io/element/android/compound/tokens/generated/TypographyTokens.kt
 
- fontHeadingXl*: fontSize = 34.sp, lineHeight = 41.sp
+ fontHeadingXl*: fontSize = 30.sp, lineHeight = 36.sp
- fontHeadingLg*: fontSize = 28.sp, lineHeight = 34.sp
+ fontHeadingLg*: fontSize = 25.sp, lineHeight = 30.sp
- fontHeadingMd*: fontSize = 22.sp, lineHeight = 27.sp
+ fontHeadingMd*: fontSize = 20.sp, lineHeight = 24.sp
- fontHeadingSm*: fontSize = 20.sp, lineHeight = 25.sp
+ fontHeadingSm*: fontSize = 18.sp, lineHeight = 22.sp
 
 // No change:
 // fontBodyLg*, fontBodyMd*, fontBodySm*, fontBodyXs*
 // message text, names, previews and timestamps
```

La variante générée exacte devra être confirmée avant intégration : Compound expose actuellement des titres `Regular`, `Bold` et `Medium` selon le rôle ; la décision E08-A demande SemiBold pour les titres concernés, sans ajouter de surcouche. Le point de contrôle est donc `TypographyTokens.kt` puis `CompoundTypography.kt`, avec régénération native si le générateur Compound l’exige.

## Références visuelles existantes

Les cinq comparatifs sont ancrés sur les captures de recette déjà présentes dans le dépôt. Elles sont conservées comme références « avant » ; les panneaux « après » décrivent uniquement la substitution typographique provisoire, sans redessiner les écrans ni inventer de contenu.

| Écran | Référence « avant » | Cible « après » | Contrôles visuels |
|---|---|---|---|
| Accueil | `Echo-Android/screenshots/de/features.home.impl_HomeView_Day_7_de.png` | Titres de niveau XL/LG/MD/SM réduits selon le tableau ; FAB, logo, couleurs et composants natifs inchangés | centrage, respiration autour du logo, hiérarchie titre/action |
| Connexion | `Echo-Android/screenshots/de/features.login.impl.login_LoginModeView_Day_4_de.png` | Titres réduits ; champs, boutons, libellés et Poppins conservés | largeur des champs, contraste, ordre de lecture, zones tactiles |
| Liste des conversations | `Echo-Android/screenshots/de/features.home.impl.components_RoomSummaryRow_Day_47_de.png` | En-têtes éventuels réduits ; noms, aperçus, compteurs, dates et avatars inchangés | alignement avatar/texte, densité de ligne, lisibilité des compteurs |
| Conversation ouverte | `Echo-Android/screenshots/de/features.messages.impl_MessagesView_Day_9_de.png` | Titres de contexte réduits ; **taille des messages inchangée** | largeur native des bulles, retours à la ligne, composer et actions |
| Paramètres | `Echo-Android/screenshots/de/features.preferences.impl.root_PreferencesRootViewLight_5_de.png` | Titre et intertitres réduits ; intitulés, destinations et réglages inchangés | balayage visuel, groupement, lecture à 320/360/390 dp |

## Comparatif de validation

| Axe | Avant (référence actuelle) | Après (cible provisoire) | Verdict attendu |
|---|---|---|---|
| Proportions | hiérarchie Compound actuelle | mêmes rapports de niveaux, titres plus compacts | aucun écrasement ni collision |
| Espacements | contraintes et paddings natifs actuels | espacements inchangés ; gain uniquement dans les titres | pas de déplacement fonctionnel |
| Hiérarchie | titres dominants selon leur niveau | dominance conservée avec une empreinte verticale moindre | lecture primaire toujours immédiate |
| Lisibilité smartphone | corps et messages actuels | corps et messages inchangés | lisible à 320, 360 et 390 dp |
| Identité | Poppins, logos, palette bleue/lavande et surfaces Compound | strictement identiques | aucune nouvelle couleur ni composant |
| Accessibilité | règles existantes | à revalider à 100 %, 130 % et 200 % | pas de troncature critique ; contrastes UXA-09 |

## Points d’intégration natifs

| Élément | Point exact | Rôle |
|---|---|---|
| Police Poppins | `libraries/compound/src/main/kotlin/io/element/android/compound/theme/EchoTypography.kt` | `echoPoppinsFontFamily`, régular/medium/semibold/bold |
| Tokens typographiques | `libraries/compound/src/main/kotlin/io/element/android/compound/tokens/generated/TypographyTokens.kt` | tailles, hauteurs de ligne, graisses et interlettrage |
| Exposition du thème | `libraries/compound/src/main/kotlin/io/element/android/compound/tokens/CompoundTypography.kt` | mapping des tokens vers Compound |
| Contexte Compose | `libraries/compound/src/main/kotlin/io/element/android/compound/theme/ElementTheme.kt` | accès à `ElementTheme.typography` |
| Accueil / liste | `features/home/impl/src/main/kotlin/io/element/android/features/home/impl/HomeFlowNode.kt` | thème local de la liste, sans changement des autres écrans |
| Ligne de conversation | `features/home/impl/src/main/kotlin/io/element/android/features/home/impl/components/RoomSummaryRow.kt` | paddings 16/11 dp, avatar 52 dp, écart 16 dp |
| Conversation | `features/messages/impl/src/main/kotlin/io/element/android/features/messages/impl/MessagesView.kt` | contexte des messages ; bulles et taille des messages protégées |
| Paramètres | `features/preferences/impl/src/main/kotlin/io/element/android/features/preferences/impl/root/PreferencesRootView.kt` | titre, groupes et réglages natifs |

## Contrôle SDD/ATDD avant toute implémentation

- [ ] Comparer les cinq couples sur largeurs 320, 360, 390 et 600 dp.
- [ ] Rejouer la lecture à 100 %, 130 % et 200 % sans troncature critique.
- [ ] Vérifier clair, sombre et noir ; conserver les surfaces et couleurs fonctionnelles.
- [ ] Vérifier les zones tactiles natives d’au moins 48 dp.
- [ ] Vérifier TalkBack, focus, labels et ordre de lecture.
- [ ] Obtenir l’arbitrage visuel avant toute modification des tokens.

## Conditions de passage

Le différentiel ne sera intégrable qu’après clôture des contrôles E06/E07 et validation indépendante : aucun changement de palette, d’espacement, de composant, de texte métier ou de taille des messages ne doit apparaître dans le patch. Le rollback attendu est la restauration des huit couples `fontHeading*` à leurs valeurs actuelles, sans toucher aux corps ni aux couleurs.

**Conclusion :** le comparatif est prêt pour arbitrage. Cette étape ne constitue ni une modification de design system, ni une compilation, ni une recette sur smartphone.
