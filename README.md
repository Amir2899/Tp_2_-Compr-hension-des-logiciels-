#Tp_2_ Compréhension des logiciels 

## 1. Description
Ce TP a pour but de prolonger le travail du TP1 en se concentrant sur l’analyse structurelle du code Java.
L’objectif est de comprendre les dépendances entre classes et méthodes d’un projet, grâce à la construction et la visualisation de différents graphes.
Les tâches principales du TP2 sont :

1. Calcul du couplage entre classes à partir du graphe d’appel.
2. Génération du graphe de couplage pondéré.
3. Identification des modules fortement couplés.
4. Visualisation graphique du graphe final, coloré par module.
Un projet Java de test, School, a été utilisé pour illustrer et valider les résultats.

---
## 2. Technologies utilisées

| Outil                    | Utilisation                                 |
| ------------------------ | ------------------------------------------- |
| **Java 11+**             | Langage principal                           |
| **Maven**                | Gestion de projet et dépendances            |
| **JavaParser (v3.25.5)** | Analyse syntaxique et extraction des appels |
| **Graphviz**             | Visualisation des graphes                   |
| **JavaFX (optionnel)**   | Interface graphique pour choisir le projet  |
| **Eclipse IDE**          | Environnement de développement              |


### Cloner le projet
 git clone https://github.com/Amir2899/Tp_2_-Compr-hension-des-logiciels-.git
 cd Analyse_Statique
 
## 3. Exécution
###Compilation du projet
	mvn clean compile
###Exécution du programme principal
  mvn exec:java -Dexec.mainClass="com.tonnom.analyzer.GraphRunner"

programme affichie : 
===  Analyse statique avancée (TP2) ===
  Entrez le chemin du projet à analyser (ex: /home/etudiant/eclipse-workspace/School/src) 
  
 
## Sortie générée : 
exo 1 : 
Fichier : coupling_graph.dot
Commande de visualisation : 
dot -Tpng coupling_graph.dot -o coupling_graph.png
exo2 : 
=== Identification des modules ===
Module 1 : [com.school.model.Student, com.school.model.Course]
Module 2 : [com.school.service.EnrollmentService]
Module 3 : [com.school.service.ReportService]
Module 4 : [com.school.Main]

exo 3 : 
Fichier généré
coupling_modules.dot
Pour visualiser :
dot -Tpng coupling_modules.dot -o coupling_modules.png

## 4 Interface graphique

1. lancer l'application 
 mvn clean javafx:run
2. Clique sur "Choisir dossier" pour sélectionner le projet à analyser.
3. Clique sur "Générer graphe d'appel" pour produire le graphe des méthodes.
4. Clique sur "Exporter CSV" pour sauvegarder les métriques.

