# Projet JEE / JPA - DIC2 2026/2027

Ecole Polytechnique de Thies - Departement Genie Informatique et Telecommunications

## Contenu du depot

| Dossier | Description |
|---|---|
| `rapport/` | Rapport du projet (Word et PDF) |
| `docs/sql/` | `01_schema.sql` et `02_data.sql` (sauvegarde fournie), `03_insert_film.sql` (I-2), `04_correction_inventory_in_stock.sql` (correction d'un defaut de la sauvegarde) |
| `TestJpa/` | Partie I : 16 entites JPA (Hibernate) pour les 3 schemas, programmes `ListActeur` et `VerifierEntites` |
| `dvdshop/` | Partie II : projet Spring Boot, modele multi-boutiques dans un seul schema |
| `dvdshop/docs/schema/` | Diagramme du schema `dvdshop` (PNG et PDF) |

## Partie I : restaurer la base

```bash
mysql -u root -p < docs/sql/01_schema.sql
mysql -u root -p < docs/sql/02_data.sql
mysql -u root -p < docs/sql/04_correction_inventory_in_stock.sql
mysql -u root -p < docs/sql/03_insert_film.sql
```

Le script 04 corrige la fonction `stock.inventory_in_stock`, qui echoue dans la sauvegarde
(`Table 'stock.rental' doesn't exist`).

Avec Docker :

```bash
docker run -d --name mysql-dvd -e MYSQL_ROOT_PASSWORD=root -p 3306:3306 mysql:8.4
docker exec -i mysql-dvd mysql -uroot -proot < docs/sql/01_schema.sql
docker exec -i mysql-dvd mysql -uroot -proot < docs/sql/02_data.sql
```

## Lancer les programmes JPA

```bash
cd TestJpa
mvn compile exec:java                                          # ListActeur
mvn compile exec:java -Dexec.mainClass=app.VerifierEntites     # controle des 16 entites
```

## Partie II : generer le schema dvdshop

```bash
cd dvdshop
mvn spring-boot:run
```

Prerequis : Java 17 ou plus, Maven 3.9, MySQL 8 sur `localhost:3306` (utilisateur `root`,
mot de passe `root`, modifiable dans `persistence.xml` et `application.properties`).
