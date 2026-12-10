package com.charan;

public class Student2 

{
    Student2()
    {
        this("Charan");
        System.out.println("No Argument Constructor");
    }

    Student2(String name)
    {
        System.out.println("Student Name: " + name);
    }

    public static void main(String[] args)
    {
        Student s = new Student();
    }
}