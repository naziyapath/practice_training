USE hcl_sql_assessment;

-- Q18. INNER JOIN: employee names with department names
SELECT e.Employee_Name, d.Department_Name
FROM Employee e
INNER JOIN Department d ON e.Department_ID = d.Department_ID;

-- Q19. LEFT JOIN: all employees, including those without a department
SELECT e.Employee_Name, d.Department_Name
FROM Employee e
LEFT JOIN Department d ON e.Department_ID = d.Department_ID;

-- Q20. RIGHT JOIN: all departments, including those without employees
SELECT e.Employee_Name, d.Department_Name
FROM Employee e
RIGHT JOIN Department d ON e.Department_ID = d.Department_ID;

-- Q21. FULL OUTER JOIN equivalent in MySQL using UNION
SELECT e.Employee_Name, d.Department_Name
FROM Employee e
LEFT JOIN Department d ON e.Department_ID = d.Department_ID
UNION
SELECT e.Employee_Name, d.Department_Name
FROM Employee e
RIGHT JOIN Department d ON e.Department_ID = d.Department_ID;

-- Q22. Employee count for each department
SELECT Department_ID, COUNT(*) AS Employee_Count
FROM Employee
GROUP BY Department_ID;

-- Q23. Average salary for each department
SELECT Department_ID, AVG(Salary) AS Average_Salary
FROM Employee
GROUP BY Department_ID;

-- Q24. Departments having more than one employee
SELECT Department_ID, COUNT(*) AS Employee_Count
FROM Employee
GROUP BY Department_ID
HAVING COUNT(*) > 1;

-- Q25. Maximum and minimum salary
SELECT MAX(Salary) AS Max_Salary, MIN(Salary) AS Min_Salary FROM Employee;

-- Q26. Total salary expenditure by department
SELECT Department_ID, SUM(Salary) AS Total_Salary
FROM Employee
GROUP BY Department_ID;

-- Q27. Department names and count of employees earning > 50000
SELECT d.Department_Name, COUNT(e.Employee_ID) AS High_Earners
FROM Department d
LEFT JOIN Employee e ON d.Department_ID = e.Department_ID AND e.Salary > 50000
GROUP BY d.Department_Name;
