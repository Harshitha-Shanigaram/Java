package com.javafundamentals;

import java.util.Scanner;


public class Test15 {

	void main(String[] args) {
    
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter Purchased Book Name :");
	String b = sc.nextLine();
	
	sc.nextLine();
	System.out.println("Enter Book Author Name :");
	String a = sc.nextLine();
	
	System.out.println("Enetr Purchased Book ID :");
	int i = sc.nextInt();
	
	System.out.println("Enter Purchased Price :");
	double p =sc.nextDouble();
	
	System.out.println("--------------Library Book Details--------------");
	
	bookName(b);
	
	author(a);
	
	bookId(i);
	
	price(p);
	
	}

	void bookName(String b) {
		System.out.println("Book Name :"+b);
	}
	
	void author(String a) {
		System.out.println("Author Name :"+a);
		
	}
	
	void bookId(int i) {
		if(i>0) {
		System.out.println("Book ID :"+i);
		}else {
			System.err.println("Enter valid bookId!!");
		}
	}
	
	void price(double p) {
		if(p>0) {
		System.out.println("Price :"+p);
		}else {
			System.err.println("Enter valid input!!");
		}
	}
}
