package com.charan;

public class Rectangle 
	{
	    int length;
	    int breadth;

	    Rectangle(int l, int b)
	    {
	        length = l;
	        breadth = b;

	        int area = length * breadth;
	        int perimeter = 2 * (length + breadth);

	        System.out.println("Area: " + area);
	        System.out.println("Perimeter: " + perimeter);
	    }

	    public static void main(String[] args)
	    {
	        Rectangle r = new Rectangle(10, 5);
	    }
	}

