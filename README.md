# DevOps Devoir 1 - API REST Spring Boot

API REST permettant de gerer des utilisateurs, des modeles de machine learning et leurs evaluations.

Ce projet a ete realise avec Spring Boot, Spring Data JPA et une base H2 en memoire. Les donnees initiales sont chargees automatiquement depuis `src/main/resources/data.sql` au demarrage.

## Fonctionnalites

- Gestion CRUD des utilisateurs
- Gestion CRUD des modeles
- Association d'un modele a un utilisateur proprietaire
- Association de tags aux modeles
- Consultation des modeles par utilisateur ou par tag
- Gestion des evaluations de modeles
- Pagination et tri par date de publication
- Validation des parametres et des corps JSON
- Reponses d'erreur JSON structurees

## Technologies

- Java 25
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JPA
- Hibernate
- H2 Database
- Bean Validation
- Lombok
- Maven
- JUnit 5

## Architecture

```text
controller/  -> endpoints REST
service/     -> logique metier
dao/         -> repositories Spring Data
model/       -> entites JPA
dto/         -> objets de creation et de pagination
exception/   -> gestion globale des erreurs
```

## Prerequis

- JDK 25
- Maven 3.9+ ou le wrapper Maven fourni

Verifiez les versions installees :

```bash
java -version
./mvnw -version
```

Sous Windows, utilisez `mvnw.cmd` au lieu de `mvnw` :

```powershell
.\mvnw.cmd -version
```

## Installation et lancement

Depuis le dossier du projet :

```bash
./mvnw spring-boot:run
```

Sous Windows :

```powershell
.\mvnw.cmd spring-boot:run
```

L'application demarre sur :

```text
http://localhost:8080
```

Vous pouvez egalement generer puis executer le fichier JAR :

```bash
./mvnw clean package
java -jar target/DevOps_devoir1-0.0.1-SNAPSHOT.jar
```

## Tests

Executer tous les tests :

```bash
./mvnw test
```

Sous Windows :

```powershell
.\mvnw.cmd test
```

## Configuration

Le fichier `src/main/resources/application.properties` contient la configuration principale :

```properties
spring.application.name=DevOps_devoir1
spring.sql.init.mode=always
spring.jpa.defer-datasource-initialization=true
spring.jpa.hibernate.ddl-auto=create-drop
spring.jackson.deserialization.fail-on-unknown-properties=true
```

La base H2 est recreee au lancement de l'application puis detruite a l'arret. Le schema et les jeux de donnees sont recrees a chaque demarrage.

## API REST

Les listes sont paginees avec les parametres optionnels `page` et `limit`. `page` commence a 0 et `limit` doit etre compris entre 1 et 100.

Reponse paginee :

```json
{
  "data": [],
  "total": 0,
  "page": 0,
  "limit": 10
}
```

### Utilisateurs

| Methode | Endpoint | Description |
|---|---|---|
| GET | `/users?page=0&limit=10` | Liste paginee des utilisateurs |
| GET | `/users/{id}` | Recuperer un utilisateur |
| POST | `/users` | Creer un utilisateur |
| PATCH | `/users/{id}` | Modifier les champs fournis |
| DELETE | `/users/{id}` | Supprimer un utilisateur |

Exemple de creation :

```json
{
  "title": "mr",
  "firstName": "Youssef",
  "lastName": "Amrani",
  "email": "youssef.amrani@example.com",
  "organization": "INPT",
  "dateOfBirth": "2001-03-14",
  "phone": "+212600000001",
  "picture": "https://example.com/pictures/u1.jpg",
  "location": {
    "street": "1 Avenue Exemple",
    "city": "Rabat",
    "state": "Rabat-Sale-Kenitra",
    "country": "Morocco",
    "timezone": "+01:00"
  }
}
```

### Modeles

| Methode | Endpoint | Description |
|---|---|---|
| GET | `/models?page=0&limit=10` | Liste paginee des modeles |
| GET | `/models/{id}` | Recuperer un modele |
| GET | `/users/{id}/models?page=0&limit=10` | Modeles d'un utilisateur |
| GET | `/tags/{tag}/models?page=0&limit=10` | Modeles associes a un tag |
| GET | `/tags?page=0&limit=10` | Liste paginee des tags |
| POST | `/models` | Creer un modele |
| PATCH | `/models/{id}` | Modifier un modele |
| DELETE | `/models/{id}` | Supprimer un modele et ses evaluations |

Valeurs autorisees pour `framework` : `pytorch`, `tensorflow`, `sklearn`, `xgboost`, `other`.

Exemple de creation :

```json
{
  "name": "spam-detector",
  "description": "Detection de spam dans les emails",
  "framework": "sklearn",
  "version": "1.0.0",
  "artifactUrl": "https://example.com/models/spam.pkl",
  "downloads": 120,
  "tags": ["nlp", "classification"],
  "owner": "u1"
}
```

`owner` est obligatoire lors de la creation et ne peut pas etre modifie avec `PATCH`.

### Evaluations

| Methode | Endpoint | Description |
|---|---|---|
| GET | `/evaluations?page=0&limit=10` | Liste paginee des evaluations |
| GET | `/models/{id}/evaluations?page=0&limit=10` | Evaluations d'un modele |
| GET | `/users/{id}/evaluations?page=0&limit=10` | Evaluations publiees par un utilisateur |
| POST | `/evaluations` | Creer une evaluation |
| DELETE | `/evaluations/{id}` | Supprimer une evaluation |

Valeurs autorisees pour `metric` : `accuracy`, `f1`, `auc`, `rmse`, `mae`.

Exemple de creation :

```json
{
  "metric": "accuracy",
  "value": 0.96,
  "datasetName": "SpamAssassin",
  "comment": "Tres bons resultats",
  "author": "u2",
  "model": "m1"
}
```

Pour les metriques `accuracy`, `f1` et `auc`, la valeur doit etre comprise entre 0 et 1.

## Reponses d'erreur

Les erreurs sont retournees au format suivant :

```json
{
  "error": "BODY_NOT_VALID",
  "message": "owner, name, framework and version are required"
}
```

Principaux codes :

| Statut | Code | Description |
|---|---|---|
| 400 | `PARAMS_NOT_VALID` | Parametre d'URL ou de pagination invalide |
| 400 | `BODY_NOT_VALID` | Corps JSON invalide ou champs obligatoires absents |
| 404 | `RESOURCE_NOT_FOUND` | Utilisateur, modele ou evaluation introuvable |
| 404 | `PATH_NOT_FOUND` | Route ou methode HTTP inexistante |
| 500 | `SERVER_ERROR` | Erreur interne du serveur |

## Donnees de demonstration

Au demarrage, l'application charge des utilisateurs, modeles, tags et evaluations de demonstration depuis `src/main/resources/data.sql`.

Exemple pour tester rapidement :

```bash
curl http://localhost:8080/models
```
