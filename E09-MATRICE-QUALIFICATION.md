# E09 — Matrice permanente de qualification

Références : protocole maître v2.5 (`bfd2e232aebba4d06ea94bd57432e52562cff00b`, empreinte locale `87c48b11a99604d456dc8c13cdcd236ae3a734c4`) et programme E09.

Candidat qualifié : `codex/e09-p0-graphics-20261207` — commit `7284542eef4dda2c0ae47650b616863473143306` — run `47898608103` SUCCESS — artefact `16094962543`.

| Chantier | État | Preuve / reste |
|---|---|---|
| P0.1 — nouveaux échanges sans E2EE obligatoire | À VÉRIFIER | Chemins Android DM/groupe et FTUE corrigés dans le candidat ; vérifier PC/Android et absence de `m.room.encryption`. |
| P0.2 — communications non chiffrées | À RÉALISER | Recette réelle bidirectionnelle PC/Android après validation P0.1. |
| P0.3 — anciens messages chiffrés | À RÉALISER | Récupération native après P0.2, sans réinitialisation ni suppression. |
| Notifications | À VÉRIFIER | Firebase/passerelle présentes ; appareil réel arrière-plan, fermeture normale et écran verrouillé non vérifiés. |
| Sessions, comptes, historiques, mise à jour | À VÉRIFIER | Préserver et tester installation par-dessus, redémarrage et mise à jour. |
| Contacts | NON CONFORME | `StartChatNode.kt` ouvre `ContactsContract` Android ; l’accès natif à l’annuaire Matrix (`searchUsers` / recherche autorisée) n’est pas encore intégré. |
| Identité / MXID | À VÉRIFIER | Masquage partiel acquis ; recette des noms/pseudos et homonymes requise. |
| Graphisme launcher | VALIDÉ | 20 bitmaps des cinq densités concordent avec `0deb498565076ce60a3d67b5590db5334ec7202d`; XML/PNG structurels concordants. |
| HomeFlow / branding | VALIDÉ | `HomeFlowNode.kt` identique entre le dernier candidat distribué et le nouveau candidat. |
| Menus / paramètres / ergonomie | À VÉRIFIER | Aucun changement supplémentaire autorisé avant inventaire et recette. |
| Authentification / inscription | À VÉRIFIER | Inscription, récupération e-mail, fournisseur Écho et session persistante à tester. |
| Communications générales | À VÉRIFIER | DM, groupes, invitations, médias, vocaux et appels à tester. |
| Livraison | NON CONFORME | Run d’inspection `47905827731` : artefact `16094962543` et signature/package valides, mais `versionCode=202611012` contre `202611022` pour `e09.10.02-firebase-20261207-r2`; porte de compatibilité bloquante avant publication. Le run initial `47900488533` était un `startup_failure` sans job, résolu par la relance après correction CI paramétrant `candidate_sha`. |
| Guide / confidentialité | À RÉALISER | Actualiser après recette P0 et confirmation de la politique E2EE. |

La divergence réelle avec le dernier candidat est `80` commits en retard / `5` en avance. Aucun retour global vers une branche ancienne et aucune promotion stable ne sont autorisés.
