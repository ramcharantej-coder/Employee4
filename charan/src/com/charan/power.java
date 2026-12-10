package com.charan;

public class power 
	{
	    power()
	    {
	        this(20, 10);
	    }

	    power(int a, int b)
	    {
	        System.out.println("Addition: " + (a + b));
	        System.out.println("Subtraction: " + (a - b));
	        System.out.println("Multiplication: " + (a * b));
	    }

	    public static void main(String[] args)
	    {
	        power c = new power();
	    }
	}

