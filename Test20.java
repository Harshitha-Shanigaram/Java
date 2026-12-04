package com.javafundamentals;

import java.util.Scanner;

public class Test20 {

	   void main(String[] args) {
    
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your FirstName :");
		String fn = sc.nextLine();
		
		System.out.println("Enetr your LastName :");
		String ln = sc.nextLine();
		
		
		System.out.println("Enter your course :");
		String c =sc.nextLine();
		
		System.out.println("Enter your Inter Percentage % :");
		float p =sc.nextFloat();
		
		
		System.out.println("Enter your Admission Number :");
		long n = sc.nextLong();
		
		
		
		System.out.println("----------------College Admission System--------------");
		
		studentName(fn,ln);
		
		course(c);
		
		interPercentage(p);

		addmissionNumber(n);
		
	}

	void studentName(String fn,String ln) {
    String fullname = fn +" "+ln;
    System.out.println("Student FullName :"+fullname);
	}
	
	void course(String c) {
		System.out.println("Course Name :"+c);
	}
	
	void interPercentage(float p) {
		if(p>0) {
		System.out.println("Inter Percentage % :"+p);
		}else {
			System.err.println("Enter Valid Percentage %!");
		}
	}
	
	void addmissionNumber(long n) {
		if(n>0) {
		System.out.println("Admission Number :"+n);
		}else {
			System.err.println("Enter valid Addmission Number!!");
		}
	}
}
