package com.javafundamentals;

import java.util.Scanner;

public class Test6 {

	void main(String[] args) {
    System.out.println("Main mathod started!");
        
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter your FirstName:");
    String fn = sc.nextLine();
    System.out.println("Enter your LastName:");
    String ln = sc.next();
    
    System.out.println("Enter your Age:");
    int age = sc.nextInt();

	System.out.println("Enter your Height:");
	float h = sc.nextFloat();
	
	System.out.println("Enter your Weight:");
	double w = sc.nextDouble();
	
	System.out.println("Enter your Gender:");
    char gen = sc.next().charAt(0);
    
    getFullName(fn,ln);
    
    age(age);
    
    heightAndWeightInfo(h,w);
    
    gender(gen);
    
    System.out.println("Main method ended!!");
	}

	void getFullName(String fname,String lname) {
		String Fullname = fname +" "+ lname;
		System.out.println("FullName :"+ Fullname);
	}
	
	void age(int age) {
		if(age>0) {
		System.out.println("Age:"+age);
		}else {
			System.err.println("Enter valid age!!");
		}
	}
	
	void heightAndWeightInfo(float h,double w) {
		if(h>0&&w>0) {
		System.out.println("Height:"+ h);
		System.out.println("Weight:"+ w);
		}else {
			System.err.println("Enter valid input!!");
		}
	}
	
	void gender(char gen) {
		System.out.println("Gender :"+gen);
	}
}

