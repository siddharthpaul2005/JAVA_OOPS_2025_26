package com.bank.accounts;
import com.bank.exception.InsufficientBalanceException;

import java.io.IOException;
public class SavingsAccount extends Account
{
    public SavingsAccount(String accountNumber, double balance)
    {
        super(accountNumber, balance);
    }
    public void withdraw(double amount) throws IOException
    {
        if(amount>balance)
        {
            throw new InsufficientBalanceException(" you dont have enough money");
        }
        balance = balance- amount;
        transactionwriter("withdraws : "+amount);
    }
}