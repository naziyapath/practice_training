USE hcl_sql_assessment;

-- Setup sample accounts table for transaction demonstration
CREATE TABLE IF NOT EXISTS Accounts (
    Account_ID VARCHAR(10) PRIMARY KEY,
    Balance DECIMAL(10, 2) CHECK (Balance >= 0)
);

INSERT IGNORE INTO Accounts VALUES ('Account A', 20000), ('Account B', 10000);

-- Q35. Transfer 5000 from Account A to Account B and COMMIT
START TRANSACTION;
UPDATE Accounts SET Balance = Balance - 5000 WHERE Account_ID = 'Account A';
UPDATE Accounts SET Balance = Balance + 5000 WHERE Account_ID = 'Account B';
COMMIT;

SELECT * FROM Accounts;

-- Q40. Separate ROLLBACK example
START TRANSACTION;
UPDATE Accounts SET Balance = Balance - 15000 WHERE Account_ID = 'Account A';
-- Simulate an error or cancellation before completion
ROLLBACK;

SELECT * FROM Accounts;
