package com.charan;

public class Employee2 {

    Employee2()
    {
        this(101);
        System.out.println("Default Constructor");
    }

    Employee2(int id)
    {
        this(id, "Charan");
        System.out.println("ID: " + id);
    }

    Employee2(int id, String name)
    {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
    }

    public static void main(String[] args)
    {
        Employee2 e = new Employee2();
    }
}