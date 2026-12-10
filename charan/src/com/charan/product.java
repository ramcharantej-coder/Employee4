package com.charan;

	class Product
	{
	    Product(String name)
	    {
	        System.out.println("Product: " + name);
	    }

	    Product(String name, double price)
	    {
	        System.out.println("Product: " + name);
	        System.out.println("Price: " + price);
	    }

	    Product(String name, double price, int quantity)
	    {
	        System.out.println("Product: " + name);
	        System.out.println("Price: " + price);
	        System.out.println("Quantity: " + quantity);
	        System.out.println("Total: " + (price * quantity));
	    }

	    public static void main(String[] args)
	    {
	        Product p1 = new Product("Laptop");

	        Product p2 = new Product("Mobile", 15000);

	        Product p3 = new Product("Keyboard", 1000, 2);
	    }
	}

