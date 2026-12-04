package com.javafundamentals;

import java.util.Scanner;

public class Test21 {

	void main(String[] args) {
		
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter your FirstName :");
	String fn = sc.nextLine();
	
	System.out.println("Enter your LastName :");
	String ln = sc.next();
	
	System.out.println("Enter your Age :");
	int a = sc.nextInt();
	
	System.out.println("Enter your Height:");
	float h = sc.nextFloat();
	
	System.out.println("Enter your Weight :");
	int w = sc.nextInt();
	
	System.out.println("Enter your Gender :");
	char g = sc.next().charAt(0);
	
	System.out.println("Enter your City :");
	String c =sc.next();

	System.out.println("---------------Personal Profile Generator----------------");	
		
	
	name(fn,ln);
	
	age(a);
	
	height(h);
	
	weight(w);
	
	gender(g);
	
	city(c);
	
	
	}

	void name(String fn,String ln) {
		String fullname = ln + " "+fn;
		System.out.println("FullName :"+fullname);
	}
	
	void age(int a) {
		System.out.println("Age :"+a);
	}
	
	void height(float h) {
		System.out.println("Height :"+h);
	}
	
	void weight(int w) {
		System.out.println("Weight :"+w);
	}
	
	void gender(char g) {
		System.out.println("Gender :"+g);
	}
	
	void city(String c) {
		System.out.println("City :"+c);
	}
}
