# HCL Training - SQL Assessment

* **Student Name:** Patan_naziya
* **Student ID:** 2300032461
* **Database Used:** MySQL 9.4 (MySQL Workbench)

## How to Run the Scripts
1. Open MySQL Workbench and connect to your local instance.
2. Run `database/01_create_tables.sql` to create the `hcl_sql_assessment` schema and tables.
3. Run `database/02_insert_sample_data.sql` to populate sample records.
4. Execute the scripts inside `queries/` sequentially (`03` to `06`).

## File Descriptions
* `database/01_create_tables.sql`: Creates `Department`, `Employee`, and `Project` tables with PK, FK, UNIQUE, NOT NULL, and CHECK constraints.
* `database/02_insert_sample_data.sql`: Inserts initial dataset into all tables.
* `queries/03_crud_queries.sql`: Covers INSERT, UPDATE, DELETE, and SELECT filtering (`IN`, `BETWEEN`, `LIKE`, `IS NULL`).
* `queries/04_joins_aggregations.sql`: Demonstrates INNER, LEFT, RIGHT, FULL OUTER (via UNION) joins, and `GROUP BY` / `HAVING` aggregations.
* `queries/05_views_indexes_constraints.sql`: Creates `HighSalaryEmployees` view and index on `City`.
* `queries/06_transactions.sql`: Demonstrates `START TRANSACTION`, `COMMIT`, and `ROLLBACK`.
* `ai-validation/07_ai_generated_sql_validation.md`: Documents AI query validation and fixes.

## Execution Screenshots
### Table Creation & Data Insertion
![Table Creation](screenshots/table_creation.png)

### CRUD Query Execution
![Query Execution](screenshots/query_execution.png)

### Joins & Aggregations
![Joins and Aggregations](screenshots/joins_aggregations.png)
