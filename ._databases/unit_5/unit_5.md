# Normalization

## Contents

- What normalization is and why we need it
- Redundant data and inconsistent dependencies
- Anomalies: insertion, deletion and update
- First normal form (1NF)
- Functional dependencies
- Second normal form (2NF)
- Third normal form (3NF)
- Beyond 3NF (scope of this unit)
- Cheat sheet
- Practice exercises (solved)

## What normalization is

**Normalization** is the process of organizing the data in a database: creating tables and setting the relationships between them following rules that protect the data and make the database more flexible, by removing **redundancy** and **inconsistent dependencies**.

| Problem | Meaning | Example |
|---|---|---|
| **Redundant data** | The same data is repeated in several rows or tables. It wastes space and makes maintenance harder, because a change must be made everywhere | A student's address stored in several tables instead of only in STUDENTS |
| **Inconsistent dependency** | An attribute in a table that does not depend on that table's primary key | The number of hours of a module stored in STUDENTS. Hours depend on the module, so they belong in MODULES |

The formal rules are the **normal forms**. There are six, plus Boyce-Codd. When a database passes the rules of the first, it is in 1NF; when it passes the second, it is in 2NF, and so on.

| Normal form | Notation |
|---|---|
| First normal form | 1NF |
| Second normal form | 2NF |
| Third normal form | 3NF |

In practice only the first three are usually applied: a database in **3NF** is considered correctly designed. Real-world cases don't always allow a perfect design, and normalizing adds tables. If the first three rules aren't met, the application using the database has to deal with redundant data and inconsistent dependencies itself.

> **Scope note:** I'm aware that normalization goes further than 3NF (Boyce-Codd, 4NF, 5NF and 6NF). Following the teacher's guidance, in this unit we only work up to **3NF**, so these notes stop there.

## Anomalies

Anomalies are database states that are not valid in the real world. Example: each teacher has a department and the groups they teach.

| Anomaly | What happens | Example |
|---|---|---|
| **Insertion** | You can't add data because other data is missing | `Group` doesn't allow nulls, so a new teacher without a group can't be inserted |
| **Deletion** | Deleting some data unintentionally deletes other data | Group 1C is removed, and teacher José and the IT department disappear with it |
| **Update** | Redundancy plus a partial update leaves inconsistent data | Alejandro's department is stored twice; if only one row is updated, the data is wrong |

Normalization is what prevents these anomalies.

## First normal form (1NF)

Design rules for 1NF:

| Rule | Meaning |
|---|---|
| Single-valued attributes | Each column holds one value. No multivalued fields |
| The attribute domain doesn't change | All values in a column are of the same type (no names inside a `birthDate` column) |
| Unique column names | Duplicate names confuse the DBMS |
| Order doesn't matter | The order in which rows are stored is irrelevant |

A database is in **1NF** if:

- Every attribute of every table holds a single **atomic** value (no multivalued attributes).
- Every row is unique.

### Example: school enrolments

Initial design of MODULES (primary key: module code). Looking at it, `NIA`, `Name`, `Surname`, `Grade`, `Sitting` and `Hours` hold several values per module, so it is **not** in 1NF.

Fix: move the repeating data (the students) to a new table, ENROLMENTS.

```text
MODULES (module_code, module_name, ...)
ENROLMENTS (module_code, NIA, name, surname, grade, sitting, hours)
            PK = (module_code, NIA)
```

When moving to 1NF, the new tables usually get a **composite primary key** made of two attributes: the key of the original table plus the key of the moved data. There is still a lot of repeated information.

## Functional dependencies

Introduced by **E. F. Codd**. A **functional dependency** is the relationship between attributes of the same table: an attribute depends functionally on another if it needs that other attribute's value to have a specific value.

```text
NIA → name, surname       (knowing the NIA tells you the name and surname)
module_code → hours       (knowing the module tells you its hours)
```

- **2NF** checks dependencies between parts of the primary key and the non-key attributes. Only tables with a **composite** key need checking.
- **3NF** checks dependencies between **non-key** attributes. If there are any, the table mixes several entities and must be split.

## Second normal form (2NF)

A table is in **2NF** if:

- It is in 1NF.
- Every non-key attribute depends on the **whole** primary key, not just part of it.

A table in 1NF with a **simple** key is automatically in 2NF.

In the example, MODULES is already in 2NF (simple key). ENROLMENTS has a composite key, so we check it:

- `name` and `surname` depend only on `NIA`, not on the full key → move them to a new table STUDENTS with `NIA` as key.
- `hours` depends only on `module_code` → move it back to MODULES.

```text
MODULES (module_code, module_name, hours, cycle_code, cycle_name, cycle_hours, cycle_family)
STUDENTS (NIA, name, surname)
ENROLMENTS (module_code, NIA, grade, sitting)
```

## Third normal form (3NF)

If a non-key attribute depends on another non-key attribute, the table probably holds data about more than one entity.

A table is in **3NF** if:

- It is in 2NF.
- Non-key attributes are independent of each other (no attribute depends on another non-key attribute).

In the example, ENROLMENTS and STUDENTS are in 3NF, but MODULES is not: `cycle_name`, `cycle_hours` and `cycle_family` depend on `cycle_code`, which is not the key. Move them to a new table CYCLES.

```text
CYCLES (cycle_code, cycle_name, cycle_hours, cycle_family)
MODULES (module_code, module_name, hours, cycle_code → CYCLES)
STUDENTS (NIA, name, surname)
ENROLMENTS (module_code → MODULES, NIA → STUDENTS, grade, sitting)
```

A database is in a normal form when **all** its tables are.

## Beyond 3NF

Higher normal forms exist (BCNF, 4NF, 5NF and 6NF), but under the teacher's guidance this unit only goes as far as **3NF**. A database in 3NF is the target for every exercise in these notes.

## Cheat sheet

| Form | Requirement | Typical fix |
|---|---|---|
| **1NF** | Atomic values, unique rows | Move repeating groups to a new table (composite key) |
| **2NF** | 1NF + no partial dependency on a composite key | Move attributes that depend on part of the key |
| **3NF** | 2NF + no dependency between non-key attributes | Move transitive attributes to a new table |

Quick tests:

- Is there a cell with several values? → not 1NF.
- Composite key and an attribute that depends on only one part of it? → not 2NF.
- A non-key attribute that depends on another non-key attribute? → not 3NF.
- Simple key in 1NF? → already 2NF.

## Practice exercises (solved)

**1. What normal form is this table in?**

```text
ORDERS (order_id, customer_id, customer_name, date)
```

Simple key, atomic values → 1NF and 2NF. But `customer_name` depends on `customer_id` (non-key) → **not 3NF**.

Fix:

```text
CUSTOMERS (customer_id, customer_name)
ORDERS (order_id, customer_id → CUSTOMERS, date)
```

**2. Partial dependency.**

```text
ORDER_LINES (order_id, product_id, quantity, product_price)
PK = (order_id, product_id)
```

`product_price` depends only on `product_id` → **not 2NF**.

Fix:

```text
PRODUCTS (product_id, product_price)
ORDER_LINES (order_id, product_id → PRODUCTS, quantity)
```

**3. Which anomaly is it?** A new course can't be stored until a student enrols in it → **insertion anomaly**.

## Case Studies

### Case study: shipping company with customers

Task: turn this E/R diagram into the relational model and normalize it.

<img width="1060" height="680" alt="E/R diagram in English: customer buys ships, ship hierarchy (cargo and cruise) and cruise cabins" src="https://github.com/user-attachments/assets/5df1e1f1-7062-41ad-a0f0-f5d94888c3af" />

Original version from class (in Spanish):

<img width="1060" height="680" alt="Original E/R diagram in Spanish: customer buys ships, ship hierarchy (cargo and cruise) and cruise cabins" src="https://github.com/user-attachments/assets/97f068c6-89c2-418b-8ef6-c19cc2f1710b" />

It is the same company as in Exercise 1 of [unit 4](../unit_4/unit_4.md), plus a CUSTOMER entity with a multi-valued phone.

My solution:

- CUSTOMER (<ins>customer_code</ins>, name)
- PHONE (<ins>*customer_code*</ins>, <ins>phone</ins>) `customer_code → CUSTOMER`
- CARGO_SHIP (<ins>ship_no</ins>, *customer_code*, name, build_date, length, tonnage, volume, m2) `customer_code → CUSTOMER`
- CRUISE_SHIP (<ins>ship_no</ins>, *customer_code*, name, build_date, length, passengers, crew) `customer_code → CUSTOMER`
- CABIN (<ins>*ship_no*</ins>, <ins>cabin_code</ins>, berths, price) `ship_no → CRUISE_SHIP`

How I got there:

| Element in the diagram | What I did |
|---|---|
| Ship hierarchy (cargo / cruise) | Option C (unit 4): one table per subtype, each with the common attributes of the ship. No supertype table |
| `buys`, 1:N with the customer side (1,1) | Propagate `customer_code` to the ship side. With option C there is no SHIP table, so the FK goes into both subtype tables |
| `has`, 1:N between cruise ship and cabin | CABIN takes `ship_no` as part of its PK, because a cabin code can be repeated on different ships |
| Multi-valued phone | New table PHONE. Its PK is made of both columns |

Normalization check:

| Form | Result |
|---|---|
| 1NF | The only multi-valued attribute was the phone, and it already has its own table |
| 2NF | Only PHONE and CABIN have a composite key. PHONE has no other columns, and in CABIN `berths` and `price` depend on the ship and the cabin code together |
| 3NF | No non-key attribute depends on another non-key attribute |

The tables come out of the transformation already in 3NF, so nothing has to be split.

-----------------------------------

### Case study: teachers, modules and students

Task: turn this E/R diagram into the relational model and normalize it up to 3NF.

<img width="1000" height="540" alt="E/R diagram: teachers teach modules, students enrol in modules, a student represents other students" src="https://github.com/user-attachments/assets/667c0004-b76c-442a-bc31-815efc4a592a" />

My solution:

<img width="900" height="400" alt="Normalized tables: TEACHERS, TOWN, PHONE, MODULES, ENROLMENT and STUDENT" src="https://github.com/user-attachments/assets/fba943bd-2375-4b8c-a51b-313bd7110b42" />

Normalization, step by step:

| Form | What I did |
|---|---|
| 1NF | `phone` is multi-valued, so it goes to its own table PHONE. The composite attributes (`address`, `full_name`, `surnames`) are split into simple columns |
| 2NF | PHONE and ENROLMENT are the only tables with a composite key, and they have no non-key columns, so there are no partial dependencies |
| 3NF | In TEACHERS, `province` depends on `town`, which is not the key. I moved both to a new table TOWN and left `town` in TEACHERS as a foreign key |

Why `town` is the key of TOWN and not `province`: a town belongs to one province (Campanillas is always in Málaga), but a province has many towns. So `town → province` holds, and `province → town` does not.
