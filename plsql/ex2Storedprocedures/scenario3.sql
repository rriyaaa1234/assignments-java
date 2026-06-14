/*Scenario 3: Transfer Funds*/
CREATE or replace procedure TransferFunds(
  p_src_acc NUMBER,
  p_target_acc NUMBER
  p_amount NUMBER
)
is
v_balance NUMBER

BEGIN
/*Fetch value and store it inside variable.*/
 select balance 
 into v_balance
 from Accounts
 where AccountID=p_src_acc
  if v_balance>=p_amount then
    UPDATE Accounts set balance=balance+p_amount where AccountID=p_target_acc;
    commit;
  else

    DBMS_OUTPUT.PUT_LINE(
            'Insufficient Balance'
        );

  end if;

  end;
  /     

