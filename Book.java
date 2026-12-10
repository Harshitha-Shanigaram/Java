package com.constructors;

public class Book {

	String bookName;
	double price;
	
	Book(String bookName,double price){
		System.out.println("Parameterized constructor called!!");
		this.bookName = bookName;
		this.price = price;
	}
	
	public static void main(String[] args) {

	Book b = new Book("We Never Meant To Be",70);
	b.display();
	
	}

	void display() {
		System.out.println("Book Name :"+bookName);
		System.out.println("Book Price:"+price);
	}
}
