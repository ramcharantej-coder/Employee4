package com.charan;

	class Counter
	{
	    static int count = 0;

	    Counter()
	    {
	        count++;
	    }

	    public static void main(String[] args)
	    {
	        Counter c1 = new Counter();
	        Counter c2 = new Counter();
	        Counter c3 = new Counter();
	        Counter c4 = new Counter();
	        Counter c5 = new Counter();

	        System.out.println("Total Objects Created: " + count);
	    }
	}

