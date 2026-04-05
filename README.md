# Plateforme de Jeux Vidéo - APP3 Projet Avril 2026

## Description
Application Java permettant de gérer une plateforme de jeux vidéo avec un système d'évaluations et de jetons par utilisateurs.

## Architecture

### Packages
- **app** : Classe principale `Plateforme` - gestion globale
- **model.personne** : Hiérarchie des utilisateurs (Membre, Joueur, Testeur, Administrateur, Invité)
- **model.jeu** : Données des jeux (JeuVideo, SupportJeu)
- **model.evaluation** : Évaluations des utilisateurs
- **model.test** : Tests publiés par les Testeurs
- **model.jeton** : Système de jetons
- **util** : Utilitaires (CSVLoader pour les données)
- **ui** : Interface console (ConsoleUI)

## Structure du Projet

```
APP3-Projet-Avril/
├-- src/main/java/
│   ├-- Main.java
│   ├-- app/
│   ├-- model/
│   ├-- ui/
│   |-- util/
├-- data/
│   |-- vg_data.csv
├-- pom.xml
|-- README.md
```

## Installation

### Prérequis
- Java 25+
- Maven 3.6+

### Compilation
```bash
mvn clean compile
```

### Exécution
```bash
mvn exec:java -Dexec.mainClass="Main"
```

## Fonctionnalités

### Rôles des utilisateurs
1. **Invité** : Consulter les jeux, rechercher, voir les jeux populaires
2. **Joueur** : 
   - Ajouter des jeux à sa bibliothèque
   - Déclarer son temps de jeu
   - Laisser des évaluations (après 5h minimum de jeu)
   - Voter sur les évaluations (utile/neutre/peu utile)
   - Placer/retirer des jetons sur les jeux
3. **Testeur** : 
   - Toutes les fonctionnalités des Joueurs
   - Publier des tests officiels avec une note (0-10)
   - Publier des évaluations
   - Signaler les évaluations inappropriées
4. **Administrateur** : 
   - Toutes les fonctionnalités des Testeurs
   - Modérer le contenu (supprimer les évaluations)
   - Gérer les membres (bloquer/débloquer)
   - Promouvoir des utilisateurs

### Système de jetons
- Chaque joueur reçoit 3 jetons au démarrage
- Les jetons peuvent être placés sur les supports de jeux pour exprimer l'intérêt
- Les jetons sont libérés après qu'un test officiel soit publié sur ce jeu
- Récompenses pour votes positifs sur les évaluations (tous les 10 votes)

### Système d'évaluations
- Les joueurs peuvent évaluer les jeux après 5h minimum de jeu
- Les évaluations incluent un texte et une note (0-10)
- Les autres joueurs peuvent voter sur l'utilité (utile/neutre/peu utile)
- Les testeurs et admininis peuvent signaler/supprimer les évaluations inappropriées

### Système de tests
- Les testeurs peuvent publier un test officiel par version de jeu
- Les tests incluent un contenu détaillé et une note (0-10)
- Les tests remplacent les évaluations standard et offrent une perspective professionnelle

## Données
Le fichier `data/vg_data.csv` contient les données de jeux vidéo avec :
- Nom, Catégorie, Éditeur
- Plateforme, Année de sortie
- Développeur, Ventes globales
- Score de critique, Classement d'âge

### Chargement des données
- Seuls les jeux avec **au moins un support complet** sont chargés
- Les jeux avec données manquantes (année, développeur, score) sont filtrés
- Format CSV : 17 colonnes (Rank, Name, Platform, Year_of_Release, Genre, Publisher, NA_Sales, EU_Sales, JP_Sales, Other_Sales, Global_Sales, Critic_Score, Critic_Count, User_Score, User_Count, Developer, Rating)
- Total : ~77 jeux avec toutes les données valides

## Documentation des Classes

### 📁 **util.CSVLoader**
Classe utilitaire pour charger les données de jeux vidéo depuis un fichier CSV.

#### Méthodes :

**`List<JeuVideo> chargerJeux() throws IOException`**
- **Objectif** : Charge tous les jeux vidéo depuis le fichier CSV
- **Fonctionnement** : 
  - Lit le fichier ligne par ligne
  - Groupe les supports par nom de jeu (un jeu peut avoir plusieurs plateformes)
  - Crée des objets `JeuVideo` avec tous leurs `SupportJeu`
- **Retour** : Liste de `JeuVideo` avec supports associés
- **Exceptions** : Lance `IOException` si le fichier n'existe pas ou ne peut pas être lu
- **Exemple** :
  ```java
  CSVLoader loader = new CSVLoader("data/vg_data.csv");
  List<JeuVideo> jeux = loader.chargerJeux();
  ```

**`private JeuVideo construireJeuVideo(String[] donnees)`**
- **Objectif** : Construit un objet `JeuVideo` à partir d'une ligne CSV
- **Données extraites** :
  - Index 1 : Nom du jeu
  - Index 4 : Genre (catégorie)
  - Index 5 : Éditeur
  - Index 16 : Classement d'âge (E, T, M, AO)
- **Retour** : Nouvel objet `JeuVideo` ou `null` si données invalides
- **Gestion d'erreurs** : Valide que les données critiques ne sont pas vides
- **Note** : Un jeu n'est créé qu'une seule fois même s'il a plusieurs supports

**`private SupportJeu extraireSupport(String[] donnees)`**
- **Objectif** : Extrait les informations spécifiques à une plateforme (SupportJeu)
- **Données extraites** :
  - Index 2 : Plateforme (PS3, Wii, X360, etc.)
  - Index 3 : Année de sortie
  - Index 15 : Développeur
  - Index 10 : Ventes globales (en millions)
  - Index 11 : Score critique (0-100)
- **Retour** : Nouvel objet `SupportJeu` ou `null` si données manquantes/invalides
- **Validations** :
  - Année : convertie en `int` (NumberFormatException si invalide)
  - Ventes : convertie en `double` (supporte décimales comme "31.15")
  - Score : convertie en `int` (obligatoire)
- **Gestion d'erreurs** : Ignore les lignes avec données manquantes plutôt que de crash

#### Constantes (indices CSV) :
```java
INDEX_NOM = 1              // "Wii Sports"
INDEX_PLATEFORME = 2       // "Wii"
INDEX_ANNEE = 3            // 2006
INDEX_GENRE = 4            // "Sports"
INDEX_EDITEUR = 5          // "Nintendo"
INDEX_VENTES = 10          // 82.53 millions
INDEX_SCORE_CRITIQUE = 11  // 76 (score /100)
INDEX_DEVELOPPEUR = 15     // "Nintendo"
INDEX_CLASSEMENT = 16      // "E" (Everyone)
```

#### Exemple de flux complet :
```
Ligne CSV : "0,Wii Sports,Wii,2006,Sports,Nintendo,41.36,28.96,3.77,8.45,82.53,76,51,8,322,Nintendo,E"
         -
construireJeuVideo() → JeuVideo("Wii Sports", "Sports", "Nintendo", "E")
         -
extraireSupport()   → SupportJeu("Wii", 2006, "Nintendo", 82.53, 76)
         -
ajouterSupport()    → Wii Sports possède maintenant le support Wii
```

### 📁 **app.Plateforme**
Classe principale pour la gestion globale de la plateforme.

#### Méthode clé : `chargerJeuxDepuisCSV(String cheminFichier)`
- **Fonctionnement** :
  1. Charge tous les jeux via CSVLoader
  2. Filtre pour ne garder que les jeux avec **au moins un support valide**
  3. Ajoute les jeux filtrés au catalogue
- **Importance** : Garantit que seuls les jeux avec données complètes sont disponibles
- **Exemple** :
  ```java
  plateforme.chargerJeuxDepuisCSV("data/vg_data.csv");
  // Affiche : "X jeu(x) avec support charge(s)"
  ```

#### Système de Tri : `listerJeuxParJetons()`
- **Algorithme** : Tri Fusion (Merge Sort) - Complexité O(n log n)
- **Utilité** : Affiche les jeux les plus populaires (par nombre de jetons)
- **Retour** : Liste triée des instances de jeu par popularité décroissante

## Développement

### Configuration Maven
- Source : Java 25
- Encoding : UTF-8
- Compiler plugin : 3.11.0

### Dépendances
Aucune dépendance externe requise (JDK 25)

### Compilation

**Status** : ✅ Succès (23 fichiers .class générés)

```bash
javac -encoding UTF-8 -cp "src/main/java;src/main/resources" -d target/classes -sourcepath src/main/java src/main/java/Main.java
```

### Compte Administrateur Pré-enregistré

Un compte administrateur est automatiquement créé au démarrage :
- **Pseudo** : `Admin`
- **Rôle** : Administrateur (niveau 3)
- Accessible immédiatement pour la gestion de la plateforme

### Tests

Une suite complète de tests unitaires s'exécute au démarrage :
- Tests CSVLoader (chargement et groupement des jeux par plateforme)
- Tests des modèles (JeuVideo, SupportJeu, InstanceJeu)
- Tests des utilisateurs et du système de jetons
- **Résultat** : 100% de réussite (pas de regressions)

## Auteurs
**ROMANO Mathéo APP3 IIM**

## Statut du Projet

### ✅ Implémenté
- ✅ Architecture OOP complète avec hiérarchie d'utilisateurs
- ✅ Chargement et filtrage des données CSV
- ✅ Système de jetons avec engagement/libération
- ✅ Système d'évaluations avec votes utiles
- ✅ Tests officiels publiables par testeurs
- ✅ Gestion administrateur (bloquer/modérer)
- ✅ Interface console multi-utilisateur
- ✅ Compte Admin pré-enregistré
- ✅ Mode Invité (guest)
- ✅ Compilation sans erreurs (23 .class files)
- ✅ Tests unitaires (100% réussi)

### Notes de développement
- **Compilation** : Java 25 avec UTF-8
- **Structure** : Packages bien organisés (app, model, ui, util)
- **Données** : CSV avec 77 jeux valides, toutes les données complètement remplies
- **Filtering** : Seuls les jeux avec supports valides sont chargés
- **Algorithme** : Tri Fusion O(n log n) pour les jeux populaires
