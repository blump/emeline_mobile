# Documentation technique

## Présentation

`mediatekformationmobile` est une application Android Java qui permet de consulter les auto-formations MediaTek86 récupérées depuis une API REST. L'application affiche les formations, permet de filtrer la liste par titre, de mémoriser des favoris dans une base SQLite locale et d'ouvrir la vidéo YouTube associée.

## Architecture

- `api` : accès Retrofit à l'API REST et gestion des callbacks.
- `contract` : contrats MVP entre les vues et les presenters.
- `model` : modèle métier `Formation`.
- `presenter` : logique de chargement, tri, filtrage et gestion des favoris.
- `repository` : persistance locale SQLite des favoris.
- `view` : activités Android et adapter RecyclerView.

## Flux principal

1. `MainActivity` affiche le menu.
2. Le bouton "les formations" ouvre `FormationsActivity` en mode liste complète.
3. Le bouton "mes favoris" ouvre `FormationsActivity` avec l'extra `EXTRA_AFFICHER_FAVORIS`.
4. `FormationsPresenter` charge les formations depuis l'API via `HelperApi`.
5. Les formations sont triées par date décroissante.
6. `FavorisRepository` synchronise les favoris locaux avec la liste distante et supprime les ids qui ne correspondent plus à aucune formation disponible.
7. `FormationsActivity` affiche la liste avec `FormationListAdapter`.
8. Le clic sur une ligne ouvre `UneFormationActivity`.
9. Le clic sur l'image d'une formation ouvre `VideoActivity`.

## Filtrage

La méthode `Formation.contientTitre(String recherche)` centralise la règle de filtrage :

- recherche vide ou nulle : la formation est conservée ;
- recherche non vide : le titre doit contenir le texte saisi ;
- la casse n'est pas prise en compte.

`FormationsPresenter.filtrerFormations` applique ce filtre sur la liste complète ou sur la liste des favoris selon le mode courant.

## Favoris

Les favoris sont stockés localement dans une base SQLite `mediatekformationmobile.db`, table `favoris`.

Structure :

```sql
CREATE TABLE favoris (
  id_formation INTEGER PRIMARY KEY
);
```

Seuls les identifiants de formations sont stockés localement. Les données de formation restent celles de la base distante, ce qui respecte le besoin de consultation uniquement.

Au chargement de la liste distante, `synchroniserFavoris` :

- récupère les ids favoris locaux ;
- supprime les ids absents de la liste distante ;
- marque chaque objet `Formation` avec son état favori.

## Tests

Les tests unitaires JVM contrôlent la classe `Formation` :

- getters ;
- construction des URL d'images ;
- état favori ;
- filtrage insensible à la casse.

Le test instrumenté `NavigationInstrumentedTest` décrit le scénario fonctionnel de navigation :

- ouverture de la liste des formations depuis le menu ;
- retour au menu ;
- ouverture de la liste des favoris.

Commandes utiles :

```bash
sh gradlew test
sh gradlew connectedAndroidTest
```
