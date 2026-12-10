package com.charan;

public class Box 
{
    Box()
    {
        int volume = 1 * 1 * 1;
        System.out.println("Default Volume: " + volume);
    }

    Box(int side)
    {
        int volume = side * side * side;
        System.out.println("Cube Volume: " + volume);
    }

    Box(int length, int breadth, int height)
    {
        int volume = length * breadth * height;
        System.out.println("Box Volume: " + volume);
    }

    public static void main(String[] args)
    {
        Box b1 = new Box();

        Box b2 = new Box(5);

        Box b3 = new Box(10, 5, 4);
    }
}