# E09 — Matrice permanente de qualification
Références : E09-PROGRAMME-FIABILITE-ERGONOMIE.md ; protocole v2.5 bfd2e232aebba4d06ea94bd57432e52562cff00b. État au 7 décembre 2026.
Candidat : codex/e09-p0-graphics-20261207, 7284542eef4dda2c0ae47650b616863473143306. Run 47898608103 : job Build Écho debug APK SUCCESS vérifié par ChatGPT. Ce run seul ne prouve pas les tests fonctionnels.
Statuts : VALIDÉ (preuve liée à la version), À VÉRIFIER (réalisé annoncé ou preuve partielle), NON CONFORME (défaut observé), À RÉALISER. Une correction annoncée ne clôture pas un écart. Préserver les acquis ; ne développer que les écarts démontrés. P0 strictement séquentiel.
| Chantier | Acquis / preuve | État | Reste / critère de clôture |
|---|---|---|---|
| P0.1 | Configuration Synapse off et corrections Android annoncées ; ancien candidat accessible mais bannière crypto | À VÉRIFIER | Connexion PC/Android sans obligation de clé, nouveaux DM/groupes sans m.room.encryption ; vérifier tous les chemins |
| P0.2 | Échanges API non chiffrés rapportés ; salon A ancien illisible | NON CONFORME sur ancienne recette | Après P0.1, échanges réels bidirectionnels PC/Android dans salons non chiffrés, accès adhérents autorisés |
| P0.3 | Historiques à préserver | NON CONFORME sur ancienne recette | Après P0.2 récupérer anciens messages via clés disponibles, sans solliciter Philippe ni effacer données |
| Notifications | Firebase/passerelle corrigées selon rapports | À VÉRIFIER | DM/groupes arrière-plan, fermeture normale, écran verrouillé, délai et ouverture correcte |
| Doublons | Deux entrées A observées | NON CONFORME sur ancienne recette | Identifier room_id et cause, corriger uniquement écart, cohérence PC/Android |
| Contacts | Corrections natives annoncées, état local conservé selon Codex | À VÉRIFIER | Accès Contacts PC/Android, recherche autorisée sans DM préalable, ouverture conversation, aucun carnet parallèle |
| Identité | Masquages partiels réalisés ; MXID encore visibles ancienne recette | NON CONFORME sur ancienne recette | Noms/pseudos prioritaires, homonymes, Réseau Le Fil sans migration |
| Graphisme | Commits 0deb498565076ce60a3d67b5590db5334ec7202d, 7c83b0ec7d37d0433a85859bece36074340529ee, ce18092e1fd132494f351da6864f445e71e5356f ; restauration annoncée | À VÉRIFIER | Comparer ressources compilées, logo rond, Poppins, couleurs, masques, cinq densités ; référence https://le-fil.net/wp-content/uploads/2026/12/Echo.webp |
| Menus / ergonomie | Personnalisations antérieures ; inventaire détaillé des décisions non réconcilié | À VÉRIFIER | Comparer menus, paramètres, déconnexion, titres, bulles, marges, interlignage, horodatage, regroupement, texte enrichi, accessibilité ; ne corriger que les écarts |
| Authentification / sessions | Inscription Web réussie rapportée ; Android et persistance à confirmer | À VÉRIFIER | Inscription/confirmation/récupération e-mail, serveur prédéfini, session conservée fermeture/redémarrage/mise à jour |
| Communications générales | Fonctions natives présentes, recette complète non démontrée | À VÉRIFIER | DM, groupes, invitations, photos, documents, vocaux, audio/vidéo, historiques |
| Mise à jour | Distribution précédente rapportée compatible | À VÉRIFIER | Installation par-dessus, package/certificat/versionCode/ABI, session et données ; alerte stable et bouton Mettre à jour à finaliser |
| Guide | Guide existant à actualiser | À RÉALISER | Guide PC/Android et confidentialité conforme à politique E2EE après recette |
| Livraison | Build 47898608103 SUCCESS vérifié | À VÉRIFIER | Contrôles requis, protections §12, inspection APK réelle, préversion distincte, GET public intégral, SHA-256, recette, autorisation stable |
## Règles de maintenance
ChatGPT tient cette matrice à jour à partir des preuves exactes (commit, run, test, capture, recette). Ne pas rouvrir les acquis validés sans régression démontrée. Une ancienne recette négative ne démontre pas que le nouveau candidat échoue. Les contrôles de non-régression restent obligatoires, distincts des travaux de développement. Les critères détaillés du programme E09 et du protocole demeurent applicables ; cette matrice ne les remplace pas. Inventaire des menus à réconcilier avec les décisions historiques avant qualification exhaustive. Aucun chantier périphérique avant P0. Aucun APK sur VPS.

## Recette utilisateur du 7 décembre 2026 — préversion r3

Cinq captures Android à 21h44–21h45 : fournisseur talk.le-fil.net visible et modifiable, écran de consentement analytique, couleurs turquoise/vert résiduelles, bannière de récupération des clés et écran de saisie accessible, anciens messages illisibles, MXID affichés. NON CONFORME pour fournisseur, ergonomie de récupération ordinaire, identité et graphisme ; P0.3 non résolu. P0.1 nouveaux échanges et P0.2 non démontrés. Le doublon A n'est plus visible sur la capture, sans validation générale. Conservation de session non démontrée. Livraison technique distincte de la recette fonctionnelle : aucune promotion stable. Préserver clés, sessions et historiques. Ne pas supprimer les mécanismes volontaires de récupération.
