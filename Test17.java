package com.javafundamentals;

import java.util.Scanner;

public class Test17 {

	void main(String[] args) {
		
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter your FirstName :");
	String fn = sc.nextLine();
	
	System.out.println("Enter your LastName :");
	String ln = sc.nextLine();
	
	sc.nextLine();
	System.out.println("Enter Product Name :");
	String p = sc.nextLine();

	System.out.println("Purchased Quantity :");
    int q = sc.nextInt();
    
    System.out.println("Enter Price :");
    double a = sc.nextDouble();
    
    
    System.out.println("-----------Online Shopping Details-------------");
    
    custName(fn,ln);
    
    prdtName(p);
    
    quantity(q);
    
    price(a);
    
    totalprice(a, q);
	}

	void custName(String fn,String ln) {
		String fullname = fn + " "+ln;
		System.out.println("Customer Name :"+fullname);
	}
	
	void prdtName(String p) {
		System.out.println("Product Name :"+p);
	}
	
	void quantity(int q) {
		System.out.println("Quantity :"+q);
	}
	
	void price(double a) {
		System.out.println("Price :"+a);
	}
	
	void totalprice(double a,int q) {
		double t;
		t = a *q;
		System.out.println("Price :"+t);
	}
}
