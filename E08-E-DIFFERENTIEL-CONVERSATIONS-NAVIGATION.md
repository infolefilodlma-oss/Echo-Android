# Écho — E08-E — Conversations et navigation

**État :** préparation documentaire `PROPOSED/PENDING`  
**Périmètre :** présentation locale uniquement ; aucun événement Matrix, salon, message, serveur ou clé ne sera modifié.

## Navigation

### Cible

- hauteur visuelle de la barre flottante : `-10 %` ;
- élévation : `8 dp → 4 dp` si la barre est en état étendu et si cette élévation est retenue comme référence ;
- pictogrammes, couleurs, états sélectionnés, destinations et positionnement inchangés ;
- chaque action reste dans une zone tactile minimale de `48 × 48 dp`.

### Point technique

`HorizontalFloatingToolbar.kt` expose déjà `contentPadding`, `expandedShadowElevation`, `collapsedShadowElevation` et délègue au composant Material 3. `HorizontalFloatingToolbarItem` impose actuellement une largeur minimale de `56 dp` et un pictogramme de `24 dp`. La réduction doit donc porter sur la hauteur visuelle/padding du conteneur, jamais sur la cible tactile des items.

```diff
libraries/designsystem/src/main/kotlin/io/element/android/libraries/designsystem/theme/components/HorizontalFloatingToolbar.kt
- expandedShadowElevation = 8.dp
+ expandedShadowElevation = 4.dp

  contentPadding = PaddingValues(
-     vertical = 8.dp,
+     vertical = valeur réduite à mesurer, sans réduire la cible tactile
  )

  // HorizontalFloatingToolbarItem : conserver widthIn(min = 56.dp)
  // et l’IconButton / cible >= 48.dp.
```

La valeur de padding exacte reste à confirmer par preview : une réduction mécanique de 10 % ne doit pas réduire la zone interactive sous 48 dp.

## Conversations

### Regroupement demandé

Replier par défaut, tout en laissant consulter et développer, les événements de présentation suivants :

- création du salon ;
- changement de nom ;
- changement de description ;
- changement d’avatar.

Les messages, dates, appels, pièces jointes, arrivées/départs, permissions et avertissements de sécurité restent visibles selon leur présentation native. L’indication de conversation non chiffrée reste toujours visible.

### État du fork et incompatibilité isolée

Le fork possède déjà un regroupement natif dans `features/messages/impl/.../timeline/groups/Groupability.kt`, mais `canBeGrouped()` regroupe actuellement de manière large les `TimelineItemProfileChangeContent`, `TimelineItemRoomMembershipContent` et `TimelineItemStateEventContent`. Ce mécanisme ne distingue pas encore précisément les quatre catégories demandées.

Conclusion : le besoin E08-E n’est pas intégrable par simple changement de libellé ou de visibilité. Il faut d’abord confirmer dans le modèle de contenu le type exact des changements de nom, description et avatar, puis introduire une classification locale explicite et testée. Les arrivées/départs et permissions ne doivent pas être absorbés par ce regroupement. Aucun contournement n’est proposé.

## Points d’intégration natifs

| Fonction | Point exact |
|---|---|
| Barre flottante | `libraries/designsystem/src/main/kotlin/io/element/android/libraries/designsystem/theme/components/HorizontalFloatingToolbar.kt` |
| Navigation accueil | `features/home/impl/src/main/kotlin/io/element/android/features/home/impl/HomeView.kt`, `HomeNavigationBarItem.kt`, `HomePresenter.kt` |
| Rendu des événements | `features/messages/impl/src/main/kotlin/io/element/android/features/messages/impl/timeline/components/TimelineItemRow.kt` |
| Ligne d’événement | `features/messages/impl/src/main/kotlin/io/element/android/features/messages/impl/timeline/components/TimelineItemStateEventRow.kt` |
| Virtual début du salon | `features/messages/impl/src/main/kotlin/io/element/android/features/messages/impl/timeline/components/virtual/TimelineItemRoomBeginningView.kt` |
| Groupement | `features/messages/impl/src/main/kotlin/io/element/android/features/messages/impl/timeline/groups/Groupability.kt` et composants de groupes associés |
| Protection timeline | `features/messages/impl/src/main/kotlin/io/element/android/features/messages/impl/timeline/protection/TimelineItem.kt` |
| Messages/bulles | `features/messages/impl/src/main/kotlin/io/element/android/features/messages/impl/timeline/components/MessageEventBubble.kt` — hors modification |

Les références Element X #2216 et #7854 doivent être comparées au fork avant intégration. Le filtrage d’événements personnalisés ne sera pas assimilé au regroupement d’événements ordinaires.

## ATDD et auto-attaque

- [ ] Navigation : destinations, sélection, pictogrammes, couleurs et retour arrière inchangés.
- [ ] Barre : hauteur visuelle réduite de 10 % mesurée ; élévation divisée par deux si définie ; cibles tactiles >=48 dp.
- [ ] Création, nom, description et avatar : groupe fermé par défaut, contenu consultable et dépliable.
- [ ] Arrivées/départs, permissions, messages, dates, appels, pièces jointes et sécurité : jamais masqués par le nouveau groupe.
- [ ] Indication non chiffrée toujours présente.
- [ ] Aucun message, événement Matrix, clé ou donnée serveur supprimé.
- [ ] Clair, sombre, noir ; texte à 200 % ; 320/360/390 dp ; TalkBack et focus.
- [ ] Tests de non-régression sur timeline longue, événements intercalés, erreurs de parsing et pagination.

## Sauvegarde et rollback

Sauvegarder uniquement les composants de toolbar, de groupement et leurs tests avant intégration ; enregistrer le SHA de base. Le rollback restaure ces fichiers et rétablit les élévations/paddings d’origine. Aucun rollback ne touche aux événements Matrix, salons, messages, serveur ou clés.

**Conclusion :** navigation préparée ; regroupement des quatre catégories identifié comme dépendant d’une classification locale à démontrer. Intégration interdite avant les portes E06/E07 et la levée de cette incompatibilité.
