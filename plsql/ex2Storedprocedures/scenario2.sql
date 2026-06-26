 CREATE OR REPLACE PROCEDURE UpdateEmployeeBonus
(
   p_department VARCHAR2,
   p_bonus NUMBER
)
is
BEGIN
update  Employees set salary=salary+(salary*p_bonus/100)
where Department=p_department;
 commit;
 end;
 /