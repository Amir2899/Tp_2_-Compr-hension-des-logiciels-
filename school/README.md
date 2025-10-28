#Tp_2_ Compréhension des logiciels 

## Description
Ce TP a pour but de prolonger le travail du TP1 en se concentrant sur l’analyse structurelle du code Java.
L’objectif est de comprendre les dépendances entre classes et méthodes d’un projet, grâce à la construction et la visualisation de différents graphes.

Les tâches principales du TP2 sont :

Calcul du couplage entre classes à partir du graphe d’appel.

Génération du graphe de couplage pondéré.

Identification des modules fortement couplés.

Visualisation graphique du graphe final, coloré par module.

Un projet Java de test, SchoolManager, a été utilisé pour illustrer et valider les résultats.

---

## Installation

### Prérequis
- **Java 11+**
- **Maven 3+**
- **Graphviz** (pour visualiser le graphe d’appel)

### Cloner le projet
 git clone https://github.com/Amir2899/Analyse_Statique_TP1_Partie2.git
 cd Analyse_Statique_TP1_Partie2
 
## Compiler et lancer 

mvn clean javafx:run

## Utilisation 
1. lancer l'application 
2. Clique sur "Choisir dossier" pour sélectionner le projet à analyser.
3. Clique sur "Générer graphe d'appel" pour produire le graphe des méthodes.
4. Clique sur "Exporter CSV" pour sauvegarder les métriques.


