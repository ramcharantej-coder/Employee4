package com.charan;
class Employee4 {

    int employeeId;
    String employeeName;
    double salary;

    static int counter = 1000;

    // Parameterized Constructor
    Employee4(String employeeName, double salary) {
        this.employeeId = ++counter;
        this.employeeName = employeeName;
        this.salary = salary;
    }

    // Copy Constructor
    Employee4(Employee4 emp) {
        this.employeeId = ++counter;
        this.employeeName = emp.employeeName;
        this.salary = emp.salary;
    }

    // Display Method
    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        Employee4 e1 = new Employee4("Charan", 35000);

        Employee4 e2 = new Employee4(e1);

        Employee4 e3 = new Employee4("Rahul", 45000);

        e1.display();
        e2.display();
        e3.display();
    }
}
