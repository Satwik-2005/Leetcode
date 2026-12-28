# Write your MySQL query statement below
SELECT DISTINCT emp.name
FROM Employee emp
LEFT JOIN EMployee e
ON emp.id = e.managerID
WHERE Ce.managerId >= 5;