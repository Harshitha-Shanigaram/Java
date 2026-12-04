package com.javafundamentals;

import java.util.Scanner;


public class Test18 {

	void main(String[] args) {
    
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter your FirstName:");
	String fn = sc.nextLine();
	
	System.out.println("Enter your LastName:");
	String ln = sc.nextLine();
	
	System.out.println("Enter Food Item :");
	String f = sc.nextLine();
	
	System.out.println("Enter Quantity :");
	int q = sc.nextInt();
	
	System.out.println("Enter Price:");
	double p = sc.nextDouble();
	
	
	System.out.println("------------------Restaurant Billing System--------------------");
	
	custName(fn,ln);
	
	foodItem(f);
	
	quantity(q);
	
	price(p);
	
	bill(q,p);
	}
	
	void custName(String fn,String ln) {
		String fullname = fn + " "+ln;
		System.out.println("FullName :"+fullname);
	}
	
	void foodItem(String f) {
		System.out.println("Food Item :"+f);
	}

	void quantity(int q) {
		if(q>0) {
		System.out.println("Quantity :"+q);
		}else {
			System.err.println("Enter valid quantity!!");
		}
	}
	
	void price(double p) {
		if(p>0) {
		System.out.println("Price :"+p);
		}else {
			System.err.println("Enter valid price!!");
	    }
	}
	
	void bill(int q,double p) {
		if(q>0&&p>0) {
		double b;
		b=q*p;
		System.out.println("Bill :"+b);
		}else {
			System.err.println("Enter valid input!!");
	    }
   }
}
