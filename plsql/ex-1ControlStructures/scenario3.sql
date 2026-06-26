BEGIN
for loan_rec in(
  select
  1.LoanID,
  c.Name,
  1.EndDate
  from Loans 1
  join customers c on 1.CustomerID=c.CustomerID where 1.EndDate between sysdate and sysdate+30
)

loop
DBMS_OUTPUT.PUT_LINE('Remainder:'  || loan_rec.Name
            || ' Loan Due On '
            || TO_CHAR(loan_rec.EndDate,'DD-MON-YYYY'));

end loop;
end;            