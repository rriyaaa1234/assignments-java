ALTER TABLE customers
add isVip VARCHAR2(5);
BEGIN FOR cust in(
  select CustomerID,
    Balance
  from customers
) loop if cust.Balance > 10000 then
update customers
set isVip = 'true'
where CustomerID = cust.CustomerID;
end if;
end loop;
commit;
end;