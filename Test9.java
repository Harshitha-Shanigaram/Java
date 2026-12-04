package com.javafundamentals;

import java.util.Scanner;


public class Test9 {

	 void main(String[] args) {
    System.out.println("--------------Mobile Specifications-------------");
	
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Enter your Phone Brand:");
    String b = sc.nextLine();
    
    System.out.println("Enter your Phone Model:");
    String m = sc.next();
    
    System.out.println("Enter your Phone Price:");
    Float p = sc.nextFloat();
    
    System.out.println("Enter your Phone RAM:");
    String r = sc.next();
    
    System.out.println("Enter your Phone Storage:");
    String s = sc.next();
    
    brand(b);
    
    model(m);
    
    price(p);
    
    ram(r);
    
    storage(s);
    
	 }
	 
	 
	 

	
	void brand(String brand) {
		System.out.println("Brand Name :"+brand);
		
	}
	
	void model(String model) {
		System.out.println("Model Name :"+model);
		
	}
	
	void price(float price) {
		if(price>0) {
		System.out.println("Price :"+price);
		}else {
			System.err.println("Enter valid price!!");
		}
	}
	
	void ram(String ram) {
		System.out.println("RAM :"+ram);

	}
	
	void storage(String storage) {
		System.out.println("Storage :"+storage);

	}
}
