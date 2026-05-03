# Scénario de tests fonctionnels

## Objectif

Contrôler la navigation principale et les fonctionnalités utilisateur ajoutées : filtrage, favoris, détail et vidéo.

## Préconditions

- API REST démarrée.
- Base distante accessible depuis l'émulateur avec l'URL configurée dans `FormationApi`.
- Au moins trois formations disponibles.
- Au moins deux formations dont le titre contient un mot commun, par exemple `doc`.

## Jeu d'essai

Exemples attendus pour tester le filtre `doc` :

- `Eclipse n°6 : Documentation technique`
- `C# : Documentation technique`
- `TP Android n°5 : code du controleur et JavaDoc`

## Cas 1 : ouverture de la liste complète

1. Lancer l'application.
2. Depuis le menu, cliquer sur "les formations".
3. Vérifier que la liste des formations s'affiche.
4. Vérifier que chaque ligne contient un coeur, une date et un titre.

Résultat attendu : toutes les formations disponibles sont visibles, triées par date décroissante.

## Cas 2 : filtrage des formations

1. Dans la zone de filtre, saisir `doc`.
2. Cliquer sur "filtrer".
3. Vérifier que seules les formations contenant `doc` dans le titre sont affichées.
4. Remplacer la saisie par `DOC`.
5. Cliquer sur "filtrer".
6. Vérifier que le résultat est identique.
7. Vider la zone de saisie.
8. Cliquer sur "filtrer".

Résultat attendu : le filtre ne tient pas compte de la casse et une saisie vide réaffiche toutes les formations.

## Cas 3 : ajout et retrait de favoris

1. Dans la liste complète, cliquer sur un coeur gris.
2. Vérifier qu'il devient rouge.
3. Cliquer à nouveau sur le coeur rouge.
4. Vérifier qu'il redevient gris.
5. Ajouter deux formations en favoris.

Résultat attendu : l'état visuel du coeur change immédiatement.

## Cas 4 : liste des favoris

1. Revenir au menu.
2. Cliquer sur "mes favoris".
3. Vérifier que seules les formations favorites sont affichées.
4. Cliquer sur le coeur rouge d'une formation.

Résultat attendu : la formation est retirée des favoris et disparait de la liste.

## Cas 5 : détail et vidéo

1. Depuis la liste complète ou la liste des favoris, cliquer sur le texte d'une ligne.
2. Vérifier l'affichage du détail.
3. Cliquer sur l'image de la formation.
4. Vérifier l'ouverture de la page vidéo.

Résultat attendu : le comportement de navigation est identique depuis la liste complète et depuis les favoris.

## Cas 6 : persistance locale

1. Ajouter une formation en favori.
2. Fermer complètement l'application.
3. Relancer l'application.
4. Ouvrir "mes favoris".

Résultat attendu : la formation favorite est toujours présente.

## Automatisation actuelle

Le test instrumenté `NavigationInstrumentedTest` automatise le scénario minimal de navigation :

- menu vers liste des formations ;
- retour au menu ;
- menu vers liste des favoris.

Les autres cas restent à exécuter manuellement ou à automatiser avec une API de test stable.
