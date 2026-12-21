package com.logicalAndConditionalStatements;

import java.util.Scanner;

public class VoteEligibility {

	public static void main(String[] args) {


		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		
		if(age>18) {
			System.out.println("Your are Eligible for vote");
		}else {
			System.out.println("Your are Not Eligible for vote");
			
		}
		
		sc.close();
	}

}
