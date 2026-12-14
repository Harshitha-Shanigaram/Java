package com.constructors;

public class Product1 {
	
	String productName;
	double price;

	    public static void main(String[] args) {
		System.out.println("main method started!!");
		
		Product1 p = new Product1( "Laptop",50000);
		
		p.display();
		
		System.out.println("main method ended!!");
	}

	    
	//Parameterized constructor
	Product1(String productName,double price){
		System.out.println("Parameterized constructor called!!");
		this.productName = productName;
		this.price = price;
	}
	
	void display() {
		System.out.println("Product Name :"+productName);
		System.out.println("Product Price:"+price);
	}
}

