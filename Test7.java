package com.javafundamentals;

import java.util.Scanner;

public class Test7 {

	 void main(String[] args) {
         System.out.println("---------------Student Details --------------");
         
         Scanner sc = new Scanner(System.in);
         
         System.out.println("Enter your FirstName :");
         String fn = sc.nextLine();
         
         System.out.println("Enter your LastName :");
         String ln = sc.next();
         
         System.out.println("Enter your Roll Number :");
         String n = sc.next();
         
         System.out.println("Enter your Age :");
         int a = sc.nextInt();
         
         System.out.println("Enter your Marks :");
         int m = sc.nextInt();
         
         System.out.println("Enter your Gender :");
         char g = sc.next().charAt(0);
         
         studentName(fn,ln);
         
         rollNumber(n);
         
         age(a);
         
         marks(m);
         
         gender(g);
         
	}

	 void studentName(String fname,String lname) {
		 String fullname = fname+" "+lname;
		 System.out.println("Student FullName :"+fullname);
	 }
	 
	 void rollNumber(String n) {
		 System.out.println("Roll Number :"+n);
		
	 }
	 
	 void age(int a) {
		if(a>0) {
		 System.out.println("Age :"+a);
		}else {
			System.err.println("Enter valid age!!");
		}
	 }
	 
	 void marks(int m) {
		 if(m>0) {
		 System.out.println("Marks :"+m);
		 }else {
				System.err.println("Enter valid marks!!");
		 }
	 }
	 
	 void gender(char g) {
		 System.out.println("Gender :"+g);
	 }
}
