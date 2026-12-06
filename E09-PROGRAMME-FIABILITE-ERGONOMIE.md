# Programme E09 — Écho Android
Référence normative : https://github.com/infolefilodlma-oss/LeFil-Identite-Visuelle/blob/main/PROTOCOLE-MODIFICATIONS.md — v2.1, blob c583ba2471c0af72f6591d873b91b7570d7f57f3.
Référence de recette : 0116de363b77887d5cf8ce202ecbe58c302a7f4c, run 47669343637. Ne pas supposer main équivalente.
Responsabilité : architecte Matrix/Android, UX/UI et QA. Étude technique par le pilote avant délégation.
## Programme
- E09.01 P0 : notification reçue seulement à l'ouverture. Vérifier permission, canal, pusher Matrix, passerelle, FCM, configuration du package et réception arrière-plan. Tester application en arrière-plan et fermée normalement, écran verrouillé. Distinguer arrêt forcé. 
- E09.02 P0 : messages auparavant lisibles devenus en attente de clé. Étudier persistance crypto, session, sauvegarde et récupération des clés. Aucun effacement ni désactivation du chiffrement.
- E09.03 : étudier Twake Chat et autres clients Matrix déjà étudiés, ainsi que les correctifs Element X. Identifier sources, licences, commits, compatibilité et points d'intégration exacts. Ne pas abandonner une piste sans conclusion motivée.
- E09.04 : ergonomie inspirée de WhatsApp et Telegram : bulles adaptatives plus larges, marges et interlignage, Poppins, rendu texte enrichi, horodatage, regroupement, événements techniques. Vérifier si le message monospace est un bloc de code intentionnel. Mesurer les rendus.
- E09.05 : nom convivial des participants et identité publique Réseau Le Fil. Vérifier orthographe du domaine validé et identifiants réels; ne pas falsifier les MXID ni migrer les comptes sans autorisation.
- E09.06 : logo rond sans déformation sur accueil/connexion, élimination du vert résiduel, équilibre des écrans. Préserver icône launcher validée.
- E09.07 : conserver contacts, conversations, session, signature et acquis; vérifier compatibilité de mise à jour (écart de package à clarifier). Une fabrication consolidée après validation des corrections, recette publique distincte puis promotion autorisée.
## Portes
Pour chaque jalon : preuve du défaut, sources développeurs, fichiers et symboles exacts, faisabilité, diff minimal, tests et preuve. Aucun ordre de correction avant étude. Aucun build prématuré. État initial : anomalies constatées, causes non démontrées. 

## E09.08 — Cohérence des contacts et identités (P0)
Recette utilisateur : identité de la radio affichée deux fois; Denis, expéditeur d'un message reçu, absent de Personnes. Étudier les sources du carnet, participants aux salons directs, contacts locaux, annuaire Matrix, identifiants canoniques, déduplication et rafraîchissement. Distinguer doublon d'affichage et comptes distincts; aucune fusion ni suppression de comptes. Comparer les mécanismes existants de Twake Chat et Element X. Critères : un contact par identité réelle, correspondants des conversations directes accessibles dans Personnes selon la règle fonctionnelle attendue, mise à jour après réception, conservation des contacts et conversations existants. Causes et points d'intégration non démontrés. Étude avant correction; aucune compilation séparée.

## Décision de priorité — identité réseau (6 décembre)
E09.05 devient le premier chantier à traiter, sur décision de Philippe. Référence du 5 décembre : reseau.le-fil.net identité publique, talk.le-fil.net serveur technique Matrix, YunoHost référentiel des identités. Vérifier en lecture seule l'état réellement déployé, server_name Synapse, MXID existants, découverte Matrix, configuration Android et PC, sources de contacts et affichages. Distinguer identité réelle, domaine de connexion et libellé public. Identifier les points d'intégration et la faisabilité avant modification. Ne pas falsifier les MXID, changer server_name, migrer les comptes, toucher DNS/LDAP/SSO ni perdre les conversations ou clés sans autorisation. Contrôler la cohérence des deux clients et du référentiel. Les autres jalons restent ouverts; aucune fabrication avant validation technique.
