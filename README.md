# F2Paie

F2Paie est une application web de gestion de la paie développée avec Spring Boot et Spring MVC. Elle permet de gérer les entreprises et leurs employés, de suivre les absences et de consulter les fiches de paie. L’application comprend également des vues de synthèse CNSS.

## Fonctionnalités

- Gestion des entreprises et des employés (création, consultation, modification et suppression).
- Gestion des absences des employés.
- Création et consultation des fiches de paie, avec affichage d’un modèle de fiche.
- Préparation et affichage de données CNSS par entreprise, trimestre et année.
- Authentification et contrôle d’accès basés sur les utilisateurs et rôles enregistrés en base de données.

## Technologies

- Java 17 et Spring Boot 2.7.18.
- Spring MVC avec vues JSP/JSTL.
- Spring Data JPA et Hibernate.
- MySQL.
- Spring Security.
- Apache Maven 3.9.9 (installation locale).

## Prérequis

- JDK 17 installé et disponible dans `PATH`, avec `JAVA_HOME` configuré.
- Apache Maven 3.9.9 installé localement et disponible dans `PATH`.
- MySQL démarré, avec un compte autorisé à créer ou modifier les tables de l’application.
- La base de données `fichedepaie` créée avant le premier démarrage.

## Configuration

Les paramètres sont définis dans `src/main/resources/application.properties`. Adaptez au minimum l’URL, le nom d’utilisateur et le mot de passe MySQL à votre environnement :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/fichedepaie?useSSL=false
spring.datasource.username=<utilisateur_mysql>
spring.datasource.password=<mot_de_passe_mysql>
```

Hibernate est configuré avec `spring.jpa.hibernate.ddl-auto=update` : il met à jour le schéma au démarrage. L’application écoute sur le port `8081` par défaut (`server.port` dans le même fichier).

## Installation de Maven

Installez Apache Maven 3.9.9 localement, définissez `MAVEN_HOME` vers son dossier d’installation et ajoutez `%MAVEN_HOME%\bin` au `PATH`. Vérifiez l’installation dans PowerShell :

```powershell
mvn -version
```

La sortie doit indiquer Maven 3.9.9 et Java 17.

## Démarrage

Depuis la racine du dépôt, lancez l’application avec Maven installé localement :

```powershell
mvn spring-boot:run
```

Ouvrez ensuite [http://localhost:8081](http://localhost:8081). L’accès aux fonctions protégées nécessite un utilisateur enregistré en base avec les rôles attendus par l’application; aucun compte initial n’est documenté dans le dépôt.

Pour compiler et produire l’archive WAR :

```powershell
mvn clean package
```

## Organisation du code

- `src/main/java/com/trex/f2paie/controller` : contrôleurs MVC des pages et actions web.
- `src/main/java/com/trex/f2paie/Service` : logique applicative.
- `src/main/java/com/trex/f2paie/Repository` : accès aux données avec Spring Data.
- `src/main/java/com/trex/f2paie/Entity` : entités persistées.
- `src/main/resources` : configuration et ressources statiques.
- `src/main/webapp/WEB-INF/views` : pages JSP.
- `src/test` : tests automatisés.

## Tests

Pour lancer les tests :

```powershell
mvn test
```
