package com.charan;
	class MobileBilling
	{
	    public static void main(String[] args)
	    {
	        int mobilePrice = 15000;

	        long bankBalance = 5000000000L;

	        float gstPercentage = 18.5F;

	        double discountPercentage = 12.5;

	        double discountAmount =
	                mobilePrice * discountPercentage / 100;

	        double discountedPrice =
	                mobilePrice - discountAmount;

	        double gstAmount =
	                discountedPrice * gstPercentage / 100;

	        double finalPrice =
	                discountedPrice + gstAmount;

	        System.out.println("Mobile Price: " + mobilePrice);

	        System.out.println("Bank Balance: " + bankBalance);

	        System.out.println("GST Percentage: " + gstPercentage);

	        System.out.println("Discount Percentage: " + discountPercentage);

	        System.out.println("Discount Amount: " + discountAmount);

	        System.out.println("GST Amount: " + gstAmount);

	        System.out.println("Final Payable Amount: " + finalPrice);
	    }
	}

