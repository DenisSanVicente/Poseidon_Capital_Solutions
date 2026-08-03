# Poseidon Capital Solutions

## Description

Poseidon Capital Solutions est une application web développée avec Spring Boot permettant la gestion de plusieurs entités métier utilisées dans un environnement de finance de marché :

- BidList
- CurvePoint
- Rating
- RuleName
- Trade
- User

L'application propose un CRUD complet pour chacune de ces entités ainsi qu'une authentification sécurisée avec Spring Security.

---

# Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- Thymeleaf
- Bootstrap 4
- MariaDB
- Maven
- JUnit 5
- Mockito

---

# Architecture

Le projet est organisé selon une architecture en couches :

- Controller
- Service
- Repository
- Domain (JPA Entities)

---

# Prérequis

- Java 17
- Maven 3.x
- MariaDB 10.x
- IntelliJ IDEA (ou autre IDE)

---

# Configuration de la base de données

Créer une base de données :

```sql
CREATE DATABASE poseidon;
```

Créer un utilisateur :

```sql
CREATE USER 'poseidon_user'@'localhost' IDENTIFIED BY 'your_password';
GRANT ALL PRIVILEGES ON poseidon.* TO 'poseidon_user'@'localhost';
FLUSH PRIVILEGES;
```

Configurer ensuite le fichier :

```
src/main/resources/application.properties
```

avec les paramètres de connexion.

---

# Initialisation de la base

Exécuter le script SQL fourni :

```
doc/data.sql
```

---

# Lancement de l'application

Depuis IntelliJ :

```
Run SpringbootApplication
```

ou avec Maven :

```
mvn spring-boot:run
```

L'application est accessible à l'adresse :

```
http://localhost:8080
```

---

# Authentification

L'application utilise Spring Security.

Les mots de passe sont encodés avec BCrypt avant leur enregistrement en base de données.

Un utilisateur administrateur doit être créé avant la première connexion.

---

# Fonctionnalités

CRUD complet pour :

- Users
- Bid Lists
- Curve Points
- Ratings
- Rule Names
- Trades

---

# Tests

Le projet contient :

- des tests unitaires (JUnit 5 + Mockito)
- des tests d'intégration Spring Boot pour les Repository

---

# Modèle physique de données

Le modèle de données comprend les tables suivantes :

- Users
- BidList
- CurvePoint
- Rating
- RuleName
- Trade

![poseidon_diagram.png](doc/poseidon_diagram.png)