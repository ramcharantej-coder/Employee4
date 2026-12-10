package com.charan;

public class Admission 

{
    String studentName;
    String courseName;
    double fee;

    Admission(String name, String course, double f)
    {
        studentName = name;
        courseName = course;
        fee = f;
    }

    void display()
    {
        System.out.println("Student Name: " + studentName);
        System.out.println("Course: " + courseName);
        System.out.println("Admission Fee: " + fee);
    }

    public static void main(String[] args)
    {
        Admission a = new Admission("Charan", "Java Full Stack", 45000);
        a.display();
    }
}
