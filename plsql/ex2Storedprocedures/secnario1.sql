create or replace procedure processMonthlyInterest
is
BEGIN
  update Accounts set Balance=Balance+(Balance*0.01) where AccountType='savings';

  commit;
  end;