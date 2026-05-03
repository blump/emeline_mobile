# Comment tester l'application MediaTekFormationMobile

Ce document explique comment tester l'application Android `mediatekformationmobile` sur émulateur Android ou sur téléphone physique.

## 1. Préparer l'API REST

L'application mobile récupère les formations depuis l'API REST `rest_mediatekformationmobile`.

Avant de lancer l'application, il faut donc :

1. Installer un serveur local comme WampServer, MAMP, XAMPP ou Apache/PHP équivalent.
2. Dézipper `rest_mediatekformationmobile.zip`.
3. Placer le dossier de l'API dans le dossier web du serveur local.
4. Créer la base MySQL `mediatekformation`.
5. Importer le script SQL fourni avec l'API.
6. Vérifier que l'API répond depuis un navigateur.

Exemple d'URL à tester sur l'ordinateur :

```text
http://localhost/rest_mediatekformationmobile/
```

## 2. Tester sur émulateur Android

L'application est déjà configurée pour fonctionner avec un émulateur Android.

Dans le fichier :

```text
app/src/main/java/com/example/mediatekformationmobile/api/FormationApi.java
```

l'URL utilisée est :

```java
private static final String API_URL = "http://10.0.2.2/rest_mediatekformationmobile/";
```

`10.0.2.2` est l'adresse spéciale utilisée par l'émulateur Android pour accéder au serveur local de l'ordinateur.

### Étapes

1. Lancer le serveur local contenant l'API REST.
2. Ouvrir le projet dans Android Studio.
3. Démarrer un émulateur Android.
4. Cliquer sur `Run`.
5. Dans l'application, cliquer sur `les formations`.

### Résultat attendu

La liste des formations doit s'afficher.

Si la liste ne s'affiche pas, vérifier :

- que l'API REST est démarrée ;
- que l'URL `http://localhost/rest_mediatekformationmobile/` répond sur l'ordinateur ;
- que `FormationApi.java` contient bien l'adresse `10.0.2.2`.

## 3. Tester sur téléphone Android physique

Sur un téléphone physique, l'adresse `10.0.2.2` ne fonctionne pas. Il faut utiliser l'adresse IP locale de l'ordinateur.

### Trouver l'adresse IP locale sur Mac

Dans un terminal :

```bash
ipconfig getifaddr en0
```

Exemple de résultat :

```text
192.168.1.42
```

Dans ce cas, modifier `FormationApi.java` :

```java
private static final String API_URL = "http://192.168.1.42/rest_mediatekformationmobile/";
```

### Étapes

1. Connecter le téléphone et l'ordinateur au même réseau Wi-Fi.
2. Lancer le serveur local contenant l'API REST.
3. Vérifier depuis le téléphone que l'API est accessible dans un navigateur :

```text
http://192.168.1.42/rest_mediatekformationmobile/
```

4. Activer les options développeur sur le téléphone.
5. Activer le débogage USB.
6. Brancher le téléphone en USB.
7. Dans Android Studio, sélectionner le téléphone comme cible.
8. Cliquer sur `Run`.

### Résultat attendu

L'application doit s'installer sur le téléphone et afficher les formations depuis l'API locale.

Si cela ne fonctionne pas, vérifier :

- que le téléphone est sur le même Wi-Fi que l'ordinateur ;
- que le pare-feu autorise les connexions entrantes vers le serveur local ;
- que l'adresse IP utilisée dans `FormationApi.java` est correcte ;
- que l'API est accessible depuis le navigateur du téléphone.

## 4. Fonctionnalités à tester manuellement

### Menu principal

1. Lancer l'application.
2. Vérifier que les deux entrées sont visibles :
   - `les formations`
   - `mes favoris`

### Liste des formations

1. Cliquer sur `les formations`.
2. Vérifier que la liste s'affiche.
3. Vérifier que chaque ligne contient :
   - un coeur ;
   - une date ;
   - un titre.

### Filtrage

1. Saisir `doc` dans la zone de filtre.
2. Cliquer sur `filtrer`.
3. Vérifier que seules les formations contenant `doc` dans le titre s'affichent.
4. Saisir `DOC`.
5. Cliquer sur `filtrer`.
6. Vérifier que le résultat est identique.
7. Vider la zone de saisie.
8. Cliquer sur `filtrer`.
9. Vérifier que toutes les formations réapparaissent.

### Favoris

1. Dans la liste des formations, cliquer sur un coeur gris.
2. Vérifier qu'il devient rouge.
3. Cliquer sur un coeur rouge.
4. Vérifier qu'il redevient gris.
5. Ajouter une ou plusieurs formations en favoris.
6. Revenir au menu.
7. Cliquer sur `mes favoris`.
8. Vérifier que seules les formations favorites s'affichent.
9. Cliquer sur un coeur rouge dans les favoris.
10. Vérifier que la formation disparait de la liste des favoris.

### Détail d'une formation

1. Depuis la liste complète ou la liste des favoris, cliquer sur une ligne de formation.
2. Vérifier que l'écran de détail s'affiche.
3. Vérifier la présence :
   - de l'image ;
   - du titre ;
   - de la date ;
   - de la description.

### Vidéo

1. Depuis l'écran de détail, cliquer sur l'image.
2. Vérifier que la page vidéo s'ouvre.
3. Vérifier que la vidéo YouTube se charge.

### Persistance des favoris

1. Ajouter une formation en favori.
2. Fermer complètement l'application.
3. Relancer l'application.
4. Ouvrir `mes favoris`.
5. Vérifier que la formation est toujours présente.

## 5. Lancer les tests automatiques

Depuis la racine du projet :

```bash
sh gradlew test
```

Cette commande lance les tests unitaires JVM, notamment les tests de la classe `Formation`.

Pour compiler les tests instrumentés Android :

```bash
sh gradlew assembleAndroidTest
```

Pour lancer les tests instrumentés sur un émulateur ou un téléphone connecté :

```bash
sh gradlew connectedAndroidTest
```

Avant `connectedAndroidTest`, vérifier qu'un appareil est bien détecté :

```bash
/Users/julien/Library/Android/sdk/platform-tools/adb devices
```

## 6. Contrôler la qualité

Pour lancer Android Lint :

```bash
sh gradlew lint
```

Le rapport HTML est généré ici :

```text
app/build/reports/lint-results-debug.html
```

## 7. Problèmes fréquents

### La liste des formations ne s'affiche pas

Vérifier que l'API REST est lancée et que l'URL dans `FormationApi.java` correspond au type de test :

- émulateur : `http://10.0.2.2/rest_mediatekformationmobile/`
- téléphone physique : `http://adresse-ip-du-pc/rest_mediatekformationmobile/`

### Le téléphone ne voit pas l'API locale

Vérifier :

- que le téléphone et l'ordinateur sont sur le même Wi-Fi ;
- que l'adresse IP de l'ordinateur est correcte ;
- que le pare-feu ne bloque pas Apache/Wamp/MAMP ;
- que l'API est accessible depuis le navigateur du téléphone.

### Gradle indique que le SDK Android est introuvable

Vérifier que le fichier `local.properties` existe à la racine du projet avec le chemin du SDK :

```properties
sdk.dir=/Users/julien/Library/Android/sdk
```

### `./gradlew` ne se lance pas

Si le fichier `gradlew` n'est pas exécutable, utiliser :

```bash
sh gradlew test
```

ou rendre le wrapper exécutable :

```bash
chmod +x gradlew
```
