# Hibernate Retail Inventory System – CRUD Demo

A complete Hibernate 5 + JPA project demonstrating **full CRUD operations**  
and all **three ID generation strategies** (AUTO, IDENTITY, SEQUENCE).

---

## Project Structure

```
HibernateInventory/
├── pom.xml
└── src/main/
    ├── java/com/retail/inventory/
    │   ├── entity/
    │   │   ├── ProductAuto.java        ← GenerationType.AUTO
    │   │   ├── ProductIdentity.java    ← GenerationType.IDENTITY
    │   │   └── ProductSequence.java    ← GenerationType.SEQUENCE (starts at 100)
    │   ├── dao/
    │   │   └── ProductDAO.java         ← addProduct, getById, getAll, updatePrice,
    │   │                                  updateQuantity, deleteProduct
    │   ├── util/
    │   │   └── HibernateUtil.java      ← SessionFactory singleton
    │   └── main/
    │       ├── InventoryApp.java       ← Full CRUD walkthrough (run this first)
    │       └── IDStrategyDemo.java     ← ID strategy comparison demo
    └── resources/
        ├── hibernate.cfg.xml           ← H2 in-memory DB config
        └── logback.xml                 ← Console logging config
```

---

## Quick Start – Eclipse

1. **Import the project**  
   `File → Import → Existing Maven Projects → Browse to unzipped folder → Finish`

2. **Let Maven download dependencies** (internet required once)  
   Right-click project → `Maven → Update Project` → OK

3. **Run the CRUD demo**  
   Open `InventoryApp.java` → Right-click → `Run As → Java Application`

4. **Run the ID strategy comparison**  
   Open `IDStrategyDemo.java` → Right-click → `Run As → Java Application`

> **No database installation needed.** The project uses **H2 in-memory**,  
> which is bundled as a Maven dependency and auto-configured.

---

## ID Generation Strategies

| Strategy  | Entity             | How it works                            | Expected IDs (H2)  |
|-----------|--------------------|-----------------------------------------|--------------------|
| `AUTO`    | `ProductAuto`      | Hibernate picks best for the dialect    | 1, 2, 3 …          |
| `IDENTITY`| `ProductIdentity`  | DB AUTO_INCREMENT / IDENTITY column     | 1, 2, 3 …          |
| `SEQUENCE`| `ProductSequence`  | DB SEQUENCE object (`initialValue=100`) | 100, 101, 102 …    |

---

## Switching to MySQL

1. In `pom.xml` add the MySQL connector dependency:
```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>8.3.0</version>
</dependency>
```

2. In `hibernate.cfg.xml` update:
```xml
<property name="hibernate.connection.driver_class">com.mysql.cj.jdbc.Driver</property>
<property name="hibernate.connection.url">jdbc:mysql://localhost:3306/retail_db?useSSL=false</property>
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">your_password</property>
<property name="hibernate.dialect">org.hibernate.dialect.MySQL8Dialect</property>
```

3. Create the database in MySQL:
```sql
CREATE DATABASE retail_db;
```

---

## CRUD Operations Summary

| Operation | Method | Description |
|-----------|--------|-------------|
| **Create** | `dao.addProduct(product)` | Inserts a new product, returns generated ID |
| **Read**   | `dao.getProductById(id)` | Fetches one product by primary key |
| **Read All**| `dao.getAllProducts()` | Returns all products ordered by ID |
| **Update** | `dao.updatePrice(id, price)` | Updates price of a product |
| **Update** | `dao.updateQuantity(id, qty)` | Updates stock quantity |
| **Delete** | `dao.deleteProduct(id)` | Removes a discontinued product |

---

## Technologies Used

- **Java 11**
- **Hibernate 5.6** (ORM)
- **JPA Annotations** (`@Entity`, `@Table`, `@Id`, `@GeneratedValue`, `@Column`)
- **H2 Database** (in-memory, zero-install)
- **Maven** (dependency management)
- **SLF4J + Logback** (logging)
