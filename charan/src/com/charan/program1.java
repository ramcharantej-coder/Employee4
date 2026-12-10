package com.charan;

public class program1
{
    String name;
    int rollNo;
    String branch;
    String college;

    program1()
    {
        name = "Charan";
        rollNo = 101;
        branch = "CSE";
        college = "ABC College";
    }

    void display()
    {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Branch: " + branch);
        System.out.println("College: " + college);
    }

    public static void main(String[] args)
    {
        program1 s = new program1();
        s.display();
    }
}