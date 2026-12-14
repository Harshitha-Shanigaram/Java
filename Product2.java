package com.constructors;

public class Product2 {
	
	String productName;
	double price;
	String brand;
	
	
	// Parameterized constructor
	Product2(String productName,double price){
		System.out.println("Parameterized constructor called!!");
		this.productName = productName;
		this.price = price;
	}
	
	
	// Copy constructor 
	Product2(Product2 pro,String brand){   // "pro" is the reference variable of existing constructor
		System.out.println("Copy constructor called!!");
		this.productName = pro.productName;
		this.price = pro.price;
		this.brand = brand;
	}
	
	public static void main(String[] args) {
		System.out.println("main method started!!");
		
		Product2 p = new Product2("Mobile",80000);
		p.display();
		
		Product2 p1 = new Product2(p,"Xiaomi");
		p.display();
		System.out.println("Brand of the Product:"+p1.brand);
		
		System.out.println("main method ended!!");
	}
	

	void display() {
		System.out.println("Name of the Product:"+productName);
		System.out.println("Price of the Product:"+price);
	}

}
