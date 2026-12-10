package com.charan;

public class MethodCalling 
	{
	    void method1()
	    {
	        System.out.println("This is Method 1");

	        method2();
	        method3();
	    }

	    void method2()
	    {
	        System.out.println("This is Method 2");
	    }

	    void method3()
	    {
	        System.out.println("This is Method 3");
	    }

	    public static void main(String[] args)
	    {
	        System.out.println("This is Main Method");

	        MethodCalling obj = new MethodCalling();

	        obj.method1();
	    }
	}

