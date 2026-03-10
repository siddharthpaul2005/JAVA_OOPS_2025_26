package com.bank.accounts;

import java.io.FileWriter;
import java.io.IOException;
public class Account
{
    public String accountNumber;
    public double balance;

    //constructor to initialise the things


    public Account(String accountNumber, double balance)
    {
        this.accountNumber= accountNumber;
        this.balance=balance;
    }

    // eta money account e add korbe
    public void deposit(double amount)
    {
        balance= balance+amount;
        transactionwriter("deposited monei is : "+amount+" balance - "+balance);
    }
    //substract money
    public void withdraw(double amount ) throws IOException
    {
        balance -= amount;
        transactionwriter("withdrawn monei is : "+amount+ " balance - "+balance);
    }

    public void transactionwriter(String text)
    {
        try{
            FileWriter fw=new FileWriter("transaction.txt",true);
            fw.write(accountNumber+ " : "+text+"\n");
            fw.close();
        }
        catch(IOException e)
        {
            System.out.println("Error my friend");
        }

    }
}