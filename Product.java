package com.constructors;

public class Product {
	
	String brand;
	String model;
	double price;

	public static void main(String[] args) {

	System.out.println("main method started!!");
	
	Product p = new Product();
	
	System.out.println("main method ended!!");

	
	}
	Product(){
		System.out.println("Parent class  no-arg constructor called!!");
		this("Dell");
	}
	
    Product(String brand){
		System.out.println("One-arg constructor called!");
		this("Dell","i-10");
	}
	
	Product(String brand,String model){
		System.out.println("Two-arg constructor called!");
		this("Dell","i-10",87000);

	}
	
    Product(String brand,String model,double price){
		System.out.println("Three-arg constructor called!");
		this.brand = brand;
		this.model = model;
		this.price = price;
	}
	
}

class Laptop extends Product{
	
	String brand;
	String model;
	double price;
	
	public static void main(String[] args) {
		System.out.println("Child class called!!");
		
		Laptop l = new Laptop();
		l.display();		
	}
	
	Laptop(){
		
		System.out.println(" Child class constructor called!!");
		this.brand = "HP";
		this.model="Ryzen 5";
		this.price = 540000;
	}
	
	void display() {
		System.out.println("--------- PARENT ---------------");
		System.out.println("Product Name :"+super.brand);
		System.out.println("Product Model :"+super.model);
		System.out.println("Price :"+super.price);
		System.out.println("--------- CHILD ---------------");
		System.out.println("Product Name :"+this.brand);
		System.out.println("Product Model :"+this.model);
		System.out.println("Price :"+price);
	}
}
