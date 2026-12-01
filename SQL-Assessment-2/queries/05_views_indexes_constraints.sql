USE hcl_sql_assessment;

-- Q28. Create a view for employees earning > 50000
CREATE OR REPLACE VIEW HighSalaryEmployees AS
SELECT Employee_ID, Employee_Name, Department_ID, Salary, City
FROM Employee
WHERE Salary > 50000;

-- Q29. Retrieve records from the view
SELECT * FROM HighSalaryEmployees;

-- Q30. Create an index on the City column
CREATE INDEX idx_employee_city ON Employee(City);

-- Q34. Foreign key violation test (Uncomment to test error 1452)
-- INSERT INTO Employee VALUES (99, 'TestUser', 999, 40000, 'Delhi');
