package com.charan;

public class Calculator {
	
	    Calculator(int a, int b)
	    {
	        System.out.println("Addition: " + (a + b));
	    }

	    Calculator(int a, int b, int c)
	    {
	        System.out.println("Addition: " + (a + b + c));
	    }

	    Calculator(double a, double b)
	    {
	        System.out.println("Multiplication: " + (a * b));
	    }

	    public static void main(String[] args)
	    {
	        Calculator c1 = new Calculator(10, 20);
	        Calculator c2 = new Calculator(10, 20, 30);
	        Calculator c3 = new Calculator(5.5, 2.0);
	    }
	}

