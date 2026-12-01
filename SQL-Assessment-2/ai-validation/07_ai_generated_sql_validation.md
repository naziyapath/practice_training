# AI-Assisted SQL Generation & Validation

## 1. Debugging Incomplete AI Aggregation (Q43)
* **AI Generated Query:** `SELECT Department_ID, AVG(Salary) FROM Employee;`
* **Issue Identified:** In SQL, selecting a non-aggregated column (`Department_ID`) alongside an aggregate function (`AVG(Salary)`) without a `GROUP BY` clause throws a syntax/grouping error (`ONLY_FULL_GROUP_BY`).
* **Corrected Query:**
```sql
SELECT Department_ID, AVG(Salary) AS Average_Salary
FROM Employee
GROUP BY Department_ID;
```

## 2. Fixing Wrong Join Type (Q44)
* **Requirement:** Show every department, including departments without employees.
* **AI Error:** Used `INNER JOIN`, which excludes departments with zero employees.
* **Corrected Query:**
```sql
SELECT d.Department_Name, e.Employee_Name
FROM Department d
LEFT JOIN Employee e ON d.Department_ID = e.Department_ID;
```

## 3. Employees Earning Above Overall Average (Q45)
```sql
SELECT Employee_Name, Salary
FROM Employee
WHERE Salary > (SELECT AVG(Salary) FROM Employee);
```

## 4. Department Summary Query Validation (Q46 & Task 6)
* **Validated Query:**
```sql
SELECT 
    d.Department_Name,
    COUNT(e.Employee_ID) AS Employee_Count,
    COALESCE(AVG(e.Salary), 0) AS Average_Salary,
    COALESCE(MAX(e.Salary), 0) AS Max_Salary
FROM Department d
LEFT JOIN Employee e ON d.Department_ID = e.Department_ID
GROUP BY d.Department_Name;
```
* **Validation Checklist:**
    * [x] Uses `LEFT JOIN` so departments with 0 employees are included.
    * [x] Uses `COUNT(e.Employee_ID)` instead of `COUNT(*)` so empty departments return `0` instead of `1`.
    * [x] Uses `COALESCE` to handle `NULL` values cleanly.
