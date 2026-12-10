package com.charan;

public class BankAccount 
	{
	    BankAccount(String name)
	    {
	        System.out.println("Account Holder: " + name);
	    }

	    BankAccount(String name, double balance)
	    {
	        System.out.println("Account Holder: " + name);
	        System.out.println("Balance: " + balance);
	    }

	    BankAccount(String name, double balance, long accNo)
	    {
	        System.out.println("Account Holder: " + name);
	        System.out.println("Balance: " + balance);
	        System.out.println("Account Number: " + accNo);
	    }

	    public static void main(String[] args)
	    {
	        BankAccount b1 = new BankAccount("Charan");

	        BankAccount b2 = new BankAccount("Rahul", 25000);

	        BankAccount b3 = new BankAccount("Kiran", 50000, 123456789L);
	    }
	}

