package com.charan;

public class Electri 
{


    String customerName;
    int units;

    Electri(String name, int u)
    {
        customerName = name;
        units = u;
    }

    void calculate()
    {
        double bill;

        if (units <= 100)
            bill = units * 2;
        else if (units <= 200)
            bill = (100 * 2) + (units - 100) * 3;
        else
            bill = (100 * 2) + (100 * 3) + (units - 200) * 5;

        System.out.println("Customer: " + customerName);
        System.out.println("Units: " + units);
        System.out.println("Electricity Bill: " + bill);
    }

    public static void main(String[] args)
    {
        Electri e = new Electri("Charan", 250);
        e.calculate();
    }
}