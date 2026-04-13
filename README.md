# Système de Gestion de Tournoi de Badminton

Ce projet est composé de deux applications Android connectées via Firebase pour gérer des tournois de badminton en temps réel.

## 📱 Structure du Projet

- **app-referee** : Application pour l'arbitre sur le terrain. Permet de scorer le match (21 points, écart de 2, best of 3).
- **app-admin** : Application pour l'organisateur. Permet de créer des matchs, d'assigner des terrains et de suivre tous les scores en direct.
- **shared** : Module contenant les modèles de données, la logique des règles du badminton et les services Firebase partagés.

## 🛠 Technologies utilisées

- **Kotlin** & **Jetpack Compose** pour l'interface utilisateur moderne.
- **Firebase Firestore** pour la base de données en temps réel.
- **Firebase Auth** pour la gestion des utilisateurs (Arbitres / Admin).
- **MVVM Architecture** pour une séparation claire des responsabilités.

## 🚀 Configuration et Exécution

1. **Firebase Setup** :
   - Créez un projet sur la console Firebase.
   - Ajoutez deux applications Android (une pour `com.example.badminton.referee` et une pour `com.example.badminton.admin`).
   - Téléchargez le fichier `google-services.json` et placez-le dans les dossiers respectifs `app-referee/` et `app-admin/`.
   - Activez **Firestore Database** et **Authentication** (Email/Password).

2. **Compilation** :
   - Ouvrez le projet dans Android Studio.
   - Synchronisez les fichiers Gradle.
   - Lancez `app-referee` sur un appareil/émulateur et `app-admin` sur un autre.

## 📐 Schéma du Système

```
[ App Arbitre ] <----(Realtime)----> [ Firestore ] <----(Realtime)----> [ App Admin ]
      |                                   ^                                   |
      +---- Envoie les points             |             Crée les matchs ------+
      +---- Gère les sets                 |             Suit les résultats ---+
```

## 🏸 Règles de Scoring Implémentées

- Match en 2 sets gagnants (Best of 3).
- Set de 21 points.
- En cas d'égalité à 20-20, il faut 2 points d'écart.
- Point décisif à 29-29 (le premier à 30 gagne).
- Bouton "Undo" pour corriger une erreur de saisie.
