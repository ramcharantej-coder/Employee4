package com.charan;

public class Student 
	
	{
	    Student()
	    {
	        System.out.println("No student details available");
	    }

	    Student(String name, int rollNo)
	    {
	        System.out.println("Name: " + name);
	        System.out.println("Roll No: " + rollNo);
	    }

	    Student(String name, int rollNo, double marks)
	    {
	        System.out.println("Name: " + name);
	        System.out.println("Roll No: " + rollNo);
	        System.out.println("Marks: " + marks);
	    }

	    public static void main(String[] args)
	    {
	        Student s1 = new Student();

	        Student s2 = new Student("Charan", 101);

	        Student s3 = new Student("Rahul", 102, 85.5);
	    }
	}

