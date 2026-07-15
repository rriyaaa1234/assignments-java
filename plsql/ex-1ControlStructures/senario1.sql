DECLARE
  v_age_NUMBER;
BEGIN


FOR cust IN
(
  select CustomerID,DOB from Customers
  )
  loop

  v_age:=floor(months_between(sysdate,cust.DOB)/12);
  if v_age>60 then
    update Loans
    set InterestRate=InterestRate-1
    where CustomerID=cust.CustomerID;

  end if;
 end loop;

 commit;
 end;   