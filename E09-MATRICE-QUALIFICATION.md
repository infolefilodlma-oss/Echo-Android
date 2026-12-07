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
| Livraison | VALIDÉ | Artefact `16098593288` du run `47906491640`, commit `ec483b8300ff3b0ed3951b072d8bc503d13868ed`; run d’inspection `47913940543` réussi. Package `net.lefil.echo.debug`, signature identique, ABI `arm64-v8a`, `versionCode=202611032 > 202611022`. Préversion r3 publiée et GET public comparé intégralement ; SHA-256 `7f56e2f8b6e7a37702812bcd092ef165925b09c1d27e39ed8f75aa22faefda22`. |
| Guide / confidentialité | À RÉALISER | Actualiser après recette P0 et confirmation de la politique E2EE. |

La divergence réelle avec le dernier candidat est `80` commits en retard / `5` en avance. Aucun retour global vers une branche ancienne et aucune promotion stable ne sont autorisés.
