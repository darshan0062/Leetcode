# Write your MySQL query statement below
 select name,unique_id
 from employees e
 left join employeeUNI u
 on e.id=u.id;