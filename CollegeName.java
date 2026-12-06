package com.javafundamentals;


public class CollegeName {

        void main(String[] args) {
				
		System.out.println("--------------------College Name---------------");
		
		System.out.println("College Name :"+collegeName());
		
		System.out.println("Student Name :"+studentName());
		
		System.out.println("Student ID :"+studentId());
    
		System.out.println("Mobile Number :"+mobileNumber());
		
		System.out.println("Branch :"+branch());
		
	}
	
	String collegeName() {
		return "Kamala Institute of Technology and Science";
	}
    
	String studentName() {
		return "Harshitha";
	}
	
	int studentId() {
		return 51;
	}
	
	long mobileNumber() {
		return  9876543210L;
	}
	
	String branch() {
		return "CSE";
	}
}
