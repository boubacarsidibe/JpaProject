# Projet JEE / JPA - DIC2 2026/2027

Ecole Polytechnique de Thies - Departement Genie Informatique et Telecommunications

## Contenu du depot

| Dossier | Description |
|---|---|
| `rapport/` | Rapport du projet (Word et PDF) |
| `docs/sql/` | Scripts de sauvegarde fournis : `01_schema.sql` (structure) et `02_data.sql` (donnees) |
| `TestJpa/` | Partie I : entites JPA (Hibernate) sur le schema `stock` et programme `ListActeur` |
| `dvdshop/` | Partie II : projet Spring Boot, modele multi-boutiques dans un seul schema |
| `dvdshop/docs/schema/` | Diagramme du schema `dvdshop` (PNG et PDF) |

## Restaurer la base (Partie I)

```bash
mysql -u root -p < docs/sql/01_schema.sql
mysql -u root -p < docs/sql/02_data.sql
```

Avec Docker :

```bash
docker run -d --name mysql-dvd -e MYSQL_ROOT_PASSWORD=root -p 3306:3306 mysql:8.4
docker exec -i mysql-dvd mysql -uroot -proot < docs/sql/01_schema.sql
docker exec -i mysql-dvd mysql -uroot -proot < docs/sql/02_data.sql
```

## Lancer ListActeur

```bash
cd TestJpa
mvn compile exec:java
```

## Generer le schema dvdshop (Partie II)

```bash
cd dvdshop
mvn spring-boot:run
```

Prerequis : Java 17 ou plus, Maven 3.9, MySQL 8 sur `localhost:3306` (utilisateur `root`, mot de passe `root`, modifiable dans `application.properties`).
