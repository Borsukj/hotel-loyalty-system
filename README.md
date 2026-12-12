# Hotel Loyalty System

A Java and MySQL project for managing a hotel loyalty programme. Members earn points on their stays and can redeem them for rewards. The system models members, stays, points transactions and rewards, and uses two points rules: a standard rate of 10 points per £1 spent and a bonus rate of 20 points per £1.

This is my coursework project for **5CS019 Object-Oriented Programming** on the BSc Computer Science course at the University of Wolverhampton. It is still in progress.

## Features

**Implemented**
- **Points calculation:** a `PointsCalculator` interface with two rules. `StandardPointsCalculator` gives 10 points per £1 and `BonusPointsCalculator` gives double that (20 points per £1). Both round down to a whole number of points and reject a negative, null or missing stay amount.
- **Member database access:** `JdbcMemberRepository` uses JDBC to create, read, update and delete members in MySQL. It uses prepared statements and sets the generated database id on the new member after an insert.
- **Database configuration:** connection settings are loaded from a local `db.properties` file, so no passwords are written in the code.
- **Model classes:** `Member`, `Stay`, `Reward`, `PointsTransaction` and the `TransactionType` enum (`EARN`, `REDEEM`).
- **Database schema:** a MySQL script that creates the database and its four tables, with foreign keys and check constraints.
- **Console demo:** `Main` connects to the database, then creates, finds, lists, updates and deletes a test member, printing each result.
- **Unit tests:** 15 JUnit 5 tests for the points calculators.

**Not implemented yet**
- Saving, loading or redeeming stays, rewards and points transactions through Java code. Only members have JDBC access so far.
- Awarding calculated points to a member's balance or recording them as a transaction.
- Any user interface or web layer.

## Tech stack

- Java 25
- Maven
- MySQL, with MySQL Connector/J 9.3.0 (JDBC)
- JUnit Jupiter 5.10.1
- Javadoc

The project uses plain Java and JDBC.

## Project structure

```
hotel-loyalty-system/
├── src/
│   ├── main/java/customer_loyalty_program/
│   │   ├── Main.java                  # temporary console demo of member CRUD
│   │   ├── model/                     # Member, Stay, Reward, PointsTransaction, TransactionType
│   │   ├── points/                    # points rules (interface, abstract class, two implementations)
│   │   ├── database/                  # DbConnector, DbCredentials
│   │   └── repository/                # MemberRepository, JdbcMemberRepository, RepositoryException
│   └── test/java/customer_loyalty_program/
│       └── points/                    # JUnit tests for the points calculators
├── schema.sql                         # creates the MySQL database and tables
├── db.properties.example              # template for local database settings
├── pom.xml                            # Maven build and dependencies
└── JavadocHTML/                       # generated Javadoc (open index.html)
```

## OOP concepts used

| Concept | Where it appears |
| --- | --- |
| Interface | `PointsCalculator` defines how points are calculated for a stay. `MemberRepository` defines the CRUD operations for members. |
| Abstract class | `AbstractPointsCalculator` implements `PointsCalculator`. It holds the shared calculation (10 points per £1 × a multiplier, rounded down) and leaves the multiplier to its subclasses through the abstract `getMultiplier()` method. |
| Inheritance | `StandardPointsCalculator` and `BonusPointsCalculator` extend `AbstractPointsCalculator`. `RepositoryException` extends `RuntimeException`. |
| Polymorphism | Code can use a `PointsCalculator` reference without knowing which rule is behind it. For a £100 stay, the standard rule gives 1,000 points and the bonus rule gives 2,000. The same applies to `MemberRepository` and `JdbcMemberRepository`. |
| Encapsulation | Model classes keep their fields `private` and expose them through getters and setters. The SQL statements in `JdbcMemberRepository` are private constants. |

## Database

`schema.sql` creates the `hotel_loyalty_system` database with four tables:

| Table | Contents |
| --- | --- |
| `members` | Member details and `points_balance`. `email` must be unique. |
| `stays` | Hotel stays: check-in and check-out dates, room type, total amount and points earned. |
| `points_transactions` | Points earned or redeemed (`EARN` / `REDEEM`), with a description and date. |
| `rewards` | Rewards that can be redeemed, with a points cost and an availability flag. |

Relationships and constraints:
- Each stay belongs to one member (`stays.member_id` references `members.id`).
- Each points transaction belongs to one member (`points_transactions.member_id` references `members.id`).
- Both foreign keys use `ON DELETE RESTRICT`, so a member who has stays or transactions cannot be deleted.
- Check constraints stop a stay having a negative amount or negative points, and require the check-out date to be after the check-in date. Transaction points cannot be negative.
- The `rewards` table is not linked to the other tables by a foreign key.

## Getting started

### Prerequisites

- JDK 25
- Maven 3.9 or later
- MySQL server
- IntelliJ IDEA (optional)

### 1. Clone the repository

```bash
git clone https://github.com/Borsukj/hotel-loyalty-system.git
cd hotel-loyalty-system
```

### 2. Create the database

Run `schema.sql` in MySQL, for example:

```bash
mysql -u root -p < schema.sql
```

The script uses `CREATE ... IF NOT EXISTS`, so it is safe to run more than once.

### 3. Add your database settings

Copy the template into `src/main/resources/` and name the copy `db.properties`:

```bash
mkdir -p src/main/resources
cp db.properties.example src/main/resources/db.properties
```

Then edit `src/main/resources/db.properties` with your own MySQL details:

```properties
db.url=jdbc:mysql://localhost:3306/hotel_loyalty_system
db.user=your_mysql_user
db.password=your_mysql_password
```

`src/main/resources/db.properties` is listed in `.gitignore`, so it will not be committed.

### 4. Build and run

**Maven (command line):**

```bash
mvn compile
mvn dependency:copy-dependencies -DoutputDirectory=target/dependency
java -cp "target/classes:target/dependency/*" customer_loyalty_program.Main
```

**IntelliJ IDEA:** open the project folder (IntelliJ picks up `pom.xml` as a Maven project), set the Project SDK to JDK 25, then run `Main.java`.

The demo prints a message when it connects, then the result of each member operation:

```
Connected to database successfully
1. Created member with id: ...
2. Found by id: jakub.<timestamp>@example.com
3. Total members: ...
4. Updated: true
   New phone number: 07999999999
5. Deleted: true
   Still exists? false
```

## Running the tests

```bash
mvn test
```

The tests cover the standard and bonus points rules (normal amounts, zero amounts, rounding down, and invalid input) and check that both calculators are used polymorphically. They do not need a database.

## Javadoc

Generate the documentation with:

```bash
javadoc -d JavadocHTML -sourcepath src/main/java -subpackages customer_loyalty_program
```

A generated copy is already committed in [`JavadocHTML/`](JavadocHTML/). Open `JavadocHTML/index.html` in a browser to read it.

## Status and planned next steps

This is a work in progress. The points rules, the database schema and member CRUD are in place. Planned next steps:

- Add JDBC repositories for stays, points transactions and rewards, in the same style as `JdbcMemberRepository`.
- Link the points calculators to stays, so that points earned on a stay are added to the member's balance and recorded as an `EARN` transaction.
- Add reward redemption, recorded as a `REDEEM` transaction.
- Add tests for the repository classes.
- Possibly add a Spring Boot web layer later.
