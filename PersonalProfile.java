package com.javafundamentals;

import java.util.Scanner;

public class PersonalProfile {

	String fname;
	String lname;
	String name;
	int age;
	char gender;
	String city;
	
	

	    void main(String[] args) {
	    	
	    PersonalProfile p = new PersonalProfile();

		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter your First Name :");
			p.fname = sc.nextLine();
			
			System.out.println("Enter your Last Name :");
			p.lname = sc.next();
			
			System.out.println("Enter your Age :");
			p.age = sc.nextInt();
			
			System.out.println("Enter your Gender :");
			p.gender = sc.next().charAt(0);
			
			System.out.println("Enter your City Name :");
			p.city = sc.next();
		}
				
		System.out.println("-------------------- Personal Profile ---------------------");
		
		System.out.println("Full Name :"+p.name());
				
		System.out.println("Age :"+p.age());
		
		System.out.println("Gender :"+p.gender());
		
		System.out.println("City :"+p.city());
		
		
	}
	    
	String name() {
		return fname()+" "+lname();
	}

	String fname() {
		return fname;
	}
	
	String lname() {
		return lname;
	}
	
	int age() {
		return age;
	}
	
	char gender() {
		return gender;
	}
	
	String city() {
		return city;
	}
}
