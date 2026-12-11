package com.charan;

public class car {
		    
		    String brand;
		    String model;
		    int year;

		    // 3-parameter constructor
		    car(String brand, String model, int year) {
		        this.brand = brand;
		        this.model = model;
		        this.year = year;
		    }

		    // 2-parameter constructor
		    car(String brand, String model) {
		        this(brand, model, 2026);
		    }

		    // Display method
		    void display() {
		        System.out.println("Car Brand: " + brand);
		        System.out.println("Car Model: " + model);
		        System.out.println("Car Year: " + year);
		    }

		    public static void main(String[] args) {

		        car c1 = new car("Toyota", "Fortuner");
		        car c2 = new car("BMW", "X5", 2025);

		        System.out.println("Car 1 Details:");
		        c1.display();

		        System.out.println("\nCar 2 Details:");
		        c2.display();
		    
		}
}
