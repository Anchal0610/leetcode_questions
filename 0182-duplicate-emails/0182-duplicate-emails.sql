# Write your MySQL query statement below
Select email as Email
FROM Person
GROUP BY email
HAVING COUNT(id) > 1
