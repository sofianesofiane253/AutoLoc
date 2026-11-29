# AutoLoc – Application de gestion de location de véhicules

## 1. Présentation du projet

AutoLoc est une application web de gestion de location de véhicules développée avec Java et Spring Boot.

Elle permet de gérer les véhicules, les clients, les agences, les employés et les réservations. L'application intègre également un système d'authentification et de gestion des rôles afin de sécuriser l'accès aux différentes fonctionnalités.

Le projet repose sur une architecture Spring Boot, une base de données MySQL et une interface web développée avec Thymeleaf.

## 2. Fonctionnalités principales

### 2.1. Gestion des utilisateurs
- Inscription des utilisateurs.
- Connexion et déconnexion.
- Authentification avec Spring Security.
- Gestion des rôles ADMIN et USER.
- Stockage sécurisé des mots de passe avec BCrypt.

### 2.2. Gestion des véhicules
- Consultation du catalogue de véhicules.
- Ajout et modification des véhicules.
- Gestion des catégories de véhicules.
- Gestion des statuts des véhicules.
- Gestion des équipements.
- Suivi des opérations de maintenance.

### 2.3. Gestion des réservations
- Gestion des réservations.
- Association des réservations aux véhicules.
- Suivi des statuts des réservations.
- Gestion des contrats associés aux réservations.

### 2.4. Gestion des agences et des employés
- Gestion des agences de location.
- Gestion des employés.
- Association des véhicules aux agences.

### 2.5. Gestion des paiements et des contrats
- Gestion des paiements.
- Gestion des modes de paiement.
- Gestion des contrats de location.

### 2.6. Monitoring
L'application intègre plusieurs outils de supervision :
- Spring Boot Actuator : exposition de l'état et des métriques de l'application.
- Prometheus : collecte des métriques.
- Grafana : visualisation des performances.

Les métriques suivies comprennent notamment :
- Utilisation de la mémoire JVM.
- Utilisation du processeur.
- Nombre de requêtes HTTP.
- Temps de réponse HTTP au 95e percentile.
- Nombre de threads actifs.

## 3. Technologies utilisées

| Technologie | Utilisation |
|---|---|
| Java 27 | Langage de programmation |
| Spring Boot 4.2.0 | Framework backend |
| Spring MVC | Gestion des requêtes web |
| Spring Security | Authentification et sécurité |
| Spring Data JPA | Persistance des données |
| Hibernate | Mapping objet-relationnel |
| Thymeleaf | Moteur de templates HTML |
| MySQL | Base de données |
| Maven | Gestion des dépendances et compilation |
| Lombok | Réduction du code répétitif |
| Spring Boot Actuator | Exposition des métriques |
| Prometheus | Collecte des métriques |
| Grafana | Visualisation des métriques |
| Docker Compose | Lancement des outils de monitoring |

## 4. Architecture du projet

Le projet suit une architecture en plusieurs couches afin de séparer les responsabilités et de faciliter la maintenance du code.

```text
autoloc-api/
│
├── src/
│   ├── main/
│   │   ├── java/fr/ece/autoloc/
│   │   │   ├── config/
│   │   │   ├── domain/
│   │   │   ├── dto/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── web/
│   │   │   │   └── controller/
│   │   │   ├── AutolocApiApplication.java
│   │   │   └── DataInitializer.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   └── css/
│   │       ├── templates/
│   │       ├── application.properties
│   │       └── application-dev.properties
│   │
│   └── test/
│
├── docs/
│   ├── fetch-strategy.md
│   ├── monitoring-notes.md
│   └── security-notes.md
│
├── monitoring/
│   └── prometheus.yml
│
├── docker-compose.yml
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

### Description des couches

- config : configuration de l'application et de la sécurité.
- domain : entités métier représentant les données de l'application.
- dto : objets de transfert de données.
- repository : accès et communication avec la base de données.
- service : implémentation de la logique métier.
- web/controller : gestion des requêtes HTTP et des pages web.
- resources/templates : pages HTML utilisant Thymeleaf.
- resources/static : ressources statiques, notamment les fichiers CSS.

## 5. Installation et configuration

### 5.1. Prérequis

Pour exécuter le projet, les outils suivants sont nécessaires :

- Java 27.
- MySQL Server.
- Docker Desktop pour le monitoring.
- Maven (facultatif, Maven Wrapper est fourni dans le projet).

### 5.2. Récupération du projet

Cloner le dépôt Git :

```bash
git clone URL_DU_DEPOT
```

Accéder au dossier du projet :

```bash
cd AutoLoc/autoloc-api
```

Remplacer URL_DU_DEPOT par l'adresse réelle du dépôt Git.

### 5.3. Configuration de la base de données

L'application utilise une base de données MySQL appelée autoloc_db.

Créer la base de données :

```sql
CREATE DATABASE autoloc_db;
```

Les paramètres de connexion sont définis dans :

`src/main/resources/application.properties`

Configuration utilisée :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/autoloc_db?createDatabaseIfNotExist=true&useUnicode=true&characterEncoding=utf8&serverTimezone=Europe/Paris

spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD:}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

Les identifiants peuvent être personnalisés avec les variables d'environnement DB_USERNAME et DB_PASSWORD.

### 5.4. Lancement de l'application

Depuis le dossier autoloc-api :

Sous Windows :

```bash
mvnw.cmd spring-boot:run
```

Sous Linux ou macOS :

```bash
./mvnw spring-boot:run
```

L'application démarre sur le port 8081.

URL d'accès :

http://localhost:8081

## 6. Authentification et sécurité

La sécurité de l'application est assurée par Spring Security.

Deux rôles principaux sont utilisés :

**ADMIN**
- Accès aux fonctionnalités d'administration.
- Gestion des agences.
- Gestion des employés.
- Accès aux fonctionnalités administratives.

**USER**
- Accès à l'espace utilisateur.
- Consultation du catalogue.
- Accès aux fonctionnalités de réservation.
- Consultation des réservations personnelles.

Les mots de passe sont encodés avec BCrypt.

Un compte administrateur initial est créé automatiquement au démarrage de l'application.

Identifiants actuellement définis dans le code source :

```text
Email : admin@autoloc.com
Mot de passe : Admin123
```

Attention : ces identifiants sont définis directement dans `AdminAccountInitializer.java`. Ils doivent être modifiés et externalisés avant toute mise en production.

## 7. Monitoring avec Prometheus et Grafana

AutoLoc intègre une architecture de monitoring permettant de surveiller les performances de l'application.

### 7.1. Architecture

```text
Application Spring Boot
          |
          v
   Spring Actuator
          |
          v
      Prometheus
          |
          v
       Grafana
```

### 7.2. Lancement des services

Depuis le dossier autoloc-api, exécuter :

```bash
docker compose up -d
```

Cette commande démarre les services Prometheus et Grafana.

### 7.3. Accès aux interfaces

| Service | URL |
|---|---|
| Application AutoLoc | http://localhost:8081 |
| Prometheus | http://localhost:9090 |
| Grafana | http://localhost:3000 |

### 7.4. Collecte des métriques

Prometheus récupère les métriques exposées par Spring Boot Actuator à l'adresse :

```text
http://localhost:8081/actuator/prometheus
```

L'intervalle de collecte configuré est de 5 secondes.

Les métriques permettent notamment de suivre :
- La mémoire utilisée par la JVM.
- L'utilisation du processeur.
- Le nombre de requêtes HTTP.
- Le temps de réponse des requêtes.
- Le nombre de threads actifs.

## 8. Tests

Pour exécuter les tests automatisés du projet :

Sous Windows :

```bash
mvnw.cmd test
```

Sous Linux ou macOS :

```bash
./mvnw test
```

## 9. Documentation complémentaire

Le dossier `docs/` contient plusieurs documents techniques :

- `fetch-strategy.md` : stratégie de chargement des relations JPA et gestion des cascades.
- `monitoring-notes.md` : architecture de monitoring et métriques surveillées.
- `security-notes.md` : explications concernant la configuration de Spring Security.

