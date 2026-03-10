package com.bank.main;

import com.bank.accounts.SavingsAccount;
import com.bank.exception.InsufficientBalanceException;

import java.io.IOException;
import java.util.*;
public class Main
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner ( System.in);
        System.out.println("Enter your account name : ");
        String s= sc.nextLine();
        System.out.println("Enter the amount you had : ");
        int amt= sc.nextInt();
        SavingsAccount account= new SavingsAccount(s,amt);

        System.out.println("Enter the amount you want to deposit :");
        int new_amt=sc.nextInt();

        account.deposit(new_amt);
        try
        {
            account.withdraw(2000.00);
            account.withdraw(6000.00);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Transaction Completed");
    }
}