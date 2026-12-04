package com.javafundamentals;

import java.util.Scanner;

public class Test8 {

	 void main(String[] args) {
    System.out.println("------------Employee Details-------------");
    
    System.out.println("                                          ");
    
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Enter your FirstName :");
    String fn = sc.nextLine();
    
    System.out.println("Enter your LastName :");
    String ln = sc.next();
    
    System.out.println("Enter your Employee Id :");
    int i = sc.nextInt();
    
    System.out.println("Enter your Salary :");
    double s = sc.nextDouble();
    
   sc.nextLine();
    
    System.out.println("Enter your Department :");
    String d = sc.nextLine();
    
    System.out.println("Enter your Experience :");
    int e = sc.nextInt();
    
    empName(fn,ln);
    
	empId(i);
	
	empSal(s);
	
	empDept(d);
	
	empExp(e);
	
	
	 }

	
	void empId(int i) {
		if(i>0) {
		System.out.println("Employee ID :"+i);
		}else {
			System.err.println("Enter valid Employee ID!!");
		}
	}
	
	void empName(String fn,String ln) {
		String fullname = fn +" "+ln;
		System.out.println("Employee Name :"+fullname);
	}
	
	void empSal(double s) {
		if(s>0) {
		System.out.println("Salary :"+s);
		}else {
			System.err.println("Enter valid salary!!");
		}
	}
	
	void empDept(String d) {
		String dept = d;
		System.out.println("Department :"+dept);
		
	}
	
	void empExp(int e) {
		if(e>0) {
		System.out.println("Experience :"+e);
		}else {
			System.err.println("Enter valid experience!!");
		}
	}
}
