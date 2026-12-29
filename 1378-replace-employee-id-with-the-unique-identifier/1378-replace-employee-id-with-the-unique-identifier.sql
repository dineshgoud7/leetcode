# Write your MySQL query statement below
select en.unique_id,e.name from employeeUNI en 
right join employees e
on
en.id=e.id;