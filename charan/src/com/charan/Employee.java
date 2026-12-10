package com.charan;

class Employee 
	
	{
	    int empId;
	    String name;
	    double salary;
	    String department;

	    Employee(int id, String n, double s, String d)
	    {
	        empId = id;
	        name = n;
	        salary = s;
	        department = d;
	    }

	    void display()
	    {
	        System.out.println("Employee ID: " + empId);
	        System.out.println("Name: " + name);
	        System.out.println("Salary: " + salary);
	        System.out.println("Department: " + department);
	    }

	    public static void main(String[] args)
	    {
	        Employee e = new Employee(101, "Charan", 35000, "IT");
	        e.display();
	    }
	}

