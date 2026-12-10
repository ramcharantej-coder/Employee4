package com.charan;

public class Book {
	 String title;
	    double price;

	    // Parameterized Constructor
	    Book(String title, double price) {
	        this.title = title;
	        this.price = price;
	    }

	    // Display Method
	    void display() {
	        System.out.println("Book Title: " + title);
	        System.out.println("Book Price: " + price);
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
        // Creating an object
        Book b1 = new Book("Java Programming", 550.50);
        Book b2 = new Book("programming with c",400.00);
        // Calling display method
        b1.display();
        b2.display();
    }
}