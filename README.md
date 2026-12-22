 TPPressing

Projet de gestion de pressing réalisé en Java avec Florian Courcenet à la fin du 1er semestre à l'EPF.

. À propos du projet
L'idée était de créer une petite application en ligne de commande pour gérer le fonctionnement d'un pressing : suivre les clients, enregistrer les dépôts et calculer les prestations. On s'en est aussi servi pour mettre en pratique la programmation orientée objet vue en cours et apprendre à versionner notre code sur GitHub.

. Ce qu'on a mis en place
On a créé des classes pour gérer les clients, les établissements et les dépôts (`Client`, `Etablissement`, `Depot`). Pour les services proposés, on est partis d'une classe abstraite `Prestation` déclinée en trois types (`PrestationStandard`, `PrestationExpress` et `PrestationIntensive`). Les informations des clients sont sauvegardées et relues automatiquement depuis un fichier texte (`FichierClients.txt`).

. Outils utilisés
Le projet est codé en Java sur Apache NetBeans, avec Git et GitHub pour le suivi des versions.
