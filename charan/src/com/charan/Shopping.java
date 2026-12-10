package com.charan;

	class Shopping
	{
	    String productName;
	    double price;
	    int quantity;

	    Shopping(String name, double p, int q)
	    {
	        productName = name;
	        price = p;
	        quantity = q;
	    }

	    void display()
	    {
	        double total = price * quantity;

	        System.out.println("Product: " + productName);
	        System.out.println("Price: " + price);
	        System.out.println("Quantity: " + quantity);
	        System.out.println("Total Bill: " + total);
	    }

	    public static void main(String[] args)
	    {
	        Shopping s = new Shopping("Laptop", 50000, 2);
	        s.display();
	    }
	}

