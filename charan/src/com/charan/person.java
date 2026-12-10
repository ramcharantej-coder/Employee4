package com.charan;

public class person 
	
	{
	    person()
	    {
	        this("Charan");
	    }

	    person(String name)
	    {
	        this(name, 22);
	    }

	    person(String name, int age)
	    {
	        this(name, age, "Hyderabad");
	    }

	    person(String name, int age, String city)
	    {
	        System.out.println("Name: " + name);
	        System.out.println("Age: " + age);
	        System.out.println("City: " + city);
	    }

	    public static void main(String[] args)
	    {
	        person p = new person();
	    }
	}

