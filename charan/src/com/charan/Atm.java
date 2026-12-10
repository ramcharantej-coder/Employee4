package com.charan;

class Atm
{
    String name;
    int pin;
    double balance;

    Atm(String n, int p, double b)
    {
        name = n;
        pin = p;
        balance = b;
    }

    void display()
    {
        System.out.println("Account Holder: " + name);
        System.out.println("PIN: " + pin);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args)
    {
        Atm a = new Atm("Charan", 1234, 50000);
        a.display();
    }
}