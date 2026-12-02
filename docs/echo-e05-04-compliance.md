# Écho Android — référentiel de conformité E05.04

Ce référentiel est dérivé des acquis présents dans `/home/philippea/lefil-echo-pilotage/` et des fichiers du dépôt Android. Il distingue les contrôles statiques démontrés des validations qui nécessitent une exécution réelle de l'application.

| Exigence | Source contractuelle | Implémentation Android actuelle | Différentiel / correctif | Test associé |
|---|---|---|---|---|
| Identifiant Écho | `config.json.visual-work`, configuration Web active | `BuildTimeConfig.APPLICATION_ID = net.lefil.echo` | Aucun | Contrôle CI exact |
| Nom Écho | `config.json.visual-work` (`brand: Echo`) et acquis E03 | `APPLICATION_NAME`, noms de production et bureau, ressource de variante | Le suffixe `dbg` a été supprimé | Contrôle CI exact |
| Logo Écho | `echo-visual-reference.sha256` et `/var/www/element/img/logo-fil-echo-round-transparent.png` | Ressources du module `appicon/element` dérivées de l'original ; fond Echo ajouté | Correctif réalisé, empreinte source conservée | Contrôle CI SHA-256 et présence des mipmaps |
| Lien mobile Écho | Configuration Android existante | `ELEMENT_MOBILE_LINK_PATH = /echo/` | Aucun | Contrôle CI exact |
| Homeserver / connexion | `config.json.visual-work` (`https://talk.le-fil.net`) | Le parcours Element X reste natif et générique ; aucune configuration Android dédiée du homeserver n'est démontrée dans le dépôt | Compatibilité et parcours réels à valider manuellement ; aucun changement inventé | Validation installée, hors contrôle statique |
| Typographie et CSS Web | `custom-logo.css.welcome-mobile-final.work` | Aucun équivalent Android démontré dans les fichiers actuels | Écart non corrigé dans cette intervention | Capture Android requise |
| Traductions et simplifications Web | surcharge `custom_translations_url` et rapports E03 | Aucune équivalence Android complète démontrée | Écart à documenter, sans suppression silencieuse | Revue écran par écran requise |
| Sécurité et chiffrement | rapports E04 et mécanismes Matrix existants | Mécanismes natifs Element X conservés | Fonctionnement réel non déduit d'une compilation | Recette avec deux comptes requise |

## Garde de publication

La compilation et les contrôles statiques ne suffisent pas à déclarer l'APK conforme. La publication comme version conforme exige en plus les captures et la recette fonctionnelle Android, notamment connexion au homeserver Écho, échanges chiffrés et vérification des parcours. Toute ligne non démontrée reste bloquante.

Référence graphique contrôlée : `cc9050be4eebceb80b7c52818b9dbff7b5ef69ab20d40d148f40413aec59dba2`.
