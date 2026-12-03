# Écho Android — Plan directeur d’amélioration UX/UI

Version 0.1 — 2026-12-03 — PROPOSED / PENDING (conception et dépôt demandés par le responsable du projet ; exécution applicative non autorisée par ce seul document).

## 1. Autorité et périmètre
Annexe de travail à ECHO-REFERENTIEL-MAITRE.md (GOV-001/002/003, ARC-002, UI-001, AND-001/002, DEV-001/002, QA-001/002, REL-001, SEC-001). La source de vérité reste le VPS, /home/philippea/lefil-echo-pilotage/. Ce dépôt initial GitHub est une proposition à synchroniser sur le VPS avant adoption ; il ne modifie pas le référentiel maître ni son miroir. En cas de divergence, le maître VPS prévaut.
ChatGPT : Product Designer senior, UX Researcher, UX/UI Designer senior, expert accessibilité, direction technique et contrôle indépendant. Codex : implémentation contractuelle uniquement. Le responsable du projet valide les maquettes, les arbitrages et la recette finale.
Conserver le fork natif Element X, Compose, Compound et les fonctions natives. Aucun remplacement PWA/TWA/WebView, aucune surcouche graphique générale, aucune modification Synapse, Web, Atrium, Agora, DNS, signatures ou identifiants. Aucun Gradle, émulateur ou build sur le VPS.

## 2. Situation et preuves
E05.09–E05.11 : acquis statiques consignés au maître. E06.01bis : APK ARM64 de recette selon rapport Codex, 178580158 octets, SHA-256 94a88760a778775cc31597636e3c7749678d4dc2b8a3281ec91d77e64dbeee4f. Release e06.01bis. E06.03ter : téléchargement vérifié par Codex ; difficultés côté smartphone signalées ensuite. Cinq captures utilisateur fournies pour audit. Les captures n'établissent ni le SHA installé ni la réussite de la matrice E06. Ne pas déclarer la mise à jour ou la recette complète réussie sans preuve.
Les constats ci-dessous reprennent les observations de la discussion et le premier audit visuel ; tailles exactes et causes techniques restent à mesurer. Aucun pourcentage ne constitue une consigne de code validée.

## 3. Registre priorisé et critères d'acceptation
| ID | Priorité | Constat / objectif | Cible proposée et preuve attendue |
|---|---|---|---|
| UXA-01 | P1 | Accueil et connexion : libellé de connexion par code signalé tronqué, proportions à revoir | Libellés français complets, actions principales distinctes, QR et connexion manuelle préservés ; aucune troncature ou action inaccessible sur petits écrans et texte agrandi |
| UXA-02 | P1 | Poppins paraît volumineuse, hiérarchie insuffisante | Mesurer les tokens natifs en sp, poids, hauteur de ligne et espaces. Présenter comparaison avant/après et échelle par rôle. Hypothèses initiales : grands titres -10 à -15 %, explications/boutons/filtres -5 à -10 %, noms et aperçus 0 à -5 %, horaires inchangés. Tester d'abord poids/espacements ; aucune réduction globale imposée, aucun changement de taille des messages sans validation. Poppins et réglages système préservés |
| UXA-03 | P1 | Couleurs de connexion et confirmation d'identité perçues comme incohérentes | Réconcilier surfaces et actions avec UI-001, distinguer autofill/états système, focus, erreurs et sécurité avant de corriger. Aucune suppression des signaux fonctionnels. Palette contractuelle, contraste vérifié, clair/sombre/noir |
| UXA-04 | P2 | Liste et navigation : barre inférieure imposante, ombre et densité à examiner | Préserver navigation native, ordre des destinations, avatars, compteurs, FAB et états. Comparer proportions, marges, ombre, libellés, insets système ; cibles tactiles au moins 48 dp |
| UXA-05 | P1 | Guide d'utilisation absent | Guide HTML responsive unique, public, avant/après connexion ; accès secondaire depuis accueil et menu profil natif, emplacement exact à valider. Sommaire, recherche/navigation simple si utile, retour clair, pas de duplication des contenus. Aucun bouton vers une page inexistante |
| UXA-06 | P1 | Soutenir Le Fil absent | Libellé exact « Soutenir Le Fil » ; URL fournie https://le-fil.net/soutenir.html ; accès secondaire accueil et profil, lien dans guide. Ouvrir navigateur par mécanisme natif, pas de paiement intégré ni suivi ajouté. Tester URL et retour à Écho/session conservée |
| UXA-07 | P1 | Confirmation d'identité et récupération difficiles à comprendre | Explications courtes, séparation mot de passe / récupération de l'accès / vérification d'appareil / récupération de l'historique chiffré. Préserver mécanismes et avertissements Matrix ; aucune promesse de récupération non démontrée |
| UXA-08 | P2 | Cohérence des écrans secondaires | Examiner profil, paramètres, groupes, composer, pièces jointes, vocaux, appels, erreurs, états vides et chargement, clavier et barres système. Ne pas modifier fonctions ni bulles sanctuarisées sans autorisation distincte |
| UXA-09 | P1 | Accessibilité transversale | Contraste >=4,5:1 pour texte courant, >=3:1 pour grand texte selon Android ; zones tactiles >=48x48 dp, TalkBack, ordre de focus, icônes nommées, texte système jusqu'à 200 % lorsque disponible, sans perte d'action ni chevauchement. Vérifier petit écran 320/360 dp, écran courant 390 dp et écran élargi 600 dp, clair/sombre/noir |

P1 : essentiel à la compréhension/accessibilité ou demandé explicitement ; P2 : finition à arbitrer. Les priorités, emplacements et valeurs graphiques sont proposés, à valider avant exécution. Le logo officiel, les couleurs contractuelles UI-001, l'accueil et les autres acquis restent protégés sauf différentiel explicitement approuvé.

## 4. Guide utilisateur Écho
Référence éditoriale : guide de prise en main mobile de Tchap et articles de la nouvelle application Android. Adapter aux simplifications réelles d'Écho, sans reprendre les règles propres à la fonction publique, l'annuaire, les limitations de pièces jointes, les modalités d'invitation ou les fonctionnalités non vérifiées. Rédaction originale, captures Écho anonymisées uniquement. Français simple, une action par étape, termes correspondant exactement aux écrans validés.
Chapitres : 1 Découvrir Écho ; 2 Installer et mettre à jour (GitHub Releases, sans désinstallation lorsque compatible) ; 3 Créer son compte et se connecter ; 4 Sécuriser son compte et retrouver ses messages ; 5 Échanger en privé et en groupe ; 6 Envoyer photos, fichiers et vocaux ; 7 Appels audio/vidéo ; 8 Profil et notifications ; 9 Aide et difficultés courantes ; 10 Soutenir Le Fil.
Chaque chapitre : objectif, étapes numérotées, capture légendée si utile, résultat attendu, erreur/solution, état de recette et version. Distinguer récupération du compte et historique chiffré, ne jamais inviter à communiquer mot de passe/code. Aucun parcours non testé présenté comme opérationnel. L'adresse et le point de publication du guide restent à valider ; source HTML versionnée, publication web séparée du répertoire privé de pilotage. Préparer le brouillon maintenant ; finaliser les captures et procédures après recette.

## 5. Conduite séquentielle sans dérive
| Jalon | Travail | Condition de sortie |
|---|---|---|
| E06 — référence | Confirmer APK effectivement installé et session ; poursuivre matrice E06 existante : inscription, récupération, privés, groupes, notifications, pièces jointes, vocaux, audio, vidéo | Preuves par test PASS/FAIL/PENDING ; toute anomalie fonctionnelle est isolée et traitée selon QA, pas de refonte opportuniste |
| Préparation UX/UI rattachée à AND-002 et E08 | Inventaire ciblé des écrans et tokens Compound, écarts par rapport aux acquis ; conception de deux variantes typographiques si nécessaire ; maquettes accueil, connexion, confirmation, liste, profil ; brouillon guide | Tableau état actuel/cible/différentiel, points d'injection et références, captures comparatives ; validation du responsable |
| E07 | Installation, distribution et mises à jour selon programme existant ; sécuriser le circuit déjà validé, distinguer debug/production | Téléchargement complet réel côté appareil et contrôle des signatures/identifiants/session ; aucun nouveau circuit improvisé |
| E08 — exécution UX/UI après autorisation | Lots isolés : typographie ; accueil/connexion/sécurité visuelle ; navigation ; guide et soutien ; écrans secondaires ; accessibilité | Chaque lot validé indépendamment avant le suivant, aucune modification hors périmètre. Rejouer E06 après tout changement affectant un parcours |
| Clôture | Recette sur appareil, guide final publié, liens testés, documentation et registre mis à jour, APK vérifié | Approbation explicite du responsable, zéro anomalie bloquante connue, preuves reproductibles, rollback disponible |

La préparation UX/UI et du guide ne suspend pas la recette E06 ; aucune exécution E08 avant les portes du programme sauf décision explicite et tracée du responsable. Pas de nouveau numéro de programme concurrent.

## 6. Méthode d'implémentation et contrôle
Lire intégralement le maître et CLAUDE.md/AGENTS.md applicables à la branche réelle. Identifier SHA effectivement installé et SHA source de la prochaine fabrication. Examiner les mécanismes existants ElementTheme.typography, ElementTheme.colors, Compound, previews, ressources localisées et navigation Appyx, sans inventer des chemins. Réutiliser les études E05.11 de Tchap X et SchildiChat Next ; confirmer les points d'intégration et leur compatibilité avec la version du fork avant chaque prompt d'exécution. Signal uniquement référence visuelle ; Twake uniquement complément parcours.
SDD/ATDD : spécification non interprétative, critères écrits avant code, état de référence, sauvegarde/rollback ciblés, diff minimal, tests unitaires/Compose/previews et contrôles accessibilité, auto-attaque, contrôle indépendant ChatGPT avant build. Fabrication GitHub seulement quand lot cohérent et contrôlé ; ne pas multiplier les builds. Captures avant/après aux mêmes dimensions et réglages ; appareil réel indispensable pour validation finale. Pas de secret, message privé ou code de récupération dans les preuves.
Journal de suivi par ID : statut PROPOSED/PENDING/VALIDATED/VERIFIED, décision et date, fichier/token/commit, test et résultat, preuve, régression, rollback, prochain jalon. Un rapport Codex seul n'est pas une validation indépendante. L'utilisateur valide le résultat graphique et la clôture.

## 7. Sources consultées le 2026-12-03
- Référentiel maître miroir : https://github.com/infolefilodlma-oss/Echo-Android/blob/pilotage-echo/ECHO-REFERENTIEL-MAITRE.md (blob 044e3131eef8aaf988f8ca67bef0d7a8da0a0bec).
- Conventions du fork : https://github.com/infolefilodlma-oss/Echo-Android/blob/main/AGENTS.md (Compound, previews, ressources, navigation).
- Compound : https://github.com/element-hq/compound-android ; https://github.com/element-hq/element-x-android
- Android Developers : https://developer.android.com/guide/topics/ui/accessibility/apps ; https://developer.android.com/develop/ui/compose/accessibility/api-defaults ; https://developer.android.com/develop/ui/compose/accessibility/scalable-content
- Tchap guide mobile : https://aide.tchap.beta.gouv.fr/fr/article/guide-de-prise-en-main-pour-mobile-1lg3n98/
- Tchap vérification Android : https://aide.tchap.beta.gouv.fr/fr/article/verifier-tchap-sur-telephone-android-lj5uf6/
- Soutenir Le Fil : https://le-fil.net/soutenir.html (URL fournie par le responsable ; contrôle HTTP réel encore nécessaire).
- Tchap X PR #59 et SchildiChat Next : références obligatoires du maître, études existantes à réutiliser ; aucun nouveau commit ou point d'injection spécifique prétendu vérifié ici.

## 8. Dépôt et reprise
GitHub : branche pilotage-echo, fichier ECHO-PLAN-AMELIORATION-UX-UI-ANDROID.md. VPS : même fichier dans /home/philippea/lefil-echo-pilotage/, hors web. Déposer exactement le contenu, comparer SHA-256 des deux copies, ne pas écraser un fichier existant différent ; signaler le conflit. Ne pas modifier le référentiel maître indépendamment : son éventuel ajout de référence se fera sur le VPS puis miroir identique et historique bilingue selon DOC-003/005. Aucun changement de code ou build pour ce dépôt.
Historique : v0.1, 2026-12-03, création du plan demandée par le responsable du projet, fondée sur le référentiel, les observations de recette et demandes Poppins/guide/soutien. État : proposition documentée, mise en œuvre et validation graphique PENDING.
