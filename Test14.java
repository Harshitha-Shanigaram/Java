package com.javafundamentals;

import java.util.Scanner;

public class Test14 {

	void main(String[] args) {
		
	Scanner sc = new Scanner(System.in);
    
	System.out.println("Enter your VechileName :");
	String n = sc.nextLine();
	
	System.out.println("Enter your Vechile Brand :");
	String b = sc.nextLine();
	
	System.out.println("Enter your Vechile Model :");
	String m = sc.nextLine();
	
	System.out.println("Enter preferred fuelType :");
	String f = sc.nextLine();
	
	System.out.println("Enter Price :");
	Double p = sc.nextDouble();
	
	System.out.println("-----------Vechile Information-----------");
	
	vechileName(n);
	
	brand(b);
	
	model(m);
	
	fuelType(f);
	
	price(p);
	
	}
	
	void vechileName(String n) {
		System.out.println("Vechile Name :"+n);
	}
	
	void model(String m) {
		System.out.println("Model :"+m);

	}
	
	void brand(String b) {
		System.out.println("Brand :"+b);

	}
	
	void fuelType(String f) {
		System.out.println("Fuel Type :"+f);

	}
	
	void price(double p) {
		if(p>0) {
		System.out.println("Price :"+p);
		}else {
			System.err.println("Enter valid price!!");
		}
	}

}
