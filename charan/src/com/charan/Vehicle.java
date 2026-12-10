package com.charan;

class Vehicle
{
    Vehicle()
    {
        this("Toyota");
    }

    Vehicle(String brand)
    {
        this(brand, "Fortuner");
    }

    Vehicle(String brand, String model)
    {
        this(brand, model, 3500000);
    }

    Vehicle(String brand, String model, double price)
    {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args)
    {
        Vehicle v = new Vehicle();
    }
}