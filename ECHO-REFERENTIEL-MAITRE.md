# ÉCHO — RÉFÉRENTIEL MAÎTRE PERMANENT

> Version 1.0.3 — 2026-12-03 — statut documentaire : VALIDATED / PROTECTED
>
> **Autorité linguistique :** la version française fait foi en cas de divergence avec la version anglaise.
>
> **Source de vérité :** `/home/philippea/lefil-echo-pilotage/ECHO-REFERENTIEL-MAITRE.md`. La copie GitHub est un miroir versionné et ne doit jamais évoluer indépendamment.

## Partie française — exigences normatives

Les termes MUST, MUST NOT, SHOULD et MAY sont employés au sens normatif de RFC 2119 et RFC 8174.

### DOC-001 — Source de vérité unique — PROTECTED

Le présent fichier MUST constituer la source de vérité unique pour la conception, l’architecture, le développement, le contrôle et l’évolution d’Écho. Il MUST rester hors des arborescences Web publiques. La copie GitHub MUST être identique au maître ; toute divergence MUST être signalée et le maître VPS prévaut.

### DOC-002 — Lecture préalable — PROTECTED

Tout agent intervenant sur Écho, notamment ChatGPT, Codex, Claude Code et tout agent futur, MUST lire intégralement ce référentiel et les instructions permanentes applicables avant toute modification. Un résumé ne remplace pas cette lecture.

### DOC-003 — Gestion documentaire — VALIDATED

Toute évolution MUST comporter un numéro de version, une date, les identifiants modifiés, sa justification, l’origine de la décision, l’historique et le statut de validation. Les décisions antérieures MUST rester consultables ; aucune décision ne doit être effacée silencieusement.

### GOV-001 — Responsabilités — VALIDATED

- Le responsable du projet est l’utilisateur, propriétaire de la vision, des orientations et des validations définitives.
- ChatGPT assure la direction de conception, l’architecture, la recherche documentaire, le pilotage technique et le contrôle indépendant.
- Codex assure la réalisation technique dans le périmètre contractuel défini.

Codex MUST NOT prendre de décision graphique, ergonomique, éditoriale ou architecturale non explicitement autorisée.

### GOV-002 — Compétences permanentes — VALIDATED

Le pilotage mobilise huit compétences distinctes : Product Designer senior ; UX Researcher ; UX/UI Designer senior ; expert en accessibilité numérique ; architecte logiciel senior ; développeur senior Web et Android ; ingénieur QA et auditeur de code ; ingénieur DevOps. La conception, la réalisation et le contrôle constituent des fonctions distinctes.

### GOV-003 — Hiérarchie des autorités — VALIDATED

L’ordre d’autorité est : (1) décisions explicites du responsable du projet ; (2) présent référentiel maître validé ; (3) spécifications contractuelles du chantier autorisé ; (4) instructions permanentes de `CLAUDE.md` ; (5) documentation technique et code existant. En cas de contradiction, l’opération concernée MUST être suspendue, le conflit signalé précisément et l’état existant préservé.

### ARC-001 — Produit multi-environnements — VALIDATED

Écho est une messagerie unique accessible depuis PC Windows, Mac, Android, iPhone/iPad et navigateur Web. Les modalités techniques propres à chaque environnement MUST être définies et validées séparément. Une application ou une fonction non validée MUST NOT être présentée comme disponible.

### WEB-001 — Landing page publique — VALIDATED

L’adresse cible est `https://echo.le-fil.net`. Une landing page responsive unique MUST centraliser la présentation complète d’Écho pour ordinateurs, smartphones et tablettes, avec une référence structurelle et graphique Agora/Atrium.

Le bandeau supérieur commun MUST contenir le logo Le Fil, le bouton d’information « ? », « Se connecter » et « Rejoindre ». Le logo Écho figure en haut de la présentation. Les deux actions MUST conduire aux parcours natifs existants, sans seconde page publique redondante. L’accès direct aux conversations MUST être préservé lorsqu’une session est active.

### WEB-002 — Installation indépendante — VALIDATED

La landing page affiche les pictogrammes des appareils et un seul bouton « Installer Écho ». Ce bouton conduit à une page indépendante proposant Windows, Mac, Android et iPhone/iPad. Les instructions détaillées MUST NOT être intégrées dans la landing page.

### ARC-002 — Applications installées — VALIDATED

L’accueil installé MUST rester simple et comprendre le logo Écho, l’identification comme messagerie ouverte à tous, la signature « Échangez librement en toute confidentialité », « Se connecter », « Créer un compte » et « À propos d’Écho ». Ce dernier lien renvoie vers `https://echo.le-fil.net`. Les contenus éditoriaux MUST NOT être dupliqués dans les applications. Après authentification, les ouvertures suivantes MUST accéder directement aux conversations tant que la session reste valide.

### UX-001 — Référentiel éditorial — VALIDATED

Écho est une messagerie mise à la disposition de tous par Le Fil, initiative associative portée par quelques Pèlerins d’Arès de France. Le Fil développe des services numériques indépendants dans un esprit d’universalité et de partage, dans le respect de la liberté et des convictions de chacun. Écho s’adresse aux Pèlerins d’Arès comme aux autres personnes, croyantes ou incroyantes.

### UX-002 — Émancipation numérique — VALIDATED

Le texte de référence est :

> Les géants du numérique captent notre attention, exploitent nos données et réduisent notre autonomie.
>
> Nous avons choisi de proposer une alternative à ces services, de ne plus en dépendre et de reprendre peu à peu la maîtrise de nos usages numériques.
>
> Des alternatives libres, éthiques et respectueuses de la vie privée existent.
>
> Écho en est une.

### UX-003 — Choix technologiques et confidentialité — VALIDATED

Écho s’appuie sur Matrix et Infomaniak. Les deux seuls boutons partenaires sont « Découvrir Matrix » et « Découvrir Infomaniak ». Les fenêtres d’information et contenus existants d’Écho Web MUST être réutilisés. Aucun troisième partenaire ne doit être ajouté.

L’engagement associatif « Vos conversations vous appartiennent » distingue l’absence de vocation du Fil à surveiller, contrôler ou exploiter commercialement les échanges des garanties techniques apportées par Matrix. Aucune garantie technique absolue non démontrée ne doit être formulée.

### UX-004 — Valeurs, charte et origine — VALIDATED / PENDING

L’esprit est universel et ouvert à tous. Autant que possible : aimer son prochain en dehors des sentiments ; pardonner les offenses ; chercher la paix en toutes circonstances ; réfléchir avec un cœur libre de tout préjugé. Ces valeurs n’imposent aucune croyance.

Le texte existant sur l’origine spirituelle et métaphysique du nom, le Signe ou La Révélation d’Arès, Michel Potay, les citations et la photographie de la nébuleuse MUST être préservé et centralisé sans réécriture arbitraire. Le détail des sources et la validation éditoriale complète restent PENDING si non démontrés dans le code courant.

### UI-001 — Identité graphique — VALIDATED / PENDING

La police est Poppins ; la cohérence vise la famille Le Fil, Agora et Atrium. La palette contractuelle Écho est : actions principales `#13016F`, texte et pictogrammes sur boutons foncés `#FFFFFF`, fond général clair blanc lavande `#FBF8FD`, cartes `#FFFFFF`, surfaces secondaires `#F3EFF8`, dégradés décoratifs légers `#E9E3F3` vers `#FBF8FD`, bleu nuit `#060122`, indigo complémentaires `#0E0151` et `#4008A1`, violet complémentaire `#3A0A8A`, mauve complémentaire `#290C41` et accent orange `#F58220`. Le mauve ne doit jamais devenir dominant.

Logo officiel définitif : `https://le-fil.net/wp-content/uploads/2026/12/file_000000005ea081f49d452a67f0a2c3ec-1.png`. Il MUST conserver la transparence extérieure au cercle, le cercle bleu-violet, le liseré clair et les proportions originales ; aucune retouche n’est autorisée.

Arrière-plan original : `https://le-fil.net/wp-content/uploads/2026/05/milad-fakurian-Oi_oaJk3qlo-unsplash-scaled_lwsoptimized.webp`. Il MUST NOT être recréé approximativement. Dimensions, espacements et composants définitifs restent PENDING jusqu’à validation graphique. Pour Android, cette palette est capitalisée dans les tokens Compound existants ; la liste authentifiée utilise le fond lavande, un dégradé supérieur discret et le FAB natif bleu outremer à pictogramme blanc. Les surfaces natives du mode sombre sont préservées, avec suppression des dégradés décoratifs verts. Les couleurs fonctionnelles, indicateurs de sécurité, avatars, mécanismes métier, accueil initial, landing page, logos, Poppins et bulles de conversation sont hors de cette harmonisation.

### AND-001 — Base Android sanctuarisée — PROTECTED / VERIFIED

La version de recette est E05.06.02 ARM64. La base applicative est le commit `40d72a5cc7e742bceb80ad094e2945adf28eab33`, sous réserve des évolutions déjà documentées. Acquis constatés : installation, ouverture, connexion Matrix, authentification, conversations, paramètres, nouveau logo, Poppins, fabrication ARM64 et téléchargement GitHub confirmé par l’utilisateur. APK ARM64 : 178579250 octets.

Le fork natif Element X Android MUST être conservé. Toute substitution par PWA, TWA ou WebView est REJECTED. La connexion validée ne constitue pas une validation complète de la messagerie.

### AND-002 — Audit ergonomique Android — PROPOSED / PENDING

Les travaux recensés comprennent : identifier Écho comme messagerie ; rééquilibrer l’accueil ; regrouper connexion/inscription ; supprimer les troncatures ; corriger les contrastes ; ajouter « À propos » ; préserver connexion manuelle et QR ; simplifier les formulations ; examiner inscription et récupération ; identifier Compound ; remplacer les accents verdâtres hérités d’Element sans toucher aux couleurs fonctionnelles ; garantir Poppins ; corriger le dégradé et les boutons verts des conversations ; clarifier navigation et pictogrammes ; préserver les avatars ; masquer les options développeur dans les versions publiques après examen des options expérimentales ; préserver les outils de maintenance ; ne pas modifier la sécurité pour l’esthétique ; examiner salons, groupes, barres système et appels Element Call.

Aucune de ces améliorations n’est une autorisation d’exécution sans validation explicite.

### DEV-001 — Références techniques — VALIDATED

Les références obligatoires sont Element X Android, Tchap X et sa PR #59, Twake Chat, SchildiChat Next, Signal, Agora et Atrium. La priorité absolue va aux forks directs d’Element X Android, en particulier Tchap X et SchildiChat Next. Leurs commits, correctifs, pull requests et mécanismes natifs MUST être exploités prioritairement lorsque pertinents.

Tchap X MUST être capitalisé pour les éléments déjà identifiés : PR #59, Compound, FeatureFlags, personnalisation applicative, menus et mécanismes de fabrication. SchildiChat Next MUST être capitalisé pour les études existantes sur la personnalisation et l’ergonomie des conversations. Twake Chat est une référence complémentaire pour les parcours utilisateurs ; son architecture Flutter MUST NOT être transposée directement sans étude et compatibilité démontrées. Signal est une référence exclusivement graphique et ergonomique, jamais une référence technique.

Pour E05.11, chaque amélioration MUST être associée à une source vérifiable, un point d’intégration existant, une compatibilité démontrée et des critères anti-régression. Les études antérieures MUST être conservées. Les acquis démontrés MUST être distingués des pistes restant à étudier ; aucune référence manquante ne doit être inventée.

### E05.09–E05.11 — Consolidation Android — VERIFIED / PENDING

Programme Android publié sur `audit-e05-10-01` :

| Lot | Résultat acquis | SHA de référence | Statut | Validation restante |
|---|---|---|---|---|
| E05.09 | Accueil et connexion Android préservés | `d78b100cc8d4d619f2e6bae39f6b160e7dd825b4` | VERIFIED | Inscription, connexion et récupération de compte |
| E05.10 | Identité bleue/lavande localisée aux conversations authentifiées | `8b97d05d9409b0adcd860c5b26a4abb6e7a767b4` | VERIFIED | Recette clair, sombre, noir et anti-régression globale |
| E05.11.01 | Boutons secondaires natifs préservés selon le contexte | `c4fbed10fd6bb9a945c9d7fbcfa87648830c2f70` | VERIFIED | Contrôle indépendant connexion/inscription |
| E05.11.02 | Bouton d’envoi actif centralisé et indépendant du thème local | `0c6a77591ad9dd9f8497dd8fa06d86b3864b7cf8` | VERIFIED | Recette actif, édition, désactivation et trois modes |
| E05.11.03 | Compteurs natifs de non-lus conservés par défaut | `0c6a77591ad9dd9f8497dd8fa06d86b3864b7cf8` | VERIFIED | Mentions, notifications, silencieux et non-lus |
| E05.11.04 | Prévisualisations textes longs et caractères agrandis ajoutées | `9e5ff241473b4481bb24965f43606174a875d660` | VERIFIED | Recette visuelle, réponses citées et liens |
| E05.11.05 | Intitulés français simplifiés et options développeur protégées en release | `e857378f4b3c29ea7dc1822d084b830b7ceeb857` | VERIFIED | Contrôle indépendant des ressources et variantes de build |

Ces SHA sont des SHA Git Android et ne constituent pas une preuve de recette fonctionnelle. Les contrôles statiques ont été réalisés sans compilation ; les recettes E06 restent à exécuter.

### E06 — Matrice de recette fonctionnelle — PENDING

| Parcours AND-002 | Critère | État |
|---|---|---|
| Inscription | Création de compte, erreurs, retour et session | PENDING |
| Récupération du compte | Récupération et retour à la connexion | PENDING |
| Conversations privées | Création, chiffrement, envoi, réception et lecture | PENDING |
| Groupes | Création, invitations, rôles et sortie | PENDING |
| Notifications | Réception, compteurs, mentions et silencieux | PENDING |
| Pièces jointes | Image, fichier, aperçu, envoi et erreur | PENDING |
| Messages vocaux | Enregistrement, lecture, pause, envoi et erreur | PENDING |
| Appels audio | Lancement, réception, autorisations et fin | PENDING |
| Appels vidéo | Lancement, réception, caméra, autorisations et fin | PENDING |

Cette matrice prépare E06 et n’autorise aucune modification fonctionnelle supplémentaire.

### P0 — Programme directeur UX/UI et architecture — SYNCHRONISÉ / PENDING
Le programme directeur v1.0 est synchronisé depuis `infolefilodlma-oss/Echo-Android`, branche `pilotage-echo`, commit `83e025269f4c7402d82b1024ec306b9f2365e9c1`, blob `96c2ca6320dbc4b7eb9aa3cc0cb6a1fca2448b18`. Copie VPS : `/home/philippea/lefil-echo-pilotage/ECHO-PLAN-AMELIORATION-UX-UI-ANDROID.md`, SHA-256 `145a6cfe0d3d7b4df59255c4947ee07d581e2bc2d7b8d89df338f04c8dd4d7ca`. La version v0.4 est conservée séparément. La section 17.E est exécutée : P0 documentaire terminé ; E06 reste à prouver sur smartphone ; les rapprochements UXA-12 disponibles sont techniques et agrégés, sans preuve d’identité interservice ni de visibilité complète de l’annuaire Synapse. Aucun changement applicatif, compte, permission, LDAP, SSO ou build n’est autorisé par cette capitalisation.

### DEV-002 — Feuille de route — VALIDATED

E05.07 design system et conception ergonomique ; E05.08 landing responsive ; E05.09 accueil et connexion Android ; E05.10 harmonisation graphique ; E05.11 améliorations issues des références ; E06 recette fonctionnelle complète ; E07 installation, distribution et mises à jour multiplateformes ; E08 harmonisation finale. Cette feuille de route ne vaut pas autorisation d’exécution simultanée.

### QA-001 — Protocole permanent — PROTECTED

Pour chaque intervention, l’agent MUST : lire ce référentiel et `CLAUDE.md` intégralement ; identifier acquis et chantier autorisé ; examiner l’état et les points d’injection ; consulter la documentation pertinente ; définir l’état cible et le différentiel minimal ; appliquer les spécifications non interprétatives ; préparer sauvegarde et rollback ; appliquer SDD et ATDD ; contrôler le code produit ; effectuer une auto-attaque effective ; contrôler régressions et critères ; soumettre les changements au contrôle indépendant avant fabrication/déploiement ; produire les preuves ; capitaliser après validation.

L’agent MUST NOT transformer GitHub Actions en boucle de découverte répétitive des erreurs et MUST NOT considérer son propre compte rendu comme une validation indépendante.

### QA-002 — Protocole anti-moulinage — VALIDATED / PROTECTED

- MUST exploiter prioritairement les informations, rapports, preuves et résultats déjà acquis.
- MUST NOT recommencer une recherche ou un diagnostic déjà validé, sauf changement d’état démontré affectant le chantier.
- MUST limiter les vérifications aux éléments indispensables à l’objectif autorisé.
- MUST NOT engager d’exploration générale du code.
- MUST identifier la cause d’un échec avant de changer de méthode.
- MUST arrêter les opérations dès satisfaction des critères d’acceptation.
- MUST produire uniquement les preuves nécessaires au contrôle du pilotage.
- Le pilotage MUST fournir à Codex les solutions techniques et les informations déjà disponibles.
- MUST NOT déléguer à Codex une recherche déjà effectuée par le pilotage.
- MUST préserver la qualité des contrôles, la sécurité et les garanties anti-régression.

### REL-001 — Fabrication et distribution — PROTECTED

Aucun Gradle, émulateur ou compilation Android ne doit être exécuté sur le VPS. La fabrication est contrôlée sur GitHub. Les APK ARM64 servent aux recettes du smartphone actuel ; la distribution Android de référence se fait via GitHub Releases. Atrium MUST NOT être utilisé comme hébergeur permanent des APK Écho. Signatures, identifiants et sessions MUST être préservés. Les liens et empreintes MUST être vérifiés. Les versions debug de recette MUST être distinguées des versions de production.

### SEC-001 — Secrets et exposition — PROTECTED

Le référentiel MUST ne contenir aucun secret ni identifiant sensible. Le maître VPS MUST rester hors de toute arborescence Web publique. Aucune information manquante ne doit être inventée.

### DOC-004 — Registres permanents — VALIDATED

Le référentiel conserve les décisions datées, acquis sanctuarisés, points d’injection, références documentaires, anomalies, corrections, résultats ATDD, versions/commits, sauvegardes/rollback, chantiers en cours et questions à arbitrer. Les statuts sont VALIDATED, VERIFIED, PROPOSED, PENDING, REJECTED et PROTECTED.

### DOC-005 — Critères d’acceptation — VERIFIED / PENDING

AC-001 contenu précédent préservé ; AC-002 français et anglais complets ; AC-003 identifiants correspondants ; AC-004 équivalence sémantique ; AC-005 statuts explicites ; AC-006 référence dans `CLAUDE.md` ; AC-007 SHA-256 maître/GitHub concordants ; AC-008 aucune modification applicative ; AC-009 aucune compilation ; AC-010 aucun secret exposé. Les contrôles AC-001 à AC-005 sont couverts par ce document ; AC-006 à AC-010 sont à vérifier à la clôture de cette création.

### DOC-006 — Historique initial — VERIFIED

2026-12-03, version 1.0.0 : création du référentiel maître bilingue et de son miroir GitHub. Origine : décision explicite du responsable du projet dans la mission de création documentaire. Statut : VALIDATED pour les décisions fournies ; PROPOSED/PENDING conservé lorsque la validation n’était pas démontrée.

2026-12-03, version 1.0.1 : ajout exclusif de QA-002 dans les deux langues, protocole anti-moulinage. Origine : décision explicite du responsable du projet. Statut : VALIDATED / PROTECTED.

2026-12-03, version 1.0.3 : capitalisation bilingue des références prioritaires DEV-001 et des exigences de traçabilité E05.11. Origine : décision explicite du responsable du projet. Statut : VALIDATED / PROTECTED.

### DOC-007 — Questions restant à arbitrer — PENDING

Les dimensions et composants définitifs, la validation éditoriale des sources sur l’origine du nom, la recette fonctionnelle complète de la messagerie et les validations multiplateformes restent à arbitrer ou démontrer dans leurs chantiers respectifs.

### DOC-008 — Contenus éditoriaux source — VALIDATED / PROTECTED

Le fichier permanent `/home/philippea/lefil-echo-pilotage/ECHO-CONTENUS-EDITORIAUX.md` MUST conserver intégralement le contenu source fourni par le responsable du projet concernant l’origine du nom Écho et la charte de la messagerie ouverte à tous. La landing page de recette MUST reprendre ce contenu sans invention ni reformulation arbitraire. Le fichier MUST rester hors des arborescences Web publiques et être synchronisé avec le miroir documentaire GitHub.

## English part — normative requirements

This English part is a complete semantic mirror of the French part. In case of discrepancy, the French part prevails. MUST, MUST NOT, SHOULD and MAY have the RFC 2119/RFC 8174 meaning.

### DOC-001 — Single source of truth — PROTECTED

This file MUST be the single source of truth for Écho design, architecture, development, control and evolution. It MUST remain outside publicly served Web trees. The GitHub copy MUST be identical to the master; any divergence MUST be reported and the VPS master prevails.

### DOC-002 — Mandatory preliminary reading — PROTECTED

Every agent working on Écho, including ChatGPT, Codex, Claude Code and any future agent, MUST read this complete reference and all applicable permanent instructions before making changes. A summary does not replace the complete reading.

### DOC-003 — Document control — VALIDATED

Every update MUST include a version number, date, modified identifiers, rationale, decision origin, history and validation status. Previous decisions MUST remain accessible; no decision may be silently removed.

### GOV-001 — Responsibilities — VALIDATED

The project owner is the user, who owns the vision, directions and final approvals. ChatGPT provides design direction, architecture, documentary research, technical steering and independent control. Codex performs technical implementation within the defined contractual scope. Codex MUST NOT make any unapproved graphic, UX, editorial or architectural decision.

### GOV-002 — Permanent professional skills — VALIDATED

The steering process uses eight distinct skills: senior Product Designer; UX Researcher; senior UX/UI Designer; digital accessibility expert; senior software architect; senior Web and Android developer; QA engineer and code auditor; DevOps engineer. Design, implementation and control are distinct functions.

### GOV-003 — Authority hierarchy — VALIDATED

Authority is ordered as follows: (1) explicit project-owner decisions; (2) this approved master reference; (3) contractual specifications of the authorized work package; (4) permanent `CLAUDE.md` instructions; (5) technical documentation and existing source code. In a conflict, only the affected operation MUST be suspended, the conflict precisely reported and the existing state preserved.

### ARC-001 — Multi-environment product — VALIDATED

Écho is one messaging product accessible from Windows PC, Mac, Android, iPhone/iPad and Web browsers. Technical methods for each environment MUST be defined and approved separately. An unvalidated application or feature MUST NOT be presented as available.

### WEB-001 — Public landing page — VALIDATED

The target address is `https://echo.le-fil.net`. One responsive landing page MUST centralize the complete Écho presentation for computers, smartphones and tablets, using Agora/Atrium as structural and visual references. The common top bar MUST contain the Le Fil logo, information “?” button, “Sign in” and “Join”. The Écho logo is at the top of the presentation. Both actions MUST use the existing native sign-in and registration flows, without a redundant second public page. Direct access to conversations MUST be preserved when a session is active.

### WEB-002 — Independent installation page — VALIDATED

The landing page shows device pictograms and one “Install Écho” button. That button leads to an independent page offering Windows, Mac, Android and iPhone/iPad. Detailed installation instructions MUST NOT be embedded in the landing page.

### ARC-002 — Installed applications — VALIDATED

The installed-app home MUST remain simple and include the Écho logo, explicit identification as open-to-all messaging, “Exchange freely with privacy”, “Sign in”, “Create an account” and “About Écho”. “About Écho” links to `https://echo.le-fil.net`. Editorial content MUST NOT be duplicated in applications. After authentication, subsequent openings MUST go directly to conversations while the session remains valid.

### UX-001 — Editorial reference — VALIDATED

Écho is messaging made available to everyone by Le Fil, an association initiative carried by a few Pilgrims of Arès from France. Le Fil develops independent digital services in a spirit of universality and sharing, respecting everyone’s freedom and convictions. Écho is for Pilgrims of Arès and for other people, believers or non-believers.

### UX-002 — Digital emancipation — VALIDATED

The reference text is: “Digital giants capture our attention, exploit our data and reduce our autonomy. We chose to offer an alternative to these services, to stop depending on them and gradually regain control of our digital uses. Free, ethical and privacy-respecting alternatives exist. Écho is one of them.”

### UX-003 — Technology choices and privacy — VALIDATED

Écho relies on Matrix and Infomaniak. The only two partner buttons are “Discover Matrix” and “Discover Infomaniak”. Existing Écho Web information windows and content MUST be reused. No third partner may be added. The association commitment “Your conversations belong to you” distinguishes Le Fil’s non-surveillance, non-control and non-commercial-exploitation commitment from Matrix’s technical guarantees. No unsupported absolute technical guarantee may be stated.

### UX-004 — Values, charter and name origin — VALIDATED / PENDING

The spirit is universal and open to everyone: as far as possible, love one’s neighbour beyond feelings; forgive offences; seek peace in all circumstances; think with a heart free of prejudice. These values impose no belief. Existing content about the spiritual and metaphysical origin of the name, the Sign or Revelation of Arès, Michel Potay, existing quotations and the nebula photograph MUST be preserved and centralized without arbitrary rewriting. Full source detail and editorial approval remain PENDING where not demonstrated in current code.

### UI-001 — Permanent visual identity — VALIDATED / PENDING

The font is Poppins and the visual family is Le Fil, Agora and Atrium. The contractual Écho palette is: primary actions `#13016F`, text and pictograms on dark buttons `#FFFFFF`, light lavender-white global background `#FBF8FD`, cards `#FFFFFF`, secondary surfaces `#F3EFF8`, light decorative gradients `#E9E3F3` to `#FBF8FD`, night blue `#060122`, complementary indigos `#0E0151` and `#4008A1`, complementary violet `#3A0A8A`, complementary mauve `#290C41`, and orange accent `#F58220`. Mauve MUST NOT become dominant. The official logo is `https://le-fil.net/wp-content/uploads/2026/12/file_000000005ea081f49d452a67f0a2c3ec-1.png`; its outer transparency, blue-purple circle, light rim and original proportions MUST be preserved and it MUST NOT be retouched. The original background is `https://le-fil.net/wp-content/uploads/2026/05/milad-fakurian-Oi_oaJk3qlo-unsplash-scaled_lwsoptimized.webp` and MUST NOT be approximated. Final dimensions, spacing and component values remain PENDING until visual approval. For Android, the palette is capitalized in existing Compound tokens; the authenticated list uses the lavender background, a discreet top gradient and a native ultramarine FAB with a white pictogram. Native dark surfaces are preserved and inherited green decorative gradients are removed. Functional colors, security indicators, avatars, business mechanisms, initial home, landing page, logos, Poppins and conversation bubbles are outside this harmonization.

### AND-001 — Protected Android baseline — PROTECTED / VERIFIED

The test version is E05.06.02 ARM64. The application baseline is commit `40d72a5cc7e742bceb80ad094e2945adf28eab33`, subject to documented later evolution. Verified acquisitions are installation, opening, Matrix connection, authentication, conversations, settings, new logo, Poppins, ARM64 build and GitHub download confirmed by the user. ARM64 APK size: 178579250 bytes. The native Element X Android fork MUST be retained. PWA, TWA or WebView substitution is REJECTED. Validated connection is not full messaging validation.

### AND-002 — Android UX audit — PROPOSED / PENDING

The recorded work includes identifying Écho as messaging; balancing the home; grouping sign-in/registration; removing truncation; fixing contrast; adding About; preserving manual and QR sign-in; simplifying technical wording; reviewing registration and recovery; identifying Compound; replacing inherited green accents without changing functional colors; ensuring Poppins; fixing conversation green gradient/buttons; clarifying navigation and icons; preserving personal avatars; reviewing developer/experimental settings and system-bar overlap; examining rooms, groups and Element Call. None is authorization to implement without explicit approval.

### DEV-001 — Technical references — VALIDATED

Mandatory references are Element X Android, Tchap X and PR #59, Twake Chat, SchildiChat Next, Signal, Agora and Atrium. Direct Element X Android forks, especially Tchap X and SchildiChat Next, have absolute priority. Their relevant commits, fixes, pull requests and native mechanisms MUST be used first.

Tchap X MUST be capitalized for the elements already identified: PR #59, Compound, FeatureFlags, application customization, menus and build mechanisms. SchildiChat Next MUST be capitalized for existing studies on conversation customization and ergonomics. Twake Chat is a complementary reference for user journeys; its Flutter architecture MUST NOT be directly transposed without demonstrated study and compatibility. Signal is exclusively a visual and ergonomic reference, never a technical reference.

For E05.11, every improvement MUST be linked to a verifiable source, an existing integration point, demonstrated compatibility and anti-regression criteria. Previous studies MUST be preserved. Demonstrated acquisitions MUST be distinguished from leads still requiring study; missing references MUST NOT be invented.

### E05.09–E05.11 — Android consolidation — VERIFIED / PENDING

The Android programme is published on `audit-e05-10-01` with the corresponding French register above. The listed SHAs are Git Android SHAs, not functional-recipe evidence. Static controls were performed without compilation; E06 recipes remain pending.

### E06 — Functional acceptance matrix — PENDING

The E06 matrix covers the AND-002 journeys: registration, account recovery, private conversations, groups, notifications, attachments, voice messages, audio calls and video calls. Each journey remains PENDING until independently tested and evidenced. This documentation entry authorizes no additional functional change.

### P0 — UX/UI and architecture director programme — SYNCHRONIZED / PENDING
Programme v1.0 synchronized from `infolefilodlma-oss/Echo-Android`, branch `pilotage-echo`, commit `83e025269f4c7402d82b1024ec306b9f2365e9c1`, blob `96c2ca6320dbc4b7eb9aa3cc0cb6a1fca2448b18`. VPS copy: `/home/philippea/lefil-echo-pilotage/ECHO-PLAN-AMELIORATION-UX-UI-ANDROID.md`, SHA-256 `145a6cfe0d3d7b4df59255c4947ee07d581e2bc2d7b8d89df338f04c8dd4d7ca`. Version v0.4 is preserved separately. Section 17.E is executed: documentary P0 complete; E06 still requires smartphone evidence; available UXA-12 matches are technical and aggregated, with no proven cross-service identity or complete Synapse directory visibility. This capitalization authorizes no application, account, permission, LDAP, SSO or build change.

### DEV-002 — Roadmap — VALIDATED

E05.07 design system and consolidated UX; E05.08 responsive public landing page; E05.09 Android home and sign-in; E05.10 cross-platform visual harmonization; E05.11 improvements from studied references; E06 complete functional acceptance; E07 multiplatform installation, distribution and updates; E08 final harmonization. This roadmap is not authorization to execute all work packages concurrently.

### QA-001 — Permanent protocol — PROTECTED

For every intervention, the agent MUST read this reference and `CLAUDE.md` completely; identify protected baselines and authorized work; inspect current state and injection points; use relevant documentation; define target state and minimal diff; apply non-interpretive specifications; prepare targeted backup and verified rollback; apply SDD and ATDD; inspect produced code; perform effective adversarial self-review; check regressions and acceptance criteria; submit changes to independent control before build/deployment; produce evidence; and capitalize results after approval. The agent MUST NOT turn GitHub Actions into a repetitive error-discovery loop and MUST NOT treat its own report as independent validation.

### QA-002 — Anti-waste protocol — VALIDATED / PROTECTED

- MUST prioritize previously acquired information, reports, evidence and results.
- MUST NOT repeat validated research or diagnostics unless a demonstrated state change affects the authorized work.
- MUST limit checks to those strictly necessary for the authorized objective.
- MUST NOT perform broad codebase exploration.
- MUST identify the cause of a failure before changing methods.
- MUST stop operations once the acceptance criteria are satisfied.
- MUST produce only the evidence required for project oversight.
- Project oversight MUST provide Codex with available technical solutions and previously acquired information.
- MUST NOT delegate research already completed by project oversight to Codex.
- MUST preserve verification quality, security and regression prevention safeguards.

### REL-001 — Build and distribution — PROTECTED

No Gradle, emulator or Android build may run on the VPS. Builds are controlled on GitHub. ARM64 APKs serve current-smartphone acceptance; reference Android distribution is through GitHub Releases. Atrium MUST NOT be the permanent host for Écho APKs. Signatures, identifiers and sessions MUST be preserved. Download links and hashes MUST be checked. Debug acceptance versions MUST be distinguished from production versions.

### SEC-001 — Secrets and exposure — PROTECTED

The reference MUST contain no secret or sensitive identifier. The VPS master MUST remain outside publicly served Web trees. Missing information MUST NOT be invented.

### DOC-004 — Permanent registers — VALIDATED

The reference retains dated decisions, protected baselines, verified injection points, documentary references, findings, fixes, ATDD results, versions/commits, backups/rollback, active work packages and open questions. Statuses are VALIDATED, VERIFIED, PROPOSED, PENDING, REJECTED and PROTECTED.

### DOC-005 — Acceptance criteria — VERIFIED / PENDING

AC-001 previous content preserved; AC-002 complete French and English; AC-003 matching identifiers; AC-004 semantic equivalence; AC-005 explicit statuses; AC-006 `CLAUDE.md` reference; AC-007 matching VPS/GitHub SHA-256; AC-008 no application changes; AC-009 no build; AC-010 no exposed secret. AC-001 through AC-005 are covered by this document; AC-006 through AC-010 are checked at creation closure.

### DOC-006 — Initial history — VERIFIED

2026-12-03, version 1.0.0: creation of the bilingual master reference and its GitHub mirror. Origin: explicit project-owner decision in the documentation-creation mission. Status: VALIDATED for supplied decisions; PROPOSED/PENDING retained where validation was not demonstrated.

2026-12-03, version 1.0.1: exclusive addition of QA-002 in French and English, the anti-waste protocol. Origin: explicit project-owner decision. Status: VALIDATED / PROTECTED.

2026-12-03, version 1.0.3: bilingual capitalization of prioritized DEV-001 references and E05.11 traceability requirements. Origin: explicit project-owner decision. Status: VALIDATED / PROTECTED.

### DOC-007 — Open questions — PENDING

Final dimensions and components, editorial validation of name-origin sources, complete messaging acceptance and multiplatform validations remain to be decided or demonstrated in their respective work packages.

### DOC-008 — Source editorial content — VALIDATED / PROTECTED

The permanent file `/home/philippea/lefil-echo-pilotage/ECHO-CONTENUS-EDITORIAUX.md` MUST preserve in full the source content supplied by the project owner concerning the origin of the name Écho and the charter of the open-to-all messenger. The recipe landing page MUST reproduce this content without invention or arbitrary rewriting. The file MUST remain outside publicly served Web trees and MUST be synchronized with the GitHub documentation mirror.

### DOC-009 — Programme directeur v1.1 — VALIDATED / PROTECTED

Le programme directeur v1.1 est la feuille de route opérationnelle unique. Sa lecture intégrale, ainsi que celle du présent référentiel, de la RTM, de `CLAUDE.md` et d’`AGENTS.md`, est obligatoire avant toute intervention. Toute mission doit identifier le lot, l’exigence UXA, les acquis protégés, le différentiel minimal et les critères de clôture. La maintenance est incrémentale ; aucune extension de périmètre, reconstruction fonctionnelle ou remise à niveau générale des tests historiques Element X n’est autorisée sans décision explicite. Les contrôles préalables portent sur les symboles, signatures, ressources, dépendances, appelants et tâches réellement disponibles. La RTM des seize UXA, le verrou qualité, les deux emplacements exclusifs de « Soutenir Le Fil », UXA-05, UXA-12 et l’anti-moulinage sont protégés. Aucun Gradle ni émulateur ne s’exécute sur le VPS. Les copies antérieures sont sauvegardées et toute synchronisation VPS/GitHub est prouvée par SHA-256.

### DOC-009 — Director programme v1.1 — VALIDATED / PROTECTED

The v1.1 director programme is the single operational roadmap. Its complete reading, together with this master reference, the RTM, `CLAUDE.md` and `AGENTS.md`, is mandatory before any intervention. Each mission must identify the lot, UXA requirement, protected acquisitions, minimal differential and closure criteria. Maintenance is incremental; no scope extension, functional reconstruction or general upgrade of historical Element X tests is authorized without an explicit decision. Preliminary controls cover actual symbols, signatures, resources, dependencies, callers and available tasks. The sixteen-UXA RTM, quality lock, the two exclusive “Support Le Fil” locations, UXA-05, UXA-12 and anti-looping rules are protected. No Gradle or emulator runs on the VPS. Previous copies are backed up and every VPS/GitHub synchronization is evidenced by SHA-256.

### REL-002 — E09.02 recette Android ARM64 — VERIFIED / PENDING FUNCTIONAL RECIPE

2026-12-04 : fabrication GitHub `47297464876`, SHA source `44d4217236b543a8449aad2d07d2966328fe4ae0`. APK `net.lefil.echo.debug`, version `26.11.1`, versionCode `202611012`, ABI `arm64-v8a`, taille `178602866` octets, SHA-256 `caa8abca25268eed442317049196aa1caf5fd07359d3f8d67a10c3fd6bde3bcb`. `apksigner` officiel Build Tools r35 : v2 valide, certificat signataire SHA-256 `b0b051dc565c812fe17f6f3e945b4d79047123ab0da61286769eb2949197130e`, identique à E09.01ter. Téléchargement depuis GitHub Releases vérifié avec le même SHA. Release de recette : `https://github.com/infolefilodlma-oss/Echo-Android/releases/tag/e09.02-recette`; lien direct : `https://github.com/infolefilodlma-oss/Echo-Android/releases/download/e09.02-recette/app-gplay-arm64-v8a-debug.apk`. Cette preuve ne vaut pas recette fonctionnelle E06/E07/E08 ni validation définitive aux adhérents.

### REL-002 — E09.02 Android ARM64 test delivery — VERIFIED / FUNCTIONAL RECIPE PENDING

2026-12-04: GitHub build `47297464876`, source SHA `44d4217236b543a8449aad2d07d2966328fe4ae0`. APK `net.lefil.echo.debug`, version `26.11.1`, versionCode `202611012`, ABI `arm64-v8a`, size `178602866` bytes, SHA-256 `caa8abca25268eed442317049196aa1caf5fd07359d3f8d67a10c3fd6bde3bcb`. Official Build Tools r35 `apksigner`: v2 valid, signer certificate SHA-256 `b0b051dc565c812fe17f6f3e945b4d79047123ab0da61286769eb2949197130e`, identical to E09.01ter. GitHub Releases download was verified with the same SHA. Test release: `https://github.com/infolefilodlma-oss/Echo-Android/releases/tag/e09.02-recette`; direct link: `https://github.com/infolefilodlma-oss/Echo-Android/releases/download/e09.02-recette/app-gplay-arm64-v8a-debug.apk`. This evidence is not the E06/E07/E08 functional recipe nor final distribution approval.

### REL-003 — E09.03 recette Android ARM64 — VERIFIED / FUNCTIONAL RECIPE PENDING

2026-12-04 : fabrication GitHub `47305196521`, SHA source `451b8a00551e24771c9633160896cb2f95979b3b`. APK `net.lefil.echo.debug`, version `26.11.1`, versionCode `202611012`, ABI `arm64-v8a`, taille `178602866` octets, SHA-256 `515da005d322a7d2026f6b5a17858d3d4d7a400d42a1223297531685e34f7e72`. Build Tools officiels r35 `apksigner` : v2 valide, certificat signataire SHA-256 `b0b051dc565c812fe17f6f3e945b4d79047123ab0da61286769eb2949197130e`, compatible avec E09.01ter. Téléchargement GitHub Releases vérifié avec le même SHA. Release : `https://github.com/infolefilodlma-oss/Echo-Android/releases/tag/e09.03-recette`; lien direct : `https://github.com/infolefilodlma-oss/Echo-Android/releases/download/e09.03-recette/app-gplay-arm64-v8a-debug.apk`. Cette preuve ne vaut pas recette fonctionnelle E06/E07/E08 ni validation définitive aux adhérents.

### REL-003 — E09.03 Android ARM64 test delivery — VERIFIED / FUNCTIONAL RECIPE PENDING

2026-12-04: GitHub build `47305196521`, source SHA `451b8a00551e24771c9633160896cb2f95979b3b`. APK `net.lefil.echo.debug`, version `26.11.1`, versionCode `202611012`, ABI `arm64-v8a`, size `178602866` bytes, SHA-256 `515da005d322a7d2026f6b5a17858d3d4d7a400d42a1223297531685e34f7e72`. Official Build Tools r35 `apksigner`: v2 valid, signer certificate SHA-256 `b0b051dc565c812fe17f6f3e945b4d79047123ab0da61286769eb2949197130e`, compatible with E09.01ter. GitHub Releases download was verified with the same SHA. Release: `https://github.com/infolefilodlma-oss/Echo-Android/releases/tag/e09.03-recette`; direct link: `https://github.com/infolefilodlma-oss/Echo-Android/releases/download/e09.03-recette/app-gplay-arm64-v8a-debug.apk`. This evidence is not the E06/E07/E08 functional recipe nor final distribution approval.

### DOC-010 — Référence sanctuarisée E09.03 — VERIFIED / PROTECTED

E09.03 est la base Android acceptée de maintenance évolutive : source `451b8a00551e24771c9633160896cb2f95979b3b`, validation `47304245102`, fabrication `47305196521`, APK ARM64 `net.lefil.echo.debug` version `26.11.1` / versionCode `202611012`, SHA-256 `515da005d322a7d2026f6b5a17858d3d4d7a400d42a1223297531685e34f7e72`, certificat `b0b051dc565c812fe17f6f3e945b4d79047123ab0da61286769eb2949197130e`. Les corrections UXA-02/UXA-14 acceptées, la signature et la procédure complète de fabrication, vérification Build Tools r35/apksigner, publication et téléchargement sont protégées. Les recettes fonctionnelles E06/E07/E08 non exécutées, UXA-05, UXA-09, UXA-10, UXA-12, UXA-15 et UXA-16 restent distinctes et ouvertes selon la RTM. Toute intervention future doit démontrer un différentiel minimal depuis E09.03 ; aucune recette technique ne clôt une recette fonctionnelle.

### DOC-010 — Sanctuarized E09.03 reference — VERIFIED / PROTECTED

E09.03 is the accepted Android maintenance baseline: source `451b8a00551e24771c9633160896cb2f95979b3b`, validation `47304245102`, build `47305196521`, ARM64 APK `net.lefil.echo.debug` version `26.11.1` / versionCode `202611012`, SHA-256 `515da005d322a7d2026f6b5a17858d3d4d7a400d42a1223297531685e34f7e72`, certificate `b0b051dc565c812fe17f6f3e945b4d79047123ab0da61286769eb2949197130e`. Accepted UXA-02/UXA-14 corrections, signing, and the complete Build Tools r35/apksigner build, verification, publication and download procedure are protected. Unexecuted E06/E07/E08 functional recipes, UXA-05, UXA-09, UXA-10, UXA-12, UXA-15 and UXA-16 remain separate and open under the RTM. Future work must prove a minimal differential from E09.03; technical evidence does not close a functional recipe.

### DOC-011 — Distribution officielle permanente E09.03 — VERIFIED / PROTECTED

La release stable officielle GitHub `e09.03` est désignée Latest et réutilise sans recompilation l’APK E09.03 validée, avec le nom de fichier permanent `app-gplay-arm64-v8a-debug.apk`. L’URL publique permanente à utiliser pour cette référence est : `https://github.com/infolefilodlma-oss/Echo-Android/releases/latest/download/app-gplay-arm64-v8a-debug.apk`. Le téléchargement public a été vérifié ; sa taille est `178602866` octets et son SHA-256 est `515da005d322a7d2026f6b5a17858d3d4d7a400d42a1223297531685e34f7e72`, identique à l’APK locale E09.03. Les releases de recette ne remplacent pas automatiquement cette release officielle ; toute future version validée doit publier explicitement ce même nom de fichier et contrôler l’alias permanent.

### DOC-011 — E09.03 permanent official distribution — VERIFIED / PROTECTED

The official stable GitHub release `e09.03` is marked Latest and reuses the validated E09.03 APK without recompilation, with the permanent filename `app-gplay-arm64-v8a-debug.apk`. The permanent public URL for this baseline is `https://github.com/infolefilodlma-oss/Echo-Android/releases/latest/download/app-gplay-arm64-v8a-debug.apk`. Public download was verified; size is `178602866` bytes and SHA-256 is `515da005d322a7d2026f6b5a17858d3d4d7a400d42a1223297531685e34f7e72`, identical to the local E09.03 APK. Test releases must not automatically replace this official release; every future validated version must explicitly publish the same filename and verify the permanent alias.

### DOC-012 — Versionnement public — VERIFIED / PROTECTED

La présentation publique de la release stable actuelle est « Le Fil Écho — Version 1.0.0 ». E09.03 demeure sa référence technique interne ; le tag technique, l’APK, la signature, le nom de fichier et l’URL permanente restent inchangés. La convention publique est définitive : `1.0.1` pour une correction, `1.1.0` pour une évolution fonctionnelle et `2.0.0` pour une évolution majeure. Cette convention ne modifie pas les identifiants techniques internes.

### DOC-012 — Public versioning — VERIFIED / PROTECTED

The current stable release is publicly presented as “Le Fil Écho — Version 1.0.0”. E09.03 remains its internal technical reference; the technical tag, APK, signature, filename and permanent URL remain unchanged. The public convention is permanent: `1.0.1` for a correction, `1.1.0` for a functional evolution and `2.0.0` for a major evolution. This convention does not change internal technical identifiers.

### DOC-013 — Page officielle d’installation Écho — VERIFIED / PROTECTED

La page indépendante d’installation est publiée à `https://echo.le-fil.net/installation-echo.html`. Elle reprend à l’identique la structure DOM, les cinq sélecteurs Windows/Mac/Android/iPhone/iPad, les cinq panneaux, la modale et les mécanismes JavaScript d’accompagnement Atrium, avec uniquement les adaptations autorisées Écho ; Atrium n’est pas modifié. Le bouton orange « Installer Écho » de la landing effectivement servie (`/accueil/`) est le seul raccordement modifié et pointe vers cette page. Windows et Mac décrivent uniquement l’installation Web réellement disponible ; iPhone/iPad conserve deux panneaux distincts avec les instructions Safari ; Android utilise exclusivement le lien officiel permanent `https://github.com/infolefilodlma-oss/Echo-Android/releases/latest/download/app-gplay-arm64-v8a-debug.apk`, contrôlé publiquement avec le fichier `app-gplay-arm64-v8a-debug.apk`. Le manifeste Element Web existant `/manifest.json` est réutilisé ; son `display` est `standalone` et son `start_url` est `index.html`, ouvrant la messagerie et non la page d’installation. Le logo officiel local déjà servi par Element Web est utilisé pour éviter la dépendance à une URL distante indisponible. La recette Chromium a été exécutée aux largeurs 390, 768 et 1280 px ; les captures sont conservées dans `/home/philippea/backups/echo-e07-installation-20261204T1025/`. SHA-256 de la page servie : `1b96022ca713b0966cb33b6ff4dc767a8b1322c3894c26622a3fb2b9ef0de9b0`. Atrium est resté strictement inchangé, SHA-256 `aa83555522961e01b9d9fda0970114dd71bc39f5d00f3b6816d33a14963c1edd`.

### DOC-013 — Official Écho installation page — VERIFIED / PROTECTED

The independent installation page is published at `https://echo.le-fil.net/installation-echo.html`. It preserves the Atrium DOM structure, five Windows/Mac/Android/iPhone/iPad selectors, five panels, dialog and JavaScript guidance mechanisms, with only the authorized Écho adaptations; Atrium is not modified. The orange “Installer Écho” button in the effectively served landing page (`/accueil/`) is the only changed connection and points to this page. Windows and Mac describe only the available Web installation; iPhone/iPad retain separate panels with Safari instructions; Android uses exclusively the permanent official link `https://github.com/infolefilodlma-oss/Echo-Android/releases/latest/download/app-gplay-arm64-v8a-debug.apk`, publicly checked with the filename `app-gplay-arm64-v8a-debug.apk`. The existing Element Web manifest `/manifest.json` is reused; its `display` is `standalone` and `start_url` is `index.html`, opening the messenger rather than the installation page. The official local logo already served by Element Web is used to avoid dependence on an unavailable remote URL. Chromium checks ran at widths 390, 768 and 1280 px; screenshots are stored in `/home/philippea/backups/echo-e07-installation-20261204T1025/`. Served-page SHA-256: `1b96022ca713b0966cb33b6ff4dc767a8b1322c3894c26622a3fb2b9ef0de9b0`. Atrium remained strictly unchanged, SHA-256 `aa83555522961e01b9d9fda0970114dd71bc39f5d00f3b6816d33a14963c1edd`.

### DOC-014 — Harmonisation chromatique authentifiée E07.01 — VERIFIED / PROTECTED

Dans Element Web 1.12.33, la règle ciblée ajoutée à `custom-logo.css` est `.mx_HomePage_default .mx_HomePage_default_buttons .mx_AccessibleButton { background-color: #13016F !important; }`. Elle couvre exclusivement les trois actions d’accueil « Nouveau message », « Découvrir les salons » et « Créer un groupe ». Aucun remplacement global du vert n’a été effectué : les tokens sémantiques de présence, sécurité, validation, erreur et notification restent ceux du thème Element. Le seul autre différentiel est le query string de `custom-logo.css` dans `index.html` pour éviter un cache obsolète. Sauvegarde et rollback : `/home/philippea/backups/echo-web-e07-01-chromatic-20261204T1045/`. La landing et la page d’installation ont été contrôlées inchangées. Le contrôle visuel d’une session authentifiée réelle reste à effectuer sur un navigateur avec session disponible ; le contrôle CSS statique et la comparaison différentielle sont PASS.

### DOC-014 — Authenticated E07.01 chromatic harmonization — VERIFIED / PROTECTED

In Element Web 1.12.33, the targeted rule added to `custom-logo.css` is `.mx_HomePage_default .mx_HomePage_default_buttons .mx_AccessibleButton { background-color: #13016F !important; }`. It covers only the three Home actions “New message”, “Explore rooms” and “Create a group”. No global green replacement was made: Element semantic tokens for presence, security, validation, errors and notifications remain unchanged. The only other differential is the `custom-logo.css` query string in `index.html` to avoid stale caching. Backup and rollback: `/home/philippea/backups/echo-web-e07-01-chromatic-20261204T1045/`. The landing and installation page were verified unchanged. Visual control of a real authenticated session remains to be performed in a browser with an available session; static CSS control and differential comparison are PASS.

## Initial change log

### E05.08 — Déploiement public — VERIFIED / PARTIAL

2026-12-03, version 1.0.3 : publication de la landing page validée sous `/accueil/`, sans remplacement de l’index natif Element Web. Le lien « À propos » injecté dans les pieds de page d’authentification pointe désormais vers `https://echo.le-fil.net/accueil/`. Les routes natives `#/login`, `#/register`, `#/welcome` et les routes Matrix restent servies par Element Web. Source déployée : `/home/philippea/Echo-landing-version-finale.html`, SHA-256 `a4cb03b63b463b5e6c5fa6e6bc8aad2b50af20ba77c7c6db55c72858f68ca47a`. Sauvegarde ciblée : `/home/philippea/backups/echo-e05-08-deploy-20261203/`. Recette exécutée aux largeurs 390, 768 et 1280 px : PASS pour rendu, Poppins, absence de débordement, liens, fenêtres d’information, diaporama et accueil natif. Accès à une session authentifiée et conversation privée : non démontrable dans le navigateur de recette sans session existante.

2026-12-03, version 1.0.4 : E05.08.01 — remplacement du texte provisoire de la fenêtre « Installer Écho » par le message temporaire validé sur la page `/accueil/`. Le mécanisme `<dialog>` existant, les fenêtres Matrix/Infomaniak, le bouton orange, les graphismes, les contenus, le diaporama et les parcours Element Web sont inchangés. Sauvegarde ciblée : `/home/philippea/backups/echo-e05-08-01-20261203/`. Recette réelle aux largeurs 390, 768 et 1280 px : PASS pour ouverture, texte exact, fermeture avec retour du focus, trois fenêtres successives, absence d’erreur JavaScript et diaporama.

| Version | Date | Scope | Origin | Status |
|---|---|---|---|---|
| 1.0.0 | 2026-12-03 | Initial bilingual master; GOV, ARC, UX, UI, WEB, AND, DEV, QA, REL, SEC, DOC requirements | Project-owner creation request | VALIDATED / PROTECTED |
| 1.0.1 | 2026-12-03 | Added QA-002 in French and English | Project-owner anti-waste protocol request | VALIDATED / PROTECTED |
| 1.0.2 | 2026-12-03 | Added DOC-008 and supplied source editorial content reference in French and English | Project-owner E05.08 content-integration request | VALIDATED / PROTECTED |
| 1.0.3 | 2026-12-03 | Prioritized direct Element X forks and documented E05.11 source, integration, compatibility and anti-regression requirements in French and English | Project-owner E05.11 reference-capitalization request | VALIDATED / PROTECTED |
| 1.0.4 | 2026-12-03 | E08 closure matrix updated through Android SHA `bfee46de3184785f4014acbc9c5ccc62f0246bd9`; E08-A contract test and E08-E local toolbar height reduction recorded; Guide Écho remains deferred pending LWS publication | Project-owner E08 closure request | VALIDATED / PENDING |
| 1.0.5 | 2026-12-03 | Permanent governance reaffirmed; E09 smartphone discrepancies and exhaustive implementation differential recorded; no application correction authorized | Project-owner E09 quality-control request | VALIDATED / PENDING |
| 1.0.6 | 2026-12-03 | E09.03bis: Soutenir Le Fil restricted to the pre-login welcome and authenticated Preferences/Informations locations; RTM decomposed by elementary obligation; UXA-16 specific event grouping remains NON CONFORME because `Groupability.kt` is unchanged and no demonstration exists | Project-owner E09.03bis rectification request | VALIDATED / PENDING |
| 1.0.7 | 2026-12-04 | Programme directeur v1.1: permanent governance, incremental maintenance, technical prechecks, sixteen-UXA exhaustiveness, product decisions, anti-looping and single delivery path; bilingual capitalization | Project-owner v1.1 capitalization request | VALIDATED / PROTECTED |
| 1.0.8 | 2026-12-04 | E09.02 ARM64 test APK delivery, cryptographic verification against E09.01ter, GitHub Release and direct-download evidence | Project-owner E09 delivery request | VERIFIED / PENDING |
| 1.0.9 | 2026-12-04 | E09.03 UXA-02/UXA-14 ARM64 test APK delivery, cryptographic verification, GitHub Release and direct-download evidence | Project-owner E09.03 delivery request | VERIFIED / PENDING |
| 1.1.0 | 2026-12-04 | E09.03 accepted as the sanctuarized Android maintenance baseline; source, APK, signature, procedure and accepted UXA-02/UXA-14 corrections protected; pending functional recipes explicitly separated | Project-owner E09.03 sanctuarization request | VERIFIED / PROTECTED |
| 1.1.1 | 2026-12-04 | E09.03 promoted to official stable Latest release; permanent APK filename and public latest-download URL verified by SHA-256 | Project-owner permanent official distribution request | VERIFIED / PROTECTED |
| 1.1.2 | 2026-12-04 | Official release presentation renamed to Le Fil Écho — Version 1.0.0; public semantic versioning convention capitalized without changing technical identifiers or APK | Project-owner public versioning request | VERIFIED / PROTECTED |
| 1.1.3 | 2026-12-04 | E07 official independent installation page published; landing button connected; Android permanent link and responsive checks at 390/768/1280 documented; Atrium protected unchanged | Project-owner E07 installation-page request | VERIFIED / PROTECTED |
| 1.1.4 | 2026-12-04 | E07.01 authenticated Home actions scoped to Écho primary color #13016F; semantic functional colors preserved; landing and installation protected unchanged | Project-owner E07.01 chromatic harmonization request | VERIFIED / PENDING VISUAL SESSION |

### E08 — Contrôle de clôture contractuel (2026-12-03)

Le rapport exhaustif `E08-CONTROLE-CLOTURE-UXA-20261203.md` actualise exclusivement la matrice UXA-01 à UXA-16 après le contrôle précédent. SHA Android contrôlé : `bfee46de3184785f4014acbc9c5ccc62f0246bd9`, branche `e08-integration-consolidated`. Depuis le contrôle précédent, E08-A ajoute uniquement un test de contrat des tokens typographiques (`a3f584e36b`, `EchoThemeColorsTest.kt`) et E08-E réduit localement la barre flottante d'accueil de 64 dp à 58 dp (`bfee46de31`, `HomeView.kt`, `HomeBottomBar`), avec cibles tactiles de 48 dp et ombre de 4 dp préservées.

Les validations runtime, visuelles, accessibilité et smartphone ne sont pas déclarées réussies sans preuve d'exécution. Le Guide Écho demeure différé jusqu'à publication LWS vérifiée. La présente mise à jour est synchronisée depuis le maître VPS vers le miroir documentaire GitHub.

### Gouvernance permanente E09 / Permanent E09 governance (2026-12-03)

Le responsable du projet décide des orientations et valide les choix de conception. ChatGPT porte conjointement les responsabilités de Product Designer senior UX/UI, d'Architecte logiciel senior et d'Ingénieur QA senior : usages et parcours, faisabilité et architecture native, puis conformité, stratégie de tests et contrôle indépendant. Codex exécute les spécifications validées et ne substitue aucune décision de conception autonome.

Chaque intervention suit SDD/ATDD, état actuel/cible/différentiel exhaustif, réutilisation prioritaire d'Element X et des adaptations Tchap X compatibles, sauvegarde ciblée, rollback vérifiable, auto-attaque critique, anti-régression et publication des preuves. Une modification de code ou une compilation ne constitue pas une preuve de conformité d'interface. Les futures corrections E09 sont interdites avant validation du différentiel consolidé ; elles seront groupées en une réalisation puis une fabrication GitHub Actions consolidée, avec distribution GitHub Releases uniquement.

The project owner decides direction and validates design choices. ChatGPT jointly acts as senior Product Designer, senior Software Architect and senior QA Engineer. Codex executes validated specifications and must not introduce independent design decisions. Every intervention follows SDD/ATDD, current/target state and exhaustive differential, native Element X/Tchap X reuse, targeted backup, verifiable rollback, critical self-attack, regression controls and published evidence. Code changes or compilation alone are not UI-conformance evidence. No E09 application correction is authorized before validation of the consolidated differential.

E09 smartphone evidence records remaining discrepancies in the welcome screen and preferences. The effective resources and rendering symbols are documented in `E09-CONTROLE-DIFFERENTIEL-CONFORMITE.md`; no application code is changed by this capitalization.

E09.03bis rectifies the support-link perimeter: `https://le-fil.net/soutenir.html` is exposed only before authentication from `OnBoardingNode` and after authentication from `PreferencesRootNode`, in the Information section. No conversation-menu entry is permitted. The Android RTM `E09-RTM-CONTRACTUEL.md` distinguishes elementary obligations that are statically integrated from those still requiring execution proof; native preservation is not treated as contract satisfaction. UXA-16 remains NON CONFORME for the requested creation/name/description/avatar grouping because `Groupability.kt` is unchanged and the specific grouping has not been demonstrated.

E09.03bis rectifie le périmètre du soutien : `https://le-fil.net/soutenir.html` est exposé uniquement avant authentification depuis `OnBoardingNode` et après authentification depuis `PreferencesRootNode`, dans la section Informations. Aucun accès n'est autorisé dans le menu des conversations. La RTM Android `E09-RTM-CONTRACTUEL.md` distingue les obligations élémentaires intégrées statiquement de celles dont la preuve d'exécution reste à produire ; la seule conservation d'un mécanisme natif ne vaut pas satisfaction contractuelle. UXA-16 reste NON CONFORME pour le regroupement demandé création/nom/description/avatar, car `Groupability.kt` est inchangé et ce regroupement spécifique n'est pas démontré.
