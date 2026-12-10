package com.charan;

public class mobile 
{
    String brand;
    int price;
    String color;

    void display()
    {
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Color: " + color);
    }

    public static void main(String[] args)
    {
        mobile m = new mobile();
        m.display();
    }
}