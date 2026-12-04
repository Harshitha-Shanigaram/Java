package com.javafundamentals;

import java.util.Scanner;

public class Test10 {

    void main(String[] args) {
    System.out.println("--------------Bank Account Details--------------------");
    
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Enter your FullName :");
    String fn = sc.nextLine();
    
    System.out.println("Enter your LastName :");
    String ln = sc.nextLine();
    
    System.out.println("Enter your Account Number :");
    String n = sc.next();
    
    sc.nextLine();
    System.out.println("Enter your Account Type :");
    String a = sc.nextLine();
    
    System.out.println("Enter your Balance :");
    double b = sc.nextDouble();
    
    accountHolderName(fn,ln);
    
    accountNumber(n);
    
    accountType(a);
    
    balance(b);
	}

	
	 void accountHolderName(String fn,String ln) {
		String fullname = fn+" "+ln;
		System.out.println("FullName :"+ fullname);
	}

	
	void accountNumber(String n) {
		System.out.println("Account Number :"+n);
		
	}
	
	
	void accountType(String a) {
		System.out.println("Account Type :"+a);
	}
	
	void balance(double b) {
		if(b>0) {
		System.out.println("Balance :"+b);
		}else {
			System.err.println("Enter valid balance!!");
		}
	}
}
