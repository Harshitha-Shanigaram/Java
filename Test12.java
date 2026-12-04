package com.javafundamentals;

import java.util.Scanner;


public class Test12 {

	 void main(String[] args) {
		
		
	Scanner sc = new Scanner(System.in);
	
    System.out.println("Enter Movie Name :");
    String m = sc.nextLine();
    
    System.out.println("Enter Customer Name :");
    String c = sc.next();
    
    System.out.println("Enetr Ticket Price :");
    double t = sc.nextDouble();
    
    System.out.println("Enter Purchased tickets :");
    int n = sc.nextInt();
    
    
    System.out.println("-------------Movie Tickets Information-------------");
    
    movieName(m);
    
    customerName(c); 
    
    ticketPrice(t);
    
    tickets(n);
    
    total(t,n); 
	}
	
	void movieName(String n) {
		System.out.println("Movie Name :"+n);
	}

	void customerName(String c) {
		System.out.println("Customer Name :"+c);
	}
	
	void ticketPrice(double t) {
		if(t>0) {
		System.out.println("Ticket Price :"+t);
		}else {
			System.err.println("Enter valid price!!");
		}
	}
	
	void tickets(int n) {
		if(n>0) {
		System.out.println("No.of Tickets :"+n);
		}else {
			System.err.println("Enter valid No.of Tickets!!");
		}
	}
	
	void total(double t,int n) {
		if(t>0&&n>0) {
		double p;
		p = t  * n;
		System.out.println("Total tickets Price :"+p);
		}else {
			System.err.println("Enter valid input!!");
		}
	}
}
