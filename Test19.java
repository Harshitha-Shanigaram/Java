package com.javafundamentals;

import java.util.Scanner;

public class Test19 {

	void main(String[] args) {
		
	Scanner sc = new Scanner(System.in);
	
	
	System.out.println("Enter Name :");
	String n = sc.nextLine();
	
	System.out.println("Enter Meter Number :");
	long m = sc.nextLong();
	
	System.out.println("Enter Units Consumed :");
	double u = sc.nextDouble();
	
	System.out.println("Enter Rate per Unit :");
	double r = sc.nextDouble();
	
	
    System.out.println("--------------Electricity Bill Information------------------");
    
    custName(n);
    
    meterNumber(m);
    
    unitsConsumed(u);
    
    rate(r);
    
    bill(u,r);
	}

	
	void custName(String n) {
		System.out.println("Customer Name :"+n);
	}
	
	void meterNumber(long m) {
		if(m>0) {
		System.out.println("Meter Number :"+m);
		}else {
			System.err.println("Enter valid Meter Number!!");
		}
	}
	
	void unitsConsumed(double u) {
		if(u>0) {
		System.out.println("Consumed Units :"+u);
		}else {
			System.err.println("Please enter valid units !!");
		}
	}
	
	void rate(double r) {
		if(r>0) {
		System.out.println("Rate Per Unit :"+r);
		}else {
			System.err.println("Please Enter Valid rate!!");
		}
	}
	
	void bill(double r,double u) {
		
		if(r>0&&u>0) {
		double b;
		b = r * u;
		System.out.println("Electricity Bill :"+b);
		}else {
			System.err.println("Invalid Input!!");
		}
	}
	
	
}
