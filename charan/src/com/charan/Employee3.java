package com.charan;

public class Employee3 
{
    static String company = "TCS";

    int empId;
    String empName;
    double salary;

    Employee3(int id, String name, double s)
    {
        empId = id;
        empName = name;
        salary = s;
    }

    void display()
    {
        System.out.println("Company: " + company);
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args)
    {
        Employee3 e1 = new Employee3(101, "Charan", 50000);
        Employee3 e2 = new Employee3(102, "Rahul", 30000);

        e1.display();

        System.out.println("----------------");

        e2.display();
    }
}