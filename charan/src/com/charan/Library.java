package com.charan;

	class Library
	{
	    int bookId;
	    String bookName;
	    String authorName;

	    Library(int id, String book, String author)
	    {
	        bookId = id;
	        bookName = book;
	        authorName = author;
	    }

	    void display()
	    {
	        System.out.println("Book ID: " + bookId);
	        System.out.println("Book Name: " + bookName);
	        System.out.println("Author: " + authorName);
	    }

	    public static void main(String[] args)
	    {
	        Library l = new Library(101, "Java Programming", "Srikanth");
	        l.display();
	    }
	}

