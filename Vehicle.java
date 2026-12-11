package com.constructors;

public class Vehicle {
	
	String brand;
	String model;
	double price;

	public static void main(String[] args) {

	}
	Vehicle(){
		System.out.println("Parent class called!!");
	}

}


class car extends Vehicle {
	
	String brand = "Suziki";
	String model = "z-series";
	double price = 500000;
	
	public static void main(String[] args) {
		car c = new car();		
		System.out.println("Child class called!!");
		c.display();
		
	}

	void display() {
		System.out.println("-------- Vechile ---------------");
		System.out.println("Brand of the car :"+super.brand);
		System.out.println("Model of the car :"+super.model);
		System.out.println("Price of the car :"+super.price);
		System.out.println("----------- Car ----------------");
		System.out.println("Brand of the car :"+this.brand);
		System.out.println("Model of the car :"+this.model);
		System.out.println("Price of the car :"+this.price);
	}
}	

