# Exercices d'Évaluation — Hibernate / JPA

Three Java/Maven projects practicing Hibernate ORM concepts: entity mapping, relationships, named queries, and inheritance.

---

## Prerequisites

- Java 8+
- Maven 3+
- A running MySQL (or compatible) database
- Update `hibernate.cfg.xml` in each project with your DB credentials

## Exercice 1 — E-Commerce (Orders & Products)

**Package:** `hibernateSir`

Models a simple e-commerce catalog with categories, products, orders, and order lines.

**Entities:**
- `Categorie` — product category
- `Produit` — product with price, linked to a category
- `Commande` — purchase order with a date
- `LigneCommandeProduit` — join table (composite key `CommandeProduitPk`) linking orders and products with a quantity

**Key features:**
- Composite primary key via `@EmbeddedId`
- Named HQL queries on `Produit`: find by category, find by date range, find by order
- Native SQL query: find products above a given price
- `ProduitService.findBetweenDates(d1, d2)` — finds all products ordered within a date range

---

## Exercice 2 — Project Management (Employees & Tasks)

Models a company's project management system using **composition** — employees, projects, tasks, and task assignments are distinct entities linked through associations.

**Entities:**
- `Employe` — employee (name, first name, phone)
- `Projet` — project with start/end dates and a lead employee
- `Tache` — task with planned dates, price, and linked project
- `EmployeTache` — assignment table (composite key `EmployeTachePk`) with actual start/end dates

**Key features:**
- Composite primary key via `@EmbeddedId`
- `EmployeService.findTachesByEmploye()` — tasks assigned to an employee
- `EmployeService.findProjetsByEmploye()` — projects an employee leads
- `ProjetService.findTachesByProjet()` — all tasks in a project
- `ProjetService.findTachesRealiseesByProjet()` — completed tasks (with real dates)
- `TacheService.findTachesExpensives()` — tasks costing more than 1000 DH
- `TacheService.findTachesBetweenDates(d1, d2)` — tasks finishing within a date range

---

## Exercice 3 — Marriage Registry (Inheritance & Many-to-Many)

**Package:** `gestion-reservations`

Models persons, marriages, and family relationships using **Hibernate inheritance** — `Homme` and `Femme` both extend an abstract `Personne` class mapped with the `JOINED` strategy.

**Entities:**
- `Personne` *(abstract)* — base class with name, phone, address, date of birth; uses `JOINED` inheritance strategy
- `Homme` — extends `Personne`
- `Femme` — extends `Personne`
- `Mariage` — links a `Homme` and a `Femme` with marriage/divorce dates and number of children; composite key `MariagePk`

**Key features:**
- `HommeService.findEpouses(id, d1, d2)` — wives of a man between two dates
- `FemmeService.findEnfants(id, d1, d2)` — number of children for a woman in a period
- `FemmeService.findFemmesMarieesAuMoinsDeux()` — women married at least twice
- `HommeService.getNbrHommesMariesQuatreFemmes(d1, d2)` — count of men married to 4 women in a period
- `HommeService.afficherMariagesByHomme(id)` — full marriage details for a given man

---

## Project Structure.

```
Exercice X Evaluation/
├── pom.xml
└── src/
    └── main/
        ├── java/org/example/
        │   ├── Main.java
        │   ├── entities/       ← JPA entity classes
        │   ├── dao/            ← IDao generic interface
        │   ├── service/        ← AbstractFacade + specific services
        │   └── util/           ← HibernateUtil (SessionFactory)
        └── resources/
            └── hibernate.cfg.xml
```
