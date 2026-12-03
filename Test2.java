package com.javafundamentals;

import java.util.Scanner;

public class Test2 {

	int attendance;
	
	    
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Attendance % :");
	    int attendance = sc.nextInt();
		
	    boolean eligible;

	    			
		if(attendance >= 75) {
			eligible = true;
	    }
	    else {
	    	eligible = false;
	    }
		
		System.out.println("Eligible: "+ eligible);
		
		if(eligible) {
			System.out.println("Eligible for Exam!");
		}
		else {
			System.out.println("Not Eligible for Exam!");

		}
	}
	
}
