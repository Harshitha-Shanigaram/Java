package com.javafundamentals;

import java.util.Scanner;


public class Test11 {


	void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Enter your ProductName :");
    String p = sc.nextLine();
    
    System.out.println("Enter your ProductId :");
    int i = sc.nextInt();
	
	System.out.println("Enter your Price :");
	double a = sc.nextDouble();
	
	System.out.println("Enter quantity :");
	int q = sc.nextInt();
	
    System.out.println("----------Products Details-----------");
	System.out.println("                                     ");

		
	productName(p);
	
	productId(i);
	
	price(a);
	
	quantity(q);
	
	totalPrice(a,q);
	}

	
	void productName(String p) {
		System.out.println("Product Name :"+p);
		
	}
	
	void productId(int i) {
		if(i>0) {
		System.out.println("Product Id :"+i);
		}else {
			System.err.println("Enter valid productId!!");
		}
	}
	
	void price(double p) {
		if(p>0) {
		System.out.println("Price :"+p);
		}else {
			System.err.println("Enter valid price!!");
		}
	}
	
	void quantity(int q) {
		if(q>0) {
		System.out.println("Quantity :"+q);
		}else {
			System.err.println("Enter valid quantity!!");
		}
	}
	
	void totalPrice(double price,int quantity) {
		if(price>0&&quantity>0) {
		double t;
		t = price * quantity ;
		System.out.println("Total Price :"+t);
		}else {
			System.err.println("Enter valid input!!");
		}
	}
	
}

