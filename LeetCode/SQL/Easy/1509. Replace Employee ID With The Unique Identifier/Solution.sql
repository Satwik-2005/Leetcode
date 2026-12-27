# Write your MySQL query statement below
SELECT 
    EmployeeUNI.unique_id,
    Employees.name
FROM Employees
LEFT JOIN EMployeeUNI
on Employees.id = EmployeeUNI.id;