-- LeetCode 176: Second Highest Salary
-- Difficulty: Medium
-- Problem Statement:
-- Write a solution to find the second highest distinct salary from the Employee table.
-- If there is no second highest salary, return null.

SELECT 
    MAX(salary) AS SecondHighestSalary
FROM Employee
WHERE salary < (SELECT MAX(salary) FROM Employee);
