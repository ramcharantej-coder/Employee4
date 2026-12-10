package com.charan;

public class CopyCConstructor 
	{
	    int id;
	    String name;

	    CopyCConstructor(int i, String n)
	    {
	        id = i;
	        name = n;
	    }

	    CopyCConstructor(CopyCConstructor obj)
	    {
	        id = obj.id;
	        name = obj.name;
	    }

	    void display()
	    {
	        System.out.println("ID: " + id);
	        System.out.println("Name: " + name);
	    }

	    public static void main(String[] args)
	    {
	        CopyCConstructor c1 = new CopyCConstructor(101, "Charan");

	        CopyCConstructor c2 = new CopyCConstructor(c1);

	        System.out.println("Original Object:");
	        c1.display();

	        System.out.println("Copied Object:");
	        c2.display();
	    }
	}

