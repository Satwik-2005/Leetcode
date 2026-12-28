# Write your MySQL query statement below
SELECT emp.name
FROM Employee emp
INNER JOIN Employee e
ON emp.id = e.managerID
GROUP BY emp.name, emp.id
HAVING COUNT(e.id) >= 5;