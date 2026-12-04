package com.javafundamentals;

import java.util.Scanner;


public class Test13 {

	void main(String[] args) {
    
	Scanner sc = new Scanner(System.in);
		
	System.out.println("Enter your Name :");
	String p = sc.nextLine();
		
	System.out.println("Enter your Age :");
	int a = sc.nextInt();
	
	System.out.println("Enter disease :");
	String d = sc.next();
	
	System.out.println("Enter your Room Number :");
	int r = sc.nextInt();
	
	System.out.println("Enter Doctor Name :");
	String n = sc.next();
	
	System.out.println("------------Patient Details------------");
	
	patientName(p);
	
	age(a);
	
	disease(d);
	
	roomNuber(r);
	
	 doctorName(n);
	}


	void patientName(String p) {
		System.out.println("Patient Name :"+p);
	}
	
	void age(int a) {
		if(a>0) {
		System.out.println("Age :"+a);
		}else {
			System.err.println("Enter valid age!!");
		}
	}
	
	void disease(String d) {
		System.out.println("Disease Name :"+d);
	}
	
	void roomNuber(int r) {
		if(r>0) {
		System.out.println("Room Number :"+r);
		}else {
			System.err.println("Enter valid roomNumber!!");
		}

	}
	
	void doctorName(String d) {
		System.out.println("Doctor Name :"+d);
	}
	
}
