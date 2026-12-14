package com.charan;

public class Product1 {

	    // Instance variables
	    String productName;
	    double price;

	    // Parameterized constructor
	    Product1(String productName, double price) {
	        this.productName = productName;
	        this.price = price;
	    }

	    // Display method
	    void display() {
	        System.out.println("Product Name: " + productName);
	        System.out.println("Product Price: " + price);
	    }

	    // Main method
	    public static void main(String[] args) {

	        // Creating object
	        Product1 p1 = new Product1("Laptop", 55000.00);
	        Product1 p2 = new Product1("Iphone", 100000.00);
	        // Calling display1 method
	        p1.display();
	        p2.display();
	    }
	}
